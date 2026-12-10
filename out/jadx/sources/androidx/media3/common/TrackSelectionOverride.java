package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class TrackSelectionOverride implements Bundleable {

    /* JADX INFO: renamed from: d */
    private static final String f39528d = Util.m33029t0(0);

    /* JADX INFO: renamed from: f */
    private static final String f39529f = Util.m33029t0(1);

    /* JADX INFO: renamed from: g */
    public static final Bundleable.Creator f39530g = new Bundleable.Creator() { // from class: androidx.media3.common.z1
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return TrackSelectionOverride.m32407c(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final TrackGroup f39531b;

    /* JADX INFO: renamed from: c */
    public final ImmutableList f39532c;

    public TrackSelectionOverride(TrackGroup trackGroup, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= trackGroup.f39523b)) {
            throw new IndexOutOfBoundsException();
        }
        this.f39531b = trackGroup;
        this.f39532c = ImmutableList.m80205u(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ TrackSelectionOverride m32407c(Bundle bundle) {
        return new TrackSelectionOverride((TrackGroup) TrackGroup.f39522j.fromBundle((Bundle) Assertions.m32644e(bundle.getBundle(f39528d))), Ints.m81709c((int[]) Assertions.m32644e(bundle.getIntArray(f39529f))));
    }

    /* JADX INFO: renamed from: b */
    public int m32408b() {
        return this.f39531b.f39525d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackSelectionOverride.class != obj.getClass()) {
            return false;
        }
        TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) obj;
        return this.f39531b.equals(trackSelectionOverride.f39531b) && this.f39532c.equals(trackSelectionOverride.f39532c);
    }

    public int hashCode() {
        return this.f39531b.hashCode() + (this.f39532c.hashCode() * 31);
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f39528d, this.f39531b.toBundle());
        bundle.putIntArray(f39529f, Ints.m81720n(this.f39532c));
        return bundle;
    }
}
