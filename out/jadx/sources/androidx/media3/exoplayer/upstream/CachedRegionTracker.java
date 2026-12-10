package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheSpan;
import androidx.media3.extractor.ChunkIndex;
import java.util.Arrays;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class CachedRegionTracker implements Cache.Listener {

    /* JADX INFO: renamed from: a */
    private final ChunkIndex f43368a;

    /* JADX INFO: renamed from: b */
    private final TreeSet f43369b;

    /* JADX INFO: loaded from: classes10.dex */
    private static class Region implements Comparable<Region> {

        /* JADX INFO: renamed from: b */
        public long f43370b;

        /* JADX INFO: renamed from: c */
        public long f43371c;

        /* JADX INFO: renamed from: d */
        public int f43372d;

        public Region(long j3, long j4) {
            this.f43370b = j3;
            this.f43371c = j4;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Region region) {
            return Util.m33014n(this.f43370b, region.f43370b);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m36673e(CacheSpan cacheSpan) {
        long j3 = cacheSpan.f40244c;
        Region region = new Region(j3, cacheSpan.f40245d + j3);
        Region region2 = (Region) this.f43369b.floor(region);
        Region region3 = (Region) this.f43369b.ceiling(region);
        boolean zM36674f = m36674f(region2, region);
        if (m36674f(region, region3)) {
            if (zM36674f) {
                region2.f43371c = region3.f43371c;
                region2.f43372d = region3.f43372d;
            } else {
                region.f43371c = region3.f43371c;
                region.f43372d = region3.f43372d;
                this.f43369b.add(region);
            }
            this.f43369b.remove(region3);
            return;
        }
        if (!zM36674f) {
            int iBinarySearch = Arrays.binarySearch(this.f43368a.f43982c, region.f43371c);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            region.f43372d = iBinarySearch;
            this.f43369b.add(region);
            return;
        }
        region2.f43371c = region.f43371c;
        int i3 = region2.f43372d;
        while (true) {
            ChunkIndex chunkIndex = this.f43368a;
            if (i3 >= chunkIndex.f43980a - 1) {
                break;
            }
            int i4 = i3 + 1;
            if (chunkIndex.f43982c[i4] > region2.f43371c) {
                break;
            } else {
                i3 = i4;
            }
        }
        region2.f43372d = i3;
    }

    /* JADX INFO: renamed from: f */
    private boolean m36674f(Region region, Region region2) {
        return (region == null || region2 == null || region.f43371c != region2.f43370b) ? false : true;
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: b */
    public void mo33204b(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: c */
    public synchronized void mo33205c(Cache cache, CacheSpan cacheSpan) {
        m36673e(cacheSpan);
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: d */
    public synchronized void mo33206d(Cache cache, CacheSpan cacheSpan) {
        long j3 = cacheSpan.f40244c;
        Region region = new Region(j3, cacheSpan.f40245d + j3);
        Region region2 = (Region) this.f43369b.floor(region);
        if (region2 == null) {
            Log.m32761c("CachedRegionTracker", "Removed a span we were not aware of");
            return;
        }
        this.f43369b.remove(region2);
        long j4 = region2.f43370b;
        long j5 = region.f43370b;
        if (j4 < j5) {
            Region region3 = new Region(j4, j5);
            int iBinarySearch = Arrays.binarySearch(this.f43368a.f43982c, region3.f43371c);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            region3.f43372d = iBinarySearch;
            this.f43369b.add(region3);
        }
        long j6 = region2.f43371c;
        long j7 = region.f43371c;
        if (j6 > j7) {
            Region region4 = new Region(j7 + 1, j6);
            region4.f43372d = region2.f43372d;
            this.f43369b.add(region4);
        }
    }
}
