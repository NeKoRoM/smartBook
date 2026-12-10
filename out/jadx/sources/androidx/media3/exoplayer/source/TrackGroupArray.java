package androidx.media3.exoplayer.source;

import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class TrackGroupArray implements Bundleable {

    /* JADX INFO: renamed from: f */
    public static final TrackGroupArray f42894f = new TrackGroupArray(new TrackGroup[0]);

    /* JADX INFO: renamed from: g */
    private static final String f42895g = Util.m33029t0(0);

    /* JADX INFO: renamed from: h */
    public static final Bundleable.Creator f42896h = new Bundleable.Creator() { // from class: androidx.media3.exoplayer.source.b0
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return TrackGroupArray.m36217d(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f42897b;

    /* JADX INFO: renamed from: c */
    private final ImmutableList f42898c;

    /* JADX INFO: renamed from: d */
    private int f42899d;

    public TrackGroupArray(TrackGroup... trackGroupArr) {
        this.f42898c = ImmutableList.m80207w(trackGroupArr);
        this.f42897b = trackGroupArr.length;
        m36218e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ TrackGroupArray m36217d(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f42895g);
        return parcelableArrayList == null ? new TrackGroupArray(new TrackGroup[0]) : new TrackGroupArray((TrackGroup[]) BundleableUtil.m32663d(TrackGroup.f39522j, parcelableArrayList).toArray(new TrackGroup[0]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    private void m36218e() {
        int i3 = 0;
        while (i3 < this.f42898c.size()) {
            int i4 = i3 + 1;
            for (int i5 = i4; i5 < this.f42898c.size(); i5++) {
                if (((TrackGroup) this.f42898c.get(i3)).equals(this.f42898c.get(i5))) {
                    Log.m32762d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public TrackGroup m36219b(int i3) {
        return (TrackGroup) this.f42898c.get(i3);
    }

    /* JADX INFO: renamed from: c */
    public int m36220c(TrackGroup trackGroup) {
        int iIndexOf = this.f42898c.indexOf(trackGroup);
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
        return this.f42897b == trackGroupArray.f42897b && this.f42898c.equals(trackGroupArray.f42898c);
    }

    public int hashCode() {
        if (this.f42899d == 0) {
            this.f42899d = this.f42898c.hashCode();
        }
        return this.f42899d;
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f42895g, BundleableUtil.m32668i(this.f42898c));
        return bundle;
    }
}
