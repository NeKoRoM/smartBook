package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class HlsMediaPlaylist extends HlsPlaylist {

    /* JADX INFO: renamed from: d */
    public final int f78051d;

    /* JADX INFO: renamed from: e */
    public final long f78052e;

    /* JADX INFO: renamed from: f */
    public final boolean f78053f;

    /* JADX INFO: renamed from: g */
    public final boolean f78054g;

    /* JADX INFO: renamed from: h */
    public final long f78055h;

    /* JADX INFO: renamed from: i */
    public final boolean f78056i;

    /* JADX INFO: renamed from: j */
    public final int f78057j;

    /* JADX INFO: renamed from: k */
    public final long f78058k;

    /* JADX INFO: renamed from: l */
    public final int f78059l;

    /* JADX INFO: renamed from: m */
    public final long f78060m;

    /* JADX INFO: renamed from: n */
    public final long f78061n;

    /* JADX INFO: renamed from: o */
    public final boolean f78062o;

    /* JADX INFO: renamed from: p */
    public final boolean f78063p;

    /* JADX INFO: renamed from: q */
    public final DrmInitData f78064q;

    /* JADX INFO: renamed from: r */
    public final List f78065r;

    /* JADX INFO: renamed from: s */
    public final List f78066s;

    /* JADX INFO: renamed from: t */
    public final Map f78067t;

    /* JADX INFO: renamed from: u */
    public final long f78068u;

    /* JADX INFO: renamed from: v */
    public final ServerControl f78069v;

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Part extends SegmentBase {

        /* JADX INFO: renamed from: n */
        public final boolean f78070n;

        /* JADX INFO: renamed from: o */
        public final boolean f78071o;

        public Part(String str, Segment segment, long j3, int i3, long j4, DrmInitData drmInitData, String str2, String str3, long j5, long j6, boolean z2, boolean z3, boolean z4) {
            super(str, segment, j3, i3, j4, drmInitData, str2, str3, j5, j6, z2);
            this.f78070n = z3;
            this.f78071o = z4;
        }

        /* JADX INFO: renamed from: b */
        public Part m71731b(long j3, int i3) {
            return new Part(this.f78077b, this.f78078c, this.f78079d, i3, j3, this.f78082h, this.f78083i, this.f78084j, this.f78085k, this.f78086l, this.f78087m, this.f78070n, this.f78071o);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlaylistType {
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class RenditionReport {

        /* JADX INFO: renamed from: a */
        public final Uri f78072a;

        /* JADX INFO: renamed from: b */
        public final long f78073b;

        /* JADX INFO: renamed from: c */
        public final int f78074c;

        public RenditionReport(Uri uri, long j3, int i3) {
            this.f78072a = uri;
            this.f78073b = j3;
            this.f78074c = i3;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Segment extends SegmentBase {

        /* JADX INFO: renamed from: n */
        public final String f78075n;

        /* JADX INFO: renamed from: o */
        public final List f78076o;

        public Segment(String str, long j3, long j4, String str2, String str3) {
            this(str, null, "", 0L, -1, C16907C.TIME_UNSET, null, str2, str3, j3, j4, false, ImmutableList.m80208z());
        }

        public Segment(String str, Segment segment, String str2, long j3, int i3, long j4, DrmInitData drmInitData, String str3, String str4, long j5, long j6, boolean z2, List list) {
            super(str, segment, j3, i3, j4, drmInitData, str3, str4, j5, j6, z2);
            this.f78075n = str2;
            this.f78076o = ImmutableList.m80205u(list);
        }

        /* JADX INFO: renamed from: b */
        public Segment m71732b(long j3, int i3) {
            ArrayList arrayList = new ArrayList();
            long j4 = j3;
            for (int i4 = 0; i4 < this.f78076o.size(); i4++) {
                Part part = (Part) this.f78076o.get(i4);
                arrayList.add(part.m71731b(j4, i3));
                j4 += part.f78079d;
            }
            return new Segment(this.f78077b, this.f78078c, this.f78075n, this.f78079d, i3, j3, this.f78082h, this.f78083i, this.f78084j, this.f78085k, this.f78086l, this.f78087m, arrayList);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class SegmentBase implements Comparable<Long> {

        /* JADX INFO: renamed from: b */
        public final String f78077b;

        /* JADX INFO: renamed from: c */
        public final Segment f78078c;

        /* JADX INFO: renamed from: d */
        public final long f78079d;

        /* JADX INFO: renamed from: f */
        public final int f78080f;

        /* JADX INFO: renamed from: g */
        public final long f78081g;

        /* JADX INFO: renamed from: h */
        public final DrmInitData f78082h;

        /* JADX INFO: renamed from: i */
        public final String f78083i;

        /* JADX INFO: renamed from: j */
        public final String f78084j;

        /* JADX INFO: renamed from: k */
        public final long f78085k;

        /* JADX INFO: renamed from: l */
        public final long f78086l;

        /* JADX INFO: renamed from: m */
        public final boolean f78087m;

        private SegmentBase(String str, Segment segment, long j3, int i3, long j4, DrmInitData drmInitData, String str2, String str3, long j5, long j6, boolean z2) {
            this.f78077b = str;
            this.f78078c = segment;
            this.f78079d = j3;
            this.f78080f = i3;
            this.f78081g = j4;
            this.f78082h = drmInitData;
            this.f78083i = str2;
            this.f78084j = str3;
            this.f78085k = j5;
            this.f78086l = j6;
            this.f78087m = z2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Long l2) {
            if (this.f78081g > l2.longValue()) {
                return 1;
            }
            return this.f78081g < l2.longValue() ? -1 : 0;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class ServerControl {

        /* JADX INFO: renamed from: a */
        public final long f78088a;

        /* JADX INFO: renamed from: b */
        public final boolean f78089b;

        /* JADX INFO: renamed from: c */
        public final long f78090c;

        /* JADX INFO: renamed from: d */
        public final long f78091d;

        /* JADX INFO: renamed from: e */
        public final boolean f78092e;

        public ServerControl(long j3, boolean z2, long j4, long j5, boolean z3) {
            this.f78088a = j3;
            this.f78089b = z2;
            this.f78090c = j4;
            this.f78091d = j5;
            this.f78092e = z3;
        }
    }

    public HlsMediaPlaylist(int i3, String str, List list, long j3, boolean z2, long j4, boolean z3, int i4, long j5, int i5, long j6, long j7, boolean z4, boolean z5, boolean z6, DrmInitData drmInitData, List list2, List list3, ServerControl serverControl, Map map) {
        super(str, list, z4);
        this.f78051d = i3;
        this.f78055h = j4;
        this.f78054g = z2;
        this.f78056i = z3;
        this.f78057j = i4;
        this.f78058k = j5;
        this.f78059l = i5;
        this.f78060m = j6;
        this.f78061n = j7;
        this.f78062o = z5;
        this.f78063p = z6;
        this.f78064q = drmInitData;
        this.f78065r = ImmutableList.m80205u(list2);
        this.f78066s = ImmutableList.m80205u(list3);
        this.f78067t = ImmutableMap.m80233c(map);
        if (!list3.isEmpty()) {
            Part part = (Part) Iterables.m80393i(list3);
            this.f78068u = part.f78081g + part.f78079d;
        } else if (list2.isEmpty()) {
            this.f78068u = 0L;
        } else {
            Segment segment = (Segment) Iterables.m80393i(list2);
            this.f78068u = segment.f78081g + segment.f78079d;
        }
        this.f78052e = j3 != C16907C.TIME_UNSET ? j3 >= 0 ? Math.min(this.f78068u, j3) : Math.max(0L, this.f78068u + j3) : C16907C.TIME_UNSET;
        this.f78053f = j3 >= 0;
        this.f78069v = serverControl;
    }

    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HlsMediaPlaylist copy(List list) {
        return this;
    }

    /* JADX INFO: renamed from: b */
    public HlsMediaPlaylist m71727b(long j3, int i3) {
        return new HlsMediaPlaylist(this.f78051d, this.f78114a, this.f78115b, this.f78052e, this.f78054g, j3, true, i3, this.f78058k, this.f78059l, this.f78060m, this.f78061n, this.f78116c, this.f78062o, this.f78063p, this.f78064q, this.f78065r, this.f78066s, this.f78069v, this.f78067t);
    }

    /* JADX INFO: renamed from: c */
    public HlsMediaPlaylist m71728c() {
        return this.f78062o ? this : new HlsMediaPlaylist(this.f78051d, this.f78114a, this.f78115b, this.f78052e, this.f78054g, this.f78055h, this.f78056i, this.f78057j, this.f78058k, this.f78059l, this.f78060m, this.f78061n, this.f78116c, true, this.f78063p, this.f78064q, this.f78065r, this.f78066s, this.f78069v, this.f78067t);
    }

    /* JADX INFO: renamed from: d */
    public long m71729d() {
        return this.f78055h + this.f78068u;
    }

    /* JADX INFO: renamed from: e */
    public boolean m71730e(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist == null) {
            return true;
        }
        long j3 = this.f78058k;
        long j4 = hlsMediaPlaylist.f78058k;
        if (j3 > j4) {
            return true;
        }
        if (j3 < j4) {
            return false;
        }
        int size = this.f78065r.size() - hlsMediaPlaylist.f78065r.size();
        if (size != 0) {
            return size > 0;
        }
        int size2 = this.f78066s.size();
        int size3 = hlsMediaPlaylist.f78066s.size();
        if (size2 <= size3) {
            return size2 == size3 && this.f78062o && !hlsMediaPlaylist.f78062o;
        }
        return true;
    }
}
