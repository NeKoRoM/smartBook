package com.mbridge.msdk.playercommon.exoplayer2.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class LongArray {
    private static final int DEFAULT_INITIAL_CAPACITY = 32;
    private int size;
    private long[] values;

    public LongArray() {
        this(32);
    }

    public LongArray(int i3) {
        this.values = new long[i3];
    }

    public final void add(long j3) {
        int i3 = this.size;
        long[] jArr = this.values;
        if (i3 == jArr.length) {
            this.values = Arrays.copyOf(jArr, i3 * 2);
        }
        long[] jArr2 = this.values;
        int i4 = this.size;
        this.size = i4 + 1;
        jArr2[i4] = j3;
    }

    public final long get(int i3) {
        if (i3 >= 0 && i3 < this.size) {
            return this.values[i3];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i3 + ", size is " + this.size);
    }

    public final int size() {
        return this.size;
    }

    public final long[] toArray() {
        return Arrays.copyOf(this.values, this.size);
    }
}
