package com.google.android.exoplayer2.source.hls;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class TimestampAdjusterProvider {

    /* JADX INFO: renamed from: a */
    private final SparseArray f78009a = new SparseArray();

    /* JADX INFO: renamed from: a */
    public TimestampAdjuster m71655a(int i3) {
        TimestampAdjuster timestampAdjuster = (TimestampAdjuster) this.f78009a.get(i3);
        if (timestampAdjuster != null) {
            return timestampAdjuster;
        }
        TimestampAdjuster timestampAdjuster2 = new TimestampAdjuster(9223372036854775806L);
        this.f78009a.put(i3, timestampAdjuster2);
        return timestampAdjuster2;
    }

    /* JADX INFO: renamed from: b */
    public void m71656b() {
        this.f78009a.clear();
    }
}
