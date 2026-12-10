package androidx.media3.exoplayer.hls;

import android.util.SparseArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class TimestampAdjusterProvider {

    /* JADX INFO: renamed from: a */
    private final SparseArray f41911a = new SparseArray();

    /* JADX INFO: renamed from: a */
    public TimestampAdjuster m35238a(int i3) {
        TimestampAdjuster timestampAdjuster = (TimestampAdjuster) this.f41911a.get(i3);
        if (timestampAdjuster != null) {
            return timestampAdjuster;
        }
        TimestampAdjuster timestampAdjuster2 = new TimestampAdjuster(9223372036854775806L);
        this.f41911a.put(i3, timestampAdjuster2);
        return timestampAdjuster2;
    }

    /* JADX INFO: renamed from: b */
    public void m35239b() {
        this.f41911a.clear();
    }
}
