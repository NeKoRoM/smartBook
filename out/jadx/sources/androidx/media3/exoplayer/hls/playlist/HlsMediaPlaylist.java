package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.UnstableApi;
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

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class HlsMediaPlaylist extends HlsPlaylist {

    /* JADX INFO: renamed from: d */
    public final int f41953d;

    /* JADX INFO: renamed from: e */
    public final long f41954e;

    /* JADX INFO: renamed from: f */
    public final boolean f41955f;

    /* JADX INFO: renamed from: g */
    public final boolean f41956g;

    /* JADX INFO: renamed from: h */
    public final long f41957h;

    /* JADX INFO: renamed from: i */
    public final boolean f41958i;

    /* JADX INFO: renamed from: j */
    public final int f41959j;

    /* JADX INFO: renamed from: k */
    public final long f41960k;

    /* JADX INFO: renamed from: l */
    public final int f41961l;

    /* JADX INFO: renamed from: m */
    public final long f41962m;

    /* JADX INFO: renamed from: n */
    public final long f41963n;

    /* JADX INFO: renamed from: o */
    public final boolean f41964o;

    /* JADX INFO: renamed from: p */
    public final boolean f41965p;

    /* JADX INFO: renamed from: q */
    public final DrmInitData f41966q;

    /* JADX INFO: renamed from: r */
    public final List f41967r;

    /* JADX INFO: renamed from: s */
    public final List f41968s;

    /* JADX INFO: renamed from: t */
    public final Map f41969t;

    /* JADX INFO: renamed from: u */
    public final long f41970u;

    /* JADX INFO: renamed from: v */
    public final ServerControl f41971v;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Part extends SegmentBase {

        /* JADX INFO: renamed from: n */
        public final boolean f41972n;

        /* JADX INFO: renamed from: o */
        public final boolean f41973o;

        public Part(String str, Segment segment, long j3, int i3, long j4, DrmInitData drmInitData, String str2, String str3, long j5, long j6, boolean z2, boolean z3, boolean z4) {
            super(str, segment, j3, i3, j4, drmInitData, str2, str3, j5, j6, z2);
            this.f41972n = z3;
            this.f41973o = z4;
        }

        /* JADX INFO: renamed from: b */
        public Part m35326b(long j3, int i3) {
            return new Part(this.f41979b, this.f41980c, this.f41981d, i3, j3, this.f41984h, this.f41985i, this.f41986j, this.f41987k, this.f41988l, this.f41989m, this.f41972n, this.f41973o);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlaylistType {
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class RenditionReport {

        /* JADX INFO: renamed from: a */
        public final Uri f41974a;

        /* JADX INFO: renamed from: b */
        public final long f41975b;

        /* JADX INFO: renamed from: c */
        public final int f41976c;

        public RenditionReport(Uri uri, long j3, int i3) {
            this.f41974a = uri;
            this.f41975b = j3;
            this.f41976c = i3;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Segment extends SegmentBase {

        /* JADX INFO: renamed from: n */
        public final String f41977n;

        /* JADX INFO: renamed from: o */
        public final List f41978o;

        public Segment(String str, long j3, long j4, String str2, String str3) {
            this(str, null, "", 0L, -1, C16907C.TIME_UNSET, null, str2, str3, j3, j4, false, ImmutableList.m80208z());
        }

        public Segment(String str, Segment segment, String str2, long j3, int i3, long j4, DrmInitData drmInitData, String str3, String str4, long j5, long j6, boolean z2, List list) {
            super(str, segment, j3, i3, j4, drmInitData, str3, str4, j5, j6, z2);
            this.f41977n = str2;
            this.f41978o = ImmutableList.m80205u(list);
        }

        /* JADX INFO: renamed from: b */
        public Segment m35327b(long j3, int i3) {
            ArrayList arrayList = new ArrayList();
            long j4 = j3;
            for (int i4 = 0; i4 < this.f41978o.size(); i4++) {
                Part part = (Part) this.f41978o.get(i4);
                arrayList.add(part.m35326b(j4, i3));
                j4 += part.f41981d;
            }
            return new Segment(this.f41979b, this.f41980c, this.f41977n, this.f41981d, i3, j3, this.f41984h, this.f41985i, this.f41986j, this.f41987k, this.f41988l, this.f41989m, arrayList);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class SegmentBase implements Comparable<Long> {

        /* JADX INFO: renamed from: b */
        public final String f41979b;

        /* JADX INFO: renamed from: c */
        public final Segment f41980c;

        /* JADX INFO: renamed from: d */
        public final long f41981d;

        /* JADX INFO: renamed from: f */
        public final int f41982f;

        /* JADX INFO: renamed from: g */
        public final long f41983g;

        /* JADX INFO: renamed from: h */
        public final DrmInitData f41984h;

        /* JADX INFO: renamed from: i */
        public final String f41985i;

        /* JADX INFO: renamed from: j */
        public final String f41986j;

        /* JADX INFO: renamed from: k */
        public final long f41987k;

        /* JADX INFO: renamed from: l */
        public final long f41988l;

        /* JADX INFO: renamed from: m */
        public final boolean f41989m;

        private SegmentBase(String str, Segment segment, long j3, int i3, long j4, DrmInitData drmInitData, String str2, String str3, long j5, long j6, boolean z2) {
            this.f41979b = str;
            this.f41980c = segment;
            this.f41981d = j3;
            this.f41982f = i3;
            this.f41983g = j4;
            this.f41984h = drmInitData;
            this.f41985i = str2;
            this.f41986j = str3;
            this.f41987k = j5;
            this.f41988l = j6;
            this.f41989m = z2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Long l2) {
            if (this.f41983g > l2.longValue()) {
                return 1;
            }
            return this.f41983g < l2.longValue() ? -1 : 0;
        }
    }

    public static final class ServerControl {

        /* JADX INFO: renamed from: a */
        public final long f41990a;

        /* JADX INFO: renamed from: b */
        public final boolean f41991b;

        /* JADX INFO: renamed from: c */
        public final long f41992c;

        /* JADX INFO: renamed from: d */
        public final long f41993d;

        /* JADX INFO: renamed from: e */
        public final boolean f41994e;

        public ServerControl(long j3, boolean z2, long j4, long j5, boolean z3) {
            this.f41990a = j3;
            this.f41991b = z2;
            this.f41992c = j4;
            this.f41993d = j5;
            this.f41994e = z3;
        }
    }

    public HlsMediaPlaylist(int i3, String str, List list, long j3, boolean z2, long j4, boolean z3, int i4, long j5, int i5, long j6, long j7, boolean z4, boolean z5, boolean z6, DrmInitData drmInitData, List list2, List list3, ServerControl serverControl, Map map) {
        super(str, list, z4);
        this.f41953d = i3;
        this.f41957h = j4;
        this.f41956g = z2;
        this.f41958i = z3;
        this.f41959j = i4;
        this.f41960k = j5;
        this.f41961l = i5;
        this.f41962m = j6;
        this.f41963n = j7;
        this.f41964o = z5;
        this.f41965p = z6;
        this.f41966q = drmInitData;
        this.f41967r = ImmutableList.m80205u(list2);
        this.f41968s = ImmutableList.m80205u(list3);
        this.f41969t = ImmutableMap.m80233c(map);
        if (!list3.isEmpty()) {
            Part part = (Part) Iterables.m80393i(list3);
            this.f41970u = part.f41983g + part.f41981d;
        } else if (list2.isEmpty()) {
            this.f41970u = 0L;
        } else {
            Segment segment = (Segment) Iterables.m80393i(list2);
            this.f41970u = segment.f41983g + segment.f41981d;
        }
        this.f41954e = j3 != C16907C.TIME_UNSET ? j3 >= 0 ? Math.min(this.f41970u, j3) : Math.max(0L, this.f41970u + j3) : C16907C.TIME_UNSET;
        this.f41955f = j3 >= 0;
        this.f41971v = serverControl;
    }

    @Override // androidx.media3.exoplayer.offline.FilterableManifest
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HlsMediaPlaylist copy(List list) {
        return this;
    }

    /* JADX INFO: renamed from: b */
    public HlsMediaPlaylist m35322b(long j3, int i3) {
        return new HlsMediaPlaylist(this.f41953d, this.f42016a, this.f42017b, this.f41954e, this.f41956g, j3, true, i3, this.f41960k, this.f41961l, this.f41962m, this.f41963n, this.f42018c, this.f41964o, this.f41965p, this.f41966q, this.f41967r, this.f41968s, this.f41971v, this.f41969t);
    }

    /* JADX INFO: renamed from: c */
    public HlsMediaPlaylist m35323c() {
        return this.f41964o ? this : new HlsMediaPlaylist(this.f41953d, this.f42016a, this.f42017b, this.f41954e, this.f41956g, this.f41957h, this.f41958i, this.f41959j, this.f41960k, this.f41961l, this.f41962m, this.f41963n, this.f42018c, true, this.f41965p, this.f41966q, this.f41967r, this.f41968s, this.f41971v, this.f41969t);
    }

    /* JADX INFO: renamed from: d */
    public long m35324d() {
        return this.f41957h + this.f41970u;
    }

    /* JADX INFO: renamed from: e */
    public boolean m35325e(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist == null) {
            return true;
        }
        long j3 = this.f41960k;
        long j4 = hlsMediaPlaylist.f41960k;
        if (j3 > j4) {
            return true;
        }
        if (j3 < j4) {
            return false;
        }
        int size = this.f41967r.size() - hlsMediaPlaylist.f41967r.size();
        if (size != 0) {
            return size > 0;
        }
        int size2 = this.f41968s.size();
        int size3 = hlsMediaPlaylist.f41968s.size();
        if (size2 <= size3) {
            return size2 == size3 && this.f41964o && !hlsMediaPlaylist.f41964o;
        }
        return true;
    }
}
