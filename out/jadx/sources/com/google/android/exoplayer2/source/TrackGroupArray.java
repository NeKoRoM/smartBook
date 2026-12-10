package com.google.android.exoplayer2.source;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class TrackGroupArray implements Bundleable {

    /* JADX INFO: renamed from: f */
    public static final TrackGroupArray f77301f = new TrackGroupArray(new TrackGroup[0]);

    /* JADX INFO: renamed from: g */
    private static final String f77302g = Util.m74051q0(0);

    /* JADX INFO: renamed from: h */
    public static final Bundleable.Creator f77303h = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.source.z
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return TrackGroupArray.m71035d(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f77304b;

    /* JADX INFO: renamed from: c */
    private final ImmutableList f77305c;

    /* JADX INFO: renamed from: d */
    private int f77306d;

    public TrackGroupArray(TrackGroup... trackGroupArr) {
        this.f77305c = ImmutableList.m80207w(trackGroupArr);
        this.f77304b = trackGroupArr.length;
        m71036e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ TrackGroupArray m71035d(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f77302g);
        return parcelableArrayList == null ? new TrackGroupArray(new TrackGroup[0]) : new TrackGroupArray((TrackGroup[]) BundleableUtil.m73605d(TrackGroup.f77295j, parcelableArrayList).toArray(new TrackGroup[0]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    private void m71036e() {
        int i3 = 0;
        while (i3 < this.f77305c.size()) {
            int i4 = i3 + 1;
            for (int i5 = i4; i5 < this.f77305c.size(); i5++) {
                if (((TrackGroup) this.f77305c.get(i3)).equals(this.f77305c.get(i5))) {
                    Log.m73737d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public TrackGroup m71037b(int i3) {
        return (TrackGroup) this.f77305c.get(i3);
    }

    /* JADX INFO: renamed from: c */
    public int m71038c(TrackGroup trackGroup) {
        int iIndexOf = this.f77305c.indexOf(trackGroup);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackGroupArray.class != obj.getClass()) {
            return false;
        }
        TrackGroupArray trackGroupArray = (TrackGroupArray) obj;
        return this.f77304b == trackGroupArray.f77304b && this.f77305c.equals(trackGroupArray.f77305c);
    }

    public int hashCode() {
        if (this.f77306d == 0) {
            this.f77306d = this.f77305c.hashCode();
        }
        return this.f77306d;
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f77302g, BundleableUtil.m73610i(this.f77305c));
        return bundle;
    }
}
