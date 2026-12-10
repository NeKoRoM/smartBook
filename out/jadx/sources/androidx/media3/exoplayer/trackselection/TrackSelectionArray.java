package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.util.UnstableApi;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class TrackSelectionArray {

    /* JADX INFO: renamed from: a */
    private final TrackSelection[] f43340a;

    /* JADX INFO: renamed from: b */
    private int f43341b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackSelectionArray.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f43340a, ((TrackSelectionArray) obj).f43340a);
    }

    public int hashCode() {
        if (this.f43341b == 0) {
            this.f43341b = IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Arrays.hashCode(this.f43340a);
        }
        return this.f43341b;
    }
}
