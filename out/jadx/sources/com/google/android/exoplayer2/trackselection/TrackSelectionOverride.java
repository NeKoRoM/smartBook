package com.google.android.exoplayer2.trackselection;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class TrackSelectionOverride implements Bundleable {

    /* JADX INFO: renamed from: d */
    private static final String f79382d = Util.m74051q0(0);

    /* JADX INFO: renamed from: f */
    private static final String f79383f = Util.m74051q0(1);

    /* JADX INFO: renamed from: g */
    public static final Bundleable.Creator f79384g = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.trackselection.q
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return TrackSelectionOverride.m72783c(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final TrackGroup f79385b;

    /* JADX INFO: renamed from: c */
    public final ImmutableList f79386c;

    public TrackSelectionOverride(TrackGroup trackGroup, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= trackGroup.f77296b)) {
            throw new IndexOutOfBoundsException();
        }
        this.f79385b = trackGroup;
        this.f79386c = ImmutableList.m80205u(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ TrackSelectionOverride m72783c(Bundle bundle) {
        return new TrackSelectionOverride((TrackGroup) TrackGroup.f77295j.fromBundle((Bundle) Assertions.m73586e(bundle.getBundle(f79382d))), Ints.m81709c((int[]) Assertions.m73586e(bundle.getIntArray(f79383f))));
    }

    /* JADX INFO: renamed from: b */
    public int m72784b() {
        return this.f79385b.f77298d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackSelectionOverride.class != obj.getClass()) {
            return false;
        }
        TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) obj;
        return this.f79385b.equals(trackSelectionOverride.f79385b) && this.f79386c.equals(trackSelectionOverride.f79386c);
    }

    public int hashCode() {
        return this.f79385b.hashCode() + (this.f79386c.hashCode() * 31);
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f79382d, this.f79385b.toBundle());
        bundle.putIntArray(f79383f, Ints.m81720n(this.f79386c));
        return bundle;
    }
}
