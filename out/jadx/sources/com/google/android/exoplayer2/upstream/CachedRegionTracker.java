package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheSpan;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class CachedRegionTracker implements Cache.Listener {

    /* JADX INFO: renamed from: a */
    private final ChunkIndex f79972a;

    /* JADX INFO: renamed from: b */
    private final TreeSet f79973b;

    /* JADX INFO: loaded from: classes2.dex */
    private static class Region implements Comparable<Region> {

        /* JADX INFO: renamed from: b */
        public long f79974b;

        /* JADX INFO: renamed from: c */
        public long f79975c;

        /* JADX INFO: renamed from: d */
        public int f79976d;

        public Region(long j3, long j4) {
            this.f79974b = j3;
            this.f79975c = j4;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Region region) {
            return Util.m74046o(this.f79974b, region.f79974b);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m73218e(CacheSpan cacheSpan) {
        long j3 = cacheSpan.f80281c;
        Region region = new Region(j3, cacheSpan.f80282d + j3);
        Region region2 = (Region) this.f79973b.floor(region);
        Region region3 = (Region) this.f79973b.ceiling(region);
        boolean zM73219f = m73219f(region2, region);
        if (m73219f(region, region3)) {
            if (zM73219f) {
                region2.f79975c = region3.f79975c;
                region2.f79976d = region3.f79976d;
            } else {
                region.f79975c = region3.f79975c;
                region.f79976d = region3.f79976d;
                this.f79973b.add(region);
            }
            this.f79973b.remove(region3);
            return;
        }
        if (!zM73219f) {
            int iBinarySearch = Arrays.binarySearch(this.f79972a.f75248c, region.f79975c);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            region.f79976d = iBinarySearch;
            this.f79973b.add(region);
            return;
        }
        region2.f79975c = region.f79975c;
        int i3 = region2.f79976d;
        while (true) {
            ChunkIndex chunkIndex = this.f79972a;
            if (i3 >= chunkIndex.f75246a - 1) {
                break;
            }
            int i4 = i3 + 1;
            if (chunkIndex.f75248c[i4] > region2.f79975c) {
                break;
            } else {
                i3 = i4;
            }
        }
        region2.f79976d = i3;
    }

    /* JADX INFO: renamed from: f */
    private boolean m73219f(Region region, Region region2) {
        return (region == null || region2 == null || region.f79975c != region2.f79974b) ? false : true;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    /* JADX INFO: renamed from: a */
    public synchronized void mo73220a(Cache cache, CacheSpan cacheSpan) {
        m73218e(cacheSpan);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    /* JADX INFO: renamed from: c */
    public synchronized void mo73221c(Cache cache, CacheSpan cacheSpan) {
        long j3 = cacheSpan.f80281c;
        Region region = new Region(j3, cacheSpan.f80282d + j3);
        Region region2 = (Region) this.f79973b.floor(region);
        if (region2 == null) {
            Log.m73736c("CachedRegionTracker", "Removed a span we were not aware of");
            return;
        }
        this.f79973b.remove(region2);
        long j4 = region2.f79974b;
        long j5 = region.f79974b;
        if (j4 < j5) {
            Region region3 = new Region(j4, j5);
            int iBinarySearch = Arrays.binarySearch(this.f79972a.f75248c, region3.f79975c);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            region3.f79976d = iBinarySearch;
            this.f79973b.add(region3);
        }
        long j6 = region2.f79975c;
        long j7 = region.f79975c;
        if (j6 > j7) {
            Region region4 = new Region(j7 + 1, j6);
            region4.f79976d = region2.f79976d;
            this.f79973b.add(region4);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    /* JADX INFO: renamed from: d */
    public void mo73222d(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
    }
}
