package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Util;
import com.google.common.math.BigIntegerMath;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class SegmentBase {

    /* JADX INFO: renamed from: a */
    final RangedUri f77740a;

    /* JADX INFO: renamed from: b */
    final long f77741b;

    /* JADX INFO: renamed from: c */
    final long f77742c;

    public static abstract class MultiSegmentBase extends SegmentBase {

        /* JADX INFO: renamed from: d */
        final long f77743d;

        /* JADX INFO: renamed from: e */
        final long f77744e;

        /* JADX INFO: renamed from: f */
        final List f77745f;

        /* JADX INFO: renamed from: g */
        private final long f77746g;

        /* JADX INFO: renamed from: h */
        private final long f77747h;

        /* JADX INFO: renamed from: i */
        final long f77748i;

        public MultiSegmentBase(RangedUri rangedUri, long j3, long j4, long j5, long j6, List list, long j7, long j8, long j9) {
            super(rangedUri, j3, j4);
            this.f77743d = j5;
            this.f77744e = j6;
            this.f77745f = list;
            this.f77748i = j7;
            this.f77746g = j8;
            this.f77747h = j9;
        }

        /* JADX INFO: renamed from: c */
        public long m71480c(long j3, long j4) {
            long jMo71484g = mo71484g(j3);
            return jMo71484g != -1 ? jMo71484g : (int) (m71486i((j4 - this.f77747h) + this.f77748i, j3) - m71481d(j3, j4));
        }

        /* JADX INFO: renamed from: d */
        public long m71481d(long j3, long j4) {
            if (mo71484g(j3) == -1) {
                long j5 = this.f77746g;
                if (j5 != C16907C.TIME_UNSET) {
                    return Math.max(m71482e(), m71486i((j4 - this.f77747h) - j5, j3));
                }
            }
            return m71482e();
        }

        /* JADX INFO: renamed from: e */
        public long m71482e() {
            return this.f77743d;
        }

        /* JADX INFO: renamed from: f */
        public long m71483f(long j3, long j4) {
            if (this.f77745f != null) {
                return C16907C.TIME_UNSET;
            }
            long jM71481d = m71481d(j3, j4) + m71480c(j3, j4);
            return (m71487j(jM71481d) + m71485h(jM71481d, j3)) - this.f77748i;
        }

        /* JADX INFO: renamed from: g */
        public abstract long mo71484g(long j3);

        /* JADX INFO: renamed from: h */
        public final long m71485h(long j3, long j4) {
            List list = this.f77745f;
            if (list != null) {
                return (((SegmentTimelineElement) list.get((int) (j3 - this.f77743d))).f77754b * 1000000) / this.f77741b;
            }
            long jMo71484g = mo71484g(j4);
            return (jMo71484g == -1 || j3 != (m71482e() + jMo71484g) - 1) ? (this.f77744e * 1000000) / this.f77741b : j4 - m71487j(j3);
        }

        /* JADX INFO: renamed from: i */
        public long m71486i(long j3, long j4) {
            long jM71482e = m71482e();
            long jMo71484g = mo71484g(j4);
            if (jMo71484g == 0) {
                return jM71482e;
            }
            if (this.f77745f == null) {
                long j5 = this.f77743d + (j3 / ((this.f77744e * 1000000) / this.f77741b));
                if (j5 < jM71482e) {
                    return jM71482e;
                }
                return jMo71484g == -1 ? j5 : Math.min(j5, (jM71482e + jMo71484g) - 1);
            }
            long j6 = (jMo71484g + jM71482e) - 1;
            long j7 = jM71482e;
            while (j7 <= j6) {
                long j8 = ((j6 - j7) / 2) + j7;
                long jM71487j = m71487j(j8);
                if (jM71487j < j3) {
                    j7 = j8 + 1;
                } else {
                    if (jM71487j <= j3) {
                        return j8;
                    }
                    j6 = j8 - 1;
                }
            }
            return j7 == jM71482e ? j7 : j6;
        }

        /* JADX INFO: renamed from: j */
        public final long m71487j(long j3) {
            List list = this.f77745f;
            return Util.m73986O0(list != null ? ((SegmentTimelineElement) list.get((int) (j3 - this.f77743d))).f77753a - this.f77742c : (j3 - this.f77743d) * this.f77744e, 1000000L, this.f77741b);
        }

        /* JADX INFO: renamed from: k */
        public abstract RangedUri mo71488k(Representation representation, long j3);

        /* JADX INFO: renamed from: l */
        public boolean mo71489l() {
            return this.f77745f != null;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class SegmentList extends MultiSegmentBase {

        /* JADX INFO: renamed from: j */
        final List f77749j;

        public SegmentList(RangedUri rangedUri, long j3, long j4, long j5, long j6, List list, long j7, List list2, long j8, long j9) {
            super(rangedUri, j3, j4, j5, j6, list, j7, j8, j9);
            this.f77749j = list2;
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.SegmentBase.MultiSegmentBase
        /* JADX INFO: renamed from: g */
        public long mo71484g(long j3) {
            return this.f77749j.size();
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.SegmentBase.MultiSegmentBase
        /* JADX INFO: renamed from: k */
        public RangedUri mo71488k(Representation representation, long j3) {
            return (RangedUri) this.f77749j.get((int) (j3 - this.f77743d));
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.SegmentBase.MultiSegmentBase
        /* JADX INFO: renamed from: l */
        public boolean mo71489l() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class SegmentTemplate extends MultiSegmentBase {

        /* JADX INFO: renamed from: j */
        final UrlTemplate f77750j;

        /* JADX INFO: renamed from: k */
        final UrlTemplate f77751k;

        /* JADX INFO: renamed from: l */
        final long f77752l;

        public SegmentTemplate(RangedUri rangedUri, long j3, long j4, long j5, long j6, long j7, List list, long j8, UrlTemplate urlTemplate, UrlTemplate urlTemplate2, long j9, long j10) {
            super(rangedUri, j3, j4, j5, j7, list, j8, j9, j10);
            this.f77750j = urlTemplate;
            this.f77751k = urlTemplate2;
            this.f77752l = j6;
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.SegmentBase
        /* JADX INFO: renamed from: a */
        public RangedUri mo71478a(Representation representation) {
            UrlTemplate urlTemplate = this.f77750j;
            if (urlTemplate == null) {
                return super.mo71478a(representation);
            }
            Format format = representation.f77727b;
            return new RangedUri(urlTemplate.m71493a(format.f73586b, 0L, format.f73593j, 0L), 0L, -1L);
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.SegmentBase.MultiSegmentBase
        /* JADX INFO: renamed from: g */
        public long mo71484g(long j3) {
            List list = this.f77745f;
            if (list != null) {
                return list.size();
            }
            long j4 = this.f77752l;
            if (j4 != -1) {
                return (j4 - this.f77743d) + 1;
            }
            if (j3 != C16907C.TIME_UNSET) {
                return BigIntegerMath.m81567a(BigInteger.valueOf(j3).multiply(BigInteger.valueOf(this.f77741b)), BigInteger.valueOf(this.f77744e).multiply(BigInteger.valueOf(1000000L)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.SegmentBase.MultiSegmentBase
        /* JADX INFO: renamed from: k */
        public RangedUri mo71488k(Representation representation, long j3) {
            List list = this.f77745f;
            long j4 = list != null ? ((SegmentTimelineElement) list.get((int) (j3 - this.f77743d))).f77753a : (j3 - this.f77743d) * this.f77744e;
            UrlTemplate urlTemplate = this.f77751k;
            Format format = representation.f77727b;
            return new RangedUri(urlTemplate.m71493a(format.f73586b, j3, format.f73593j, j4), 0L, -1L);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class SegmentTimelineElement {

        /* JADX INFO: renamed from: a */
        final long f77753a;

        /* JADX INFO: renamed from: b */
        final long f77754b;

        public SegmentTimelineElement(long j3, long j4) {
            this.f77753a = j3;
            this.f77754b = j4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SegmentTimelineElement.class != obj.getClass()) {
                return false;
            }
            SegmentTimelineElement segmentTimelineElement = (SegmentTimelineElement) obj;
            return this.f77753a == segmentTimelineElement.f77753a && this.f77754b == segmentTimelineElement.f77754b;
        }

        public int hashCode() {
            return (((int) this.f77753a) * 31) + ((int) this.f77754b);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class SingleSegmentBase extends SegmentBase {

        /* JADX INFO: renamed from: d */
        final long f77755d;

        /* JADX INFO: renamed from: e */
        final long f77756e;

        public SingleSegmentBase() {
            this(null, 1L, 0L, 0L, 0L);
        }

        public SingleSegmentBase(RangedUri rangedUri, long j3, long j4, long j5, long j6) {
            super(rangedUri, j3, j4);
            this.f77755d = j5;
            this.f77756e = j6;
        }

        /* JADX INFO: renamed from: c */
        public RangedUri m71490c() {
            long j3 = this.f77756e;
            if (j3 <= 0) {
                return null;
            }
            return new RangedUri(null, this.f77755d, j3);
        }
    }

    public SegmentBase(RangedUri rangedUri, long j3, long j4) {
        this.f77740a = rangedUri;
        this.f77741b = j3;
        this.f77742c = j4;
    }

    /* JADX INFO: renamed from: a */
    public RangedUri mo71478a(Representation representation) {
        return this.f77740a;
    }

    /* JADX INFO: renamed from: b */
    public long m71479b() {
        return Util.m73986O0(this.f77742c, 1000000L, this.f77741b);
    }
}
