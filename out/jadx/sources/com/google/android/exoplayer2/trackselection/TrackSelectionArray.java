package com.google.android.exoplayer2.trackselection;

import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class TrackSelectionArray {

    /* JADX INFO: renamed from: a */
    private final TrackSelection[] f79380a;

    /* JADX INFO: renamed from: b */
    private int f79381b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackSelectionArray.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f79380a, ((TrackSelectionArray) obj).f79380a);
    }

    public int hashCode() {
        if (this.f79381b == 0) {
            this.f79381b = IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Arrays.hashCode(this.f79380a);
        }
        return this.f79381b;
    }
}
