package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class CacheSpan implements Comparable<CacheSpan> {

    @Nullable
    public final File file;
    public final boolean isCached;
    public final String key;
    public final long lastAccessTimestamp;
    public final long length;
    public final long position;

    public CacheSpan(String str, long j3, long j4) {
        this(str, j3, j4, C16907C.TIME_UNSET, null);
    }

    public CacheSpan(String str, long j3, long j4, long j5, @Nullable File file) {
        this.key = str;
        this.position = j3;
        this.length = j4;
        this.isCached = file != null;
        this.file = file;
        this.lastAccessTimestamp = j5;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull CacheSpan cacheSpan) {
        if (!this.key.equals(cacheSpan.key)) {
            return this.key.compareTo(cacheSpan.key);
        }
        long j3 = this.position - cacheSpan.position;
        if (j3 == 0) {
            return 0;
        }
        return j3 < 0 ? -1 : 1;
    }

    public boolean isHoleSpan() {
        return !this.isCached;
    }

    public boolean isOpenEnded() {
        return this.length == -1;
    }
}
