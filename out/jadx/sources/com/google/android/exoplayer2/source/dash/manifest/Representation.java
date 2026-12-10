package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.dash.DashSegmentIndex;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class Representation {

    /* JADX INFO: renamed from: a */
    public final long f77726a;

    /* JADX INFO: renamed from: b */
    public final Format f77727b;

    /* JADX INFO: renamed from: c */
    public final ImmutableList f77728c;

    /* JADX INFO: renamed from: d */
    public final long f77729d;

    /* JADX INFO: renamed from: e */
    public final List f77730e;

    /* JADX INFO: renamed from: f */
    public final List f77731f;

    /* JADX INFO: renamed from: g */
    public final List f77732g;

    /* JADX INFO: renamed from: h */
    private final RangedUri f77733h;

    /* JADX INFO: loaded from: classes5.dex */
    public static class MultiSegmentRepresentation extends Representation implements DashSegmentIndex {

        /* JADX INFO: renamed from: i */
        final SegmentBase.MultiSegmentBase f77734i;

        public MultiSegmentRepresentation(long j3, Format format, List list, SegmentBase.MultiSegmentBase multiSegmentBase, List list2, List list3, List list4) {
            super(j3, format, list, multiSegmentBase, list2, list3, list4);
            this.f77734i = multiSegmentBase;
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* JADX INFO: renamed from: a */
        public long mo71323a(long j3, long j4) {
            return this.f77734i.m71485h(j3, j4);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* JADX INFO: renamed from: b */
        public long mo71324b(long j3, long j4) {
            return this.f77734i.m71481d(j3, j4);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* JADX INFO: renamed from: c */
        public long mo71325c(long j3, long j4) {
            return this.f77734i.m71483f(j3, j4);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* JADX INFO: renamed from: d */
        public long mo71326d(long j3, long j4) {
            return this.f77734i.m71486i(j3, j4);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* JADX INFO: renamed from: e */
        public long mo71327e(long j3) {
            return this.f77734i.mo71484g(j3);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* JADX INFO: renamed from: f */
        public long mo71328f() {
            return this.f77734i.m71482e();
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* JADX INFO: renamed from: g */
        public RangedUri mo71329g(long j3) {
            return this.f77734i.mo71488k(this, j3);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        public long getTimeUs(long j3) {
            return this.f77734i.m71487j(j3);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* JADX INFO: renamed from: h */
        public boolean mo71330h() {
            return this.f77734i.mo71489l();
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* JADX INFO: renamed from: i */
        public long mo71331i(long j3, long j4) {
            return this.f77734i.m71480c(j3, j4);
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.Representation
        /* JADX INFO: renamed from: j */
        public String mo71474j() {
            return null;
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.Representation
        /* JADX INFO: renamed from: k */
        public DashSegmentIndex mo71475k() {
            return this;
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.Representation
        /* JADX INFO: renamed from: l */
        public RangedUri mo71476l() {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class SingleSegmentRepresentation extends Representation {

        /* JADX INFO: renamed from: i */
        public final Uri f77735i;

        /* JADX INFO: renamed from: j */
        public final long f77736j;

        /* JADX INFO: renamed from: k */
        private final String f77737k;

        /* JADX INFO: renamed from: l */
        private final RangedUri f77738l;

        /* JADX INFO: renamed from: m */
        private final SingleSegmentIndex f77739m;

        public SingleSegmentRepresentation(long j3, Format format, List list, SegmentBase.SingleSegmentBase singleSegmentBase, List list2, List list3, List list4, String str, long j4) {
            super(j3, format, list, singleSegmentBase, list2, list3, list4);
            this.f77735i = Uri.parse(((BaseUrl) list.get(0)).f77673a);
            RangedUri rangedUriM71490c = singleSegmentBase.m71490c();
            this.f77738l = rangedUriM71490c;
            this.f77737k = str;
            this.f77736j = j4;
            this.f77739m = rangedUriM71490c != null ? null : new SingleSegmentIndex(new RangedUri(null, 0L, j4));
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.Representation
        /* JADX INFO: renamed from: j */
        public String mo71474j() {
            return this.f77737k;
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.Representation
        /* JADX INFO: renamed from: k */
        public DashSegmentIndex mo71475k() {
            return this.f77739m;
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.Representation
        /* JADX INFO: renamed from: l */
        public RangedUri mo71476l() {
            return this.f77738l;
        }
    }

    private Representation(long j3, Format format, List list, SegmentBase segmentBase, List list2, List list3, List list4) {
        Assertions.m73582a(!list.isEmpty());
        this.f77726a = j3;
        this.f77727b = format;
        this.f77728c = ImmutableList.m80205u(list);
        this.f77730e = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        this.f77731f = list3;
        this.f77732g = list4;
        this.f77733h = segmentBase.mo71478a(this);
        this.f77729d = segmentBase.m71479b();
    }

    /* JADX INFO: renamed from: n */
    public static Representation m71473n(long j3, Format format, List list, SegmentBase segmentBase, List list2, List list3, List list4, String str) {
        if (segmentBase instanceof SegmentBase.SingleSegmentBase) {
            return new SingleSegmentRepresentation(j3, format, list, (SegmentBase.SingleSegmentBase) segmentBase, list2, list3, list4, str, -1L);
        }
        if (segmentBase instanceof SegmentBase.MultiSegmentBase) {
            return new MultiSegmentRepresentation(j3, format, list, (SegmentBase.MultiSegmentBase) segmentBase, list2, list3, list4);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    /* JADX INFO: renamed from: j */
    public abstract String mo71474j();

    /* JADX INFO: renamed from: k */
    public abstract DashSegmentIndex mo71475k();

    /* JADX INFO: renamed from: l */
    public abstract RangedUri mo71476l();

    /* JADX INFO: renamed from: m */
    public RangedUri m71477m() {
        return this.f77733h;
    }
}
