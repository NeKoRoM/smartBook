package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.Util;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Booleans;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class Tracks implements Bundleable {

    /* JADX INFO: renamed from: c */
    public static final Tracks f39630c = new Tracks(ImmutableList.m80208z());

    /* JADX INFO: renamed from: d */
    private static final String f39631d = Util.m33029t0(0);

    /* JADX INFO: renamed from: f */
    public static final Bundleable.Creator f39632f = new Bundleable.Creator() { // from class: androidx.media3.common.b2
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return Tracks.m32486d(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    private final ImmutableList f39633b;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Group implements Bundleable {

        /* JADX INFO: renamed from: h */
        private static final String f39634h = Util.m33029t0(0);

        /* JADX INFO: renamed from: i */
        private static final String f39635i = Util.m33029t0(1);

        /* JADX INFO: renamed from: j */
        private static final String f39636j = Util.m33029t0(3);

        /* JADX INFO: renamed from: k */
        private static final String f39637k = Util.m33029t0(4);

        /* JADX INFO: renamed from: l */
        public static final Bundleable.Creator f39638l = new Bundleable.Creator() { // from class: androidx.media3.common.c2
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return Tracks.Group.m32490g(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final int f39639b;

        /* JADX INFO: renamed from: c */
        private final TrackGroup f39640c;

        /* JADX INFO: renamed from: d */
        private final boolean f39641d;

        /* JADX INFO: renamed from: f */
        private final int[] f39642f;

        /* JADX INFO: renamed from: g */
        private final boolean[] f39643g;

        public Group(TrackGroup trackGroup, boolean z2, int[] iArr, boolean[] zArr) {
            int i3 = trackGroup.f39523b;
            this.f39639b = i3;
            boolean z3 = false;
            Assertions.m32640a(i3 == iArr.length && i3 == zArr.length);
            this.f39640c = trackGroup;
            if (z2 && i3 > 1) {
                z3 = true;
            }
            this.f39641d = z3;
            this.f39642f = (int[]) iArr.clone();
            this.f39643g = (boolean[]) zArr.clone();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static /* synthetic */ Group m32490g(Bundle bundle) {
            TrackGroup trackGroup = (TrackGroup) TrackGroup.f39522j.fromBundle((Bundle) Assertions.m32644e(bundle.getBundle(f39634h)));
            return new Group(trackGroup, bundle.getBoolean(f39637k, false), (int[]) MoreObjects.m79257a(bundle.getIntArray(f39635i), new int[trackGroup.f39523b]), (boolean[]) MoreObjects.m79257a(bundle.getBooleanArray(f39636j), new boolean[trackGroup.f39523b]));
        }

        /* JADX INFO: renamed from: b */
        public Format m32491b(int i3) {
            return this.f39640c.m32404c(i3);
        }

        /* JADX INFO: renamed from: c */
        public int m32492c(int i3) {
            return this.f39642f[i3];
        }

        /* JADX INFO: renamed from: d */
        public int m32493d() {
            return this.f39640c.f39525d;
        }

        /* JADX INFO: renamed from: e */
        public boolean m32494e() {
            return Booleans.m81621d(this.f39643g, true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Group.class != obj.getClass()) {
                return false;
            }
            Group group = (Group) obj;
            return this.f39641d == group.f39641d && this.f39640c.equals(group.f39640c) && Arrays.equals(this.f39642f, group.f39642f) && Arrays.equals(this.f39643g, group.f39643g);
        }

        /* JADX INFO: renamed from: f */
        public boolean m32495f(int i3) {
            return this.f39643g[i3];
        }

        public int hashCode() {
            return (((((this.f39640c.hashCode() * 31) + (this.f39641d ? 1 : 0)) * 31) + Arrays.hashCode(this.f39642f)) * 31) + Arrays.hashCode(this.f39643g);
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle(f39634h, this.f39640c.toBundle());
            bundle.putIntArray(f39635i, this.f39642f);
            bundle.putBooleanArray(f39636j, this.f39643g);
            bundle.putBoolean(f39637k, this.f39641d);
            return bundle;
        }
    }

    public Tracks(List list) {
        this.f39633b = ImmutableList.m80205u(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Tracks m32486d(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f39631d);
        return new Tracks(parcelableArrayList == null ? ImmutableList.m80208z() : BundleableUtil.m32663d(Group.f39638l, parcelableArrayList));
    }

    /* JADX INFO: renamed from: b */
    public ImmutableList m32487b() {
        return this.f39633b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public boolean m32488c(int i3) {
        for (int i4 = 0; i4 < this.f39633b.size(); i4++) {
            Group group = (Group) this.f39633b.get(i4);
            if (group.m32494e() && group.m32493d() == i3) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Tracks.class != obj.getClass()) {
            return false;
        }
        return this.f39633b.equals(((Tracks) obj).f39633b);
    }

    public int hashCode() {
        return this.f39633b.hashCode();
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f39631d, BundleableUtil.m32668i(this.f39633b));
        return bundle;
    }
}
