package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Booleans;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class Tracks implements Bundleable {

    /* JADX INFO: renamed from: c */
    public static final Tracks f74277c = new Tracks(ImmutableList.m80208z());

    /* JADX INFO: renamed from: d */
    private static final String f74278d = Util.m74051q0(0);

    /* JADX INFO: renamed from: f */
    public static final Bundleable.Creator f74279f = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.u3
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return Tracks.m68297g(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    private final ImmutableList f74280b;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Group implements Bundleable {

        /* JADX INFO: renamed from: h */
        private static final String f74281h = Util.m74051q0(0);

        /* JADX INFO: renamed from: i */
        private static final String f74282i = Util.m74051q0(1);

        /* JADX INFO: renamed from: j */
        private static final String f74283j = Util.m74051q0(3);

        /* JADX INFO: renamed from: k */
        private static final String f74284k = Util.m74051q0(4);

        /* JADX INFO: renamed from: l */
        public static final Bundleable.Creator f74285l = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.v3
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return Tracks.Group.m68304l(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final int f74286b;

        /* JADX INFO: renamed from: c */
        private final TrackGroup f74287c;

        /* JADX INFO: renamed from: d */
        private final boolean f74288d;

        /* JADX INFO: renamed from: f */
        private final int[] f74289f;

        /* JADX INFO: renamed from: g */
        private final boolean[] f74290g;

        public Group(TrackGroup trackGroup, boolean z2, int[] iArr, boolean[] zArr) {
            int i3 = trackGroup.f77296b;
            this.f74286b = i3;
            boolean z3 = false;
            Assertions.m73582a(i3 == iArr.length && i3 == zArr.length);
            this.f74287c = trackGroup;
            if (z2 && i3 > 1) {
                z3 = true;
            }
            this.f74288d = z3;
            this.f74289f = (int[]) iArr.clone();
            this.f74290g = (boolean[]) zArr.clone();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public static /* synthetic */ Group m68304l(Bundle bundle) {
            TrackGroup trackGroup = (TrackGroup) TrackGroup.f77295j.fromBundle((Bundle) Assertions.m73586e(bundle.getBundle(f74281h)));
            return new Group(trackGroup, bundle.getBoolean(f74284k, false), (int[]) MoreObjects.m79257a(bundle.getIntArray(f74282i), new int[trackGroup.f77296b]), (boolean[]) MoreObjects.m79257a(bundle.getBooleanArray(f74283j), new boolean[trackGroup.f77296b]));
        }

        /* JADX INFO: renamed from: b */
        public TrackGroup m68305b() {
            return this.f74287c;
        }

        /* JADX INFO: renamed from: c */
        public Format m68306c(int i3) {
            return this.f74287c.m71032c(i3);
        }

        /* JADX INFO: renamed from: d */
        public int m68307d(int i3) {
            return this.f74289f[i3];
        }

        /* JADX INFO: renamed from: e */
        public int m68308e() {
            return this.f74287c.f77298d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Group.class != obj.getClass()) {
                return false;
            }
            Group group = (Group) obj;
            return this.f74288d == group.f74288d && this.f74287c.equals(group.f74287c) && Arrays.equals(this.f74289f, group.f74289f) && Arrays.equals(this.f74290g, group.f74290g);
        }

        /* JADX INFO: renamed from: f */
        public boolean m68309f() {
            return this.f74288d;
        }

        /* JADX INFO: renamed from: g */
        public boolean m68310g() {
            return Booleans.m81621d(this.f74290g, true);
        }

        /* JADX INFO: renamed from: h */
        public boolean m68311h(boolean z2) {
            for (int i3 = 0; i3 < this.f74289f.length; i3++) {
                if (m68314k(i3, z2)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f74287c.hashCode() * 31) + (this.f74288d ? 1 : 0)) * 31) + Arrays.hashCode(this.f74289f)) * 31) + Arrays.hashCode(this.f74290g);
        }

        /* JADX INFO: renamed from: i */
        public boolean m68312i(int i3) {
            return this.f74290g[i3];
        }

        /* JADX INFO: renamed from: j */
        public boolean m68313j(int i3) {
            return m68314k(i3, false);
        }

        /* JADX INFO: renamed from: k */
        public boolean m68314k(int i3, boolean z2) {
            int i4 = this.f74289f[i3];
            return i4 == 4 || (z2 && i4 == 3);
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle(f74281h, this.f74287c.toBundle());
            bundle.putIntArray(f74282i, this.f74289f);
            bundle.putBooleanArray(f74283j, this.f74290g);
            bundle.putBoolean(f74284k, this.f74288d);
            return bundle;
        }
    }

    public Tracks(List list) {
        this.f74280b = ImmutableList.m80205u(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Tracks m68297g(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f74278d);
        return new Tracks(parcelableArrayList == null ? ImmutableList.m80208z() : BundleableUtil.m73605d(Group.f74285l, parcelableArrayList));
    }

    /* JADX INFO: renamed from: b */
    public ImmutableList m68298b() {
        return this.f74280b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m68299c() {
        return this.f74280b.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public boolean m68300d(int i3) {
        for (int i4 = 0; i4 < this.f74280b.size(); i4++) {
            Group group = (Group) this.f74280b.get(i4);
            if (group.m68310g() && group.m68308e() == i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean m68301e(int i3) {
        return m68302f(i3, false);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Tracks.class != obj.getClass()) {
            return false;
        }
        return this.f74280b.equals(((Tracks) obj).f74280b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public boolean m68302f(int i3, boolean z2) {
        for (int i4 = 0; i4 < this.f74280b.size(); i4++) {
            if (((Group) this.f74280b.get(i4)).m68308e() == i3 && ((Group) this.f74280b.get(i4)).m68311h(z2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f74280b.hashCode();
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f74278d, BundleableUtil.m73610i(this.f74280b));
        return bundle;
    }
}
