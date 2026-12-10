package androidx.media3.common.text;

import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class CueGroup implements Bundleable {

    /* JADX INFO: renamed from: d */
    public static final CueGroup f39822d = new CueGroup(ImmutableList.m80208z(), 0);

    /* JADX INFO: renamed from: f */
    private static final String f39823f = Util.m33029t0(0);

    /* JADX INFO: renamed from: g */
    private static final String f39824g = Util.m33029t0(1);

    /* JADX INFO: renamed from: h */
    public static final Bundleable.Creator f39825h = new Bundleable.Creator() { // from class: androidx.media3.common.text.b
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return CueGroup.m32638c(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final ImmutableList f39826b;

    /* JADX INFO: renamed from: c */
    public final long f39827c;

    public CueGroup(List list, long j3) {
        this.f39826b = ImmutableList.m80205u(list);
        this.f39827c = j3;
    }

    /* JADX INFO: renamed from: b */
    private static ImmutableList m32637b(List list) {
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (((Cue) list.get(i3)).f39791f == null) {
                builderM80202o.mo80186a((Cue) list.get(i3));
            }
        }
        return builderM80202o.m80218m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final CueGroup m32638c(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f39823f);
        return new CueGroup(parcelableArrayList == null ? ImmutableList.m80208z() : BundleableUtil.m32663d(Cue.f39780L, parcelableArrayList), bundle.getLong(f39824g));
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f39823f, BundleableUtil.m32668i(m32637b(this.f39826b)));
        bundle.putLong(f39824g, this.f39827c);
        return bundle;
    }
}
