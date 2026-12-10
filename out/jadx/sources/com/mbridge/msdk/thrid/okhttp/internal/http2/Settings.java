package com.mbridge.msdk.thrid.okhttp.internal.http2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public final class Settings {
    static final int COUNT = 10;
    static final int DEFAULT_INITIAL_WINDOW_SIZE = 65535;
    static final int ENABLE_PUSH = 2;
    static final int HEADER_TABLE_SIZE = 1;
    static final int INITIAL_WINDOW_SIZE = 7;
    static final int MAX_CONCURRENT_STREAMS = 4;
    static final int MAX_FRAME_SIZE = 5;
    static final int MAX_HEADER_LIST_SIZE = 6;
    private int set;
    private final int[] values = new int[10];

    void clear() {
        this.set = 0;
        Arrays.fill(this.values, 0);
    }

    int get(int i3) {
        return this.values[i3];
    }

    boolean getEnablePush(boolean z2) {
        int i3;
        if ((this.set & 4) != 0) {
            i3 = this.values[2];
        } else {
            i3 = z2 ? 1 : 0;
        }
        return i3 == 1;
    }

    int getHeaderTableSize() {
        if ((this.set & 2) != 0) {
            return this.values[1];
        }
        return -1;
    }

    int getInitialWindowSize() {
        if ((this.set & 128) != 0) {
            return this.values[7];
        }
        return 65535;
    }

    int getMaxConcurrentStreams(int i3) {
        return (this.set & 16) != 0 ? this.values[4] : i3;
    }

    int getMaxFrameSize(int i3) {
        return (this.set & 32) != 0 ? this.values[5] : i3;
    }

    int getMaxHeaderListSize(int i3) {
        return (this.set & 64) != 0 ? this.values[6] : i3;
    }

    boolean isSet(int i3) {
        return ((1 << i3) & this.set) != 0;
    }

    void merge(Settings settings) {
        for (int i3 = 0; i3 < 10; i3++) {
            if (settings.isSet(i3)) {
                set(i3, settings.get(i3));
            }
        }
    }

    Settings set(int i3, int i4) {
        if (i3 >= 0) {
            int[] iArr = this.values;
            if (i3 < iArr.length) {
                this.set = (1 << i3) | this.set;
                iArr[i3] = i4;
            }
        }
        return this;
    }

    int size() {
        return Integer.bitCount(this.set);
    }
}
