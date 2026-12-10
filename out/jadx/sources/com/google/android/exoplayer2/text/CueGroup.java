package com.google.android.exoplayer2.text;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class CueGroup implements Bundleable {

    /* JADX INFO: renamed from: d */
    public static final CueGroup f78801d = new CueGroup(ImmutableList.m80208z(), 0);

    /* JADX INFO: renamed from: f */
    private static final String f78802f = Util.m74051q0(0);

    /* JADX INFO: renamed from: g */
    private static final String f78803g = Util.m74051q0(1);

    /* JADX INFO: renamed from: h */
    public static final Bundleable.Creator f78804h = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.text.b
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return CueGroup.m72232c(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final ImmutableList f78805b;

    /* JADX INFO: renamed from: c */
    public final long f78806c;

    public CueGroup(List list, long j3) {
        this.f78805b = ImmutableList.m80205u(list);
        this.f78806c = j3;
    }

    /* JADX INFO: renamed from: b */
    private static ImmutableList m72231b(List list) {
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (((Cue) list.get(i3)).f78770f == null) {
                builderM80202o.mo80186a((Cue) list.get(i3));
            }
        }
        return builderM80202o.m80218m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final CueGroup m72232c(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f78802f);
        return new CueGroup(parcelableArrayList == null ? ImmutableList.m80208z() : BundleableUtil.m73605d(Cue.f78759L, parcelableArrayList), bundle.getLong(f78803g));
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f78802f, BundleableUtil.m73610i(m72231b(this.f78805b)));
        bundle.putLong(f78803g, this.f78806c);
        return bundle;
    }
}
