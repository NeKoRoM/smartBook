package androidx.media3.exoplayer.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UriUtil;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.source.chunk.BaseMediaChunkIterator;
import androidx.media3.exoplayer.source.chunk.Chunk;
import androidx.media3.exoplayer.source.chunk.DataChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import androidx.media3.exoplayer.trackselection.BaseTrackSelection;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.primitives.Ints;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes2.dex */
class HlsChunkSource {

    /* JADX INFO: renamed from: a */
    private final HlsExtractorFactory f41698a;

    /* JADX INFO: renamed from: b */
    private final DataSource f41699b;

    /* JADX INFO: renamed from: c */
    private final DataSource f41700c;

    /* JADX INFO: renamed from: d */
    private final TimestampAdjusterProvider f41701d;

    /* JADX INFO: renamed from: e */
    private final Uri[] f41702e;

    /* JADX INFO: renamed from: f */
    private final Format[] f41703f;

    /* JADX INFO: renamed from: g */
    private final HlsPlaylistTracker f41704g;

    /* JADX INFO: renamed from: h */
    private final TrackGroup f41705h;

    /* JADX INFO: renamed from: i */
    private final List f41706i;

    /* JADX INFO: renamed from: k */
    private final PlayerId f41708k;

    /* JADX INFO: renamed from: l */
    private final CmcdConfiguration f41709l;

    /* JADX INFO: renamed from: m */
    private final long f41710m;

    /* JADX INFO: renamed from: n */
    private boolean f41711n;

    /* JADX INFO: renamed from: p */
    private IOException f41713p;

    /* JADX INFO: renamed from: q */
    private Uri f41714q;

    /* JADX INFO: renamed from: r */
    private boolean f41715r;

    /* JADX INFO: renamed from: s */
    private ExoTrackSelection f41716s;

    /* JADX INFO: renamed from: u */
    private boolean f41718u;

    /* JADX INFO: renamed from: v */
    private long f41719v = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: j */
    private final FullSegmentEncryptionKeyCache f41707j = new FullSegmentEncryptionKeyCache(4);

    /* JADX INFO: renamed from: o */
    private byte[] f41712o = Util.f39948f;

    /* JADX INFO: renamed from: t */
    private long f41717t = C16907C.TIME_UNSET;

    private static final class EncryptionKeyChunk extends DataChunk {

        /* JADX INFO: renamed from: l */
        private byte[] f41720l;

        public EncryptionKeyChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i3, Object obj, byte[] bArr) {
            super(dataSource, dataSpec, 3, format, i3, obj, bArr);
        }

        @Override // androidx.media3.exoplayer.source.chunk.DataChunk
        /* JADX INFO: renamed from: e */
        protected void mo35094e(byte[] bArr, int i3) {
            this.f41720l = Arrays.copyOf(bArr, i3);
        }

        /* JADX INFO: renamed from: h */
        public byte[] m35095h() {
            return this.f41720l;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class HlsChunkHolder {

        /* JADX INFO: renamed from: a */
        public Chunk f41721a;

        /* JADX INFO: renamed from: b */
        public boolean f41722b;

        /* JADX INFO: renamed from: c */
        public Uri f41723c;

        public HlsChunkHolder() {
            m35096a();
        }

        /* JADX INFO: renamed from: a */
        public void m35096a() {
            this.f41721a = null;
            this.f41722b = false;
            this.f41723c = null;
        }
    }

    @VisibleForTesting
    static final class HlsMediaPlaylistSegmentIterator extends BaseMediaChunkIterator {

        /* JADX INFO: renamed from: e */
        private final List f41724e;

        /* JADX INFO: renamed from: f */
        private final long f41725f;

        /* JADX INFO: renamed from: g */
        private final String f41726g;

        public HlsMediaPlaylistSegmentIterator(String str, long j3, List list) {
            super(0L, list.size() - 1);
            this.f41726g = str;
            this.f41725f = j3;
            this.f41724e = list;
        }

        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        /* JADX INFO: renamed from: a */
        public long mo35097a() {
            m36316c();
            HlsMediaPlaylist.SegmentBase segmentBase = (HlsMediaPlaylist.SegmentBase) this.f41724e.get((int) m36317d());
            return this.f41725f + segmentBase.f41983g + segmentBase.f41981d;
        }

        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        /* JADX INFO: renamed from: b */
        public long mo35098b() {
            m36316c();
            return this.f41725f + ((HlsMediaPlaylist.SegmentBase) this.f41724e.get((int) m36317d())).f41983g;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class InitializationTrackSelection extends BaseTrackSelection {

        /* JADX INFO: renamed from: h */
        private int f41727h;

        public InitializationTrackSelection(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.f41727h = m36465j(trackGroup.m32404c(iArr[0]));
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public int getSelectedIndex() {
            return this.f41727h;
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public Object getSelectionData() {
            return null;
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public int getSelectionReason() {
            return 0;
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: h */
        public void mo35099h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (mo36045b(this.f41727h, jElapsedRealtime)) {
                for (int i3 = this.f43190b - 1; i3 >= 0; i3--) {
                    if (!mo36045b(i3, jElapsedRealtime)) {
                        this.f41727h = i3;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class SegmentBaseHolder {

        /* JADX INFO: renamed from: a */
        public final HlsMediaPlaylist.SegmentBase f41728a;

        /* JADX INFO: renamed from: b */
        public final long f41729b;

        /* JADX INFO: renamed from: c */
        public final int f41730c;

        /* JADX INFO: renamed from: d */
        public final boolean f41731d;

        public SegmentBaseHolder(HlsMediaPlaylist.SegmentBase segmentBase, long j3, int i3) {
            this.f41728a = segmentBase;
            this.f41729b = j3;
            this.f41730c = i3;
            this.f41731d = (segmentBase instanceof HlsMediaPlaylist.Part) && ((HlsMediaPlaylist.Part) segmentBase).f41973o;
        }
    }

    public HlsChunkSource(HlsExtractorFactory hlsExtractorFactory, HlsPlaylistTracker hlsPlaylistTracker, Uri[] uriArr, Format[] formatArr, HlsDataSourceFactory hlsDataSourceFactory, TransferListener transferListener, TimestampAdjusterProvider timestampAdjusterProvider, long j3, List list, PlayerId playerId, CmcdConfiguration cmcdConfiguration) {
        this.f41698a = hlsExtractorFactory;
        this.f41704g = hlsPlaylistTracker;
        this.f41702e = uriArr;
        this.f41703f = formatArr;
        this.f41701d = timestampAdjusterProvider;
        this.f41710m = j3;
        this.f41706i = list;
        this.f41708k = playerId;
        this.f41709l = cmcdConfiguration;
        DataSource dataSourceMo35058a = hlsDataSourceFactory.mo35058a(1);
        this.f41699b = dataSourceMo35058a;
        if (transferListener != null) {
            dataSourceMo35058a.mo33107c(transferListener);
        }
        this.f41700c = hlsDataSourceFactory.mo35058a(3);
        this.f41705h = new TrackGroup(formatArr);
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < uriArr.length; i3++) {
            if ((formatArr[i3].f38940g & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        this.f41716s = new InitializationTrackSelection(this.f41705h, Ints.m81720n(arrayList));
    }

    /* JADX INFO: renamed from: d */
    private static Uri m35070d(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist.SegmentBase segmentBase) {
        String str;
        if (segmentBase == null || (str = segmentBase.f41985i) == null) {
            return null;
        }
        return UriUtil.m32922e(hlsMediaPlaylist.f42016a, str);
    }

    /* JADX INFO: renamed from: e */
    private boolean m35071e() {
        Format formatM32404c = this.f41705h.m32404c(this.f41716s.getSelectedIndex());
        return (MimeTypes.m32115c(formatM32404c.f38944k) == null || MimeTypes.m32126n(formatM32404c.f38944k) == null) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    private Pair m35072g(HlsMediaChunk hlsMediaChunk, boolean z2, HlsMediaPlaylist hlsMediaPlaylist, long j3, long j4) {
        int i3 = -1;
        if (hlsMediaChunk != null && !z2) {
            if (!hlsMediaChunk.mo35110f()) {
                return new Pair(Long.valueOf(hlsMediaChunk.f43050j), Integer.valueOf(hlsMediaChunk.f41753o));
            }
            Long lValueOf = Long.valueOf(hlsMediaChunk.f41753o == -1 ? hlsMediaChunk.m36358e() : hlsMediaChunk.f43050j);
            int i4 = hlsMediaChunk.f41753o;
            return new Pair(lValueOf, Integer.valueOf(i4 != -1 ? i4 + 1 : -1));
        }
        long j5 = hlsMediaPlaylist.f41970u + j3;
        if (hlsMediaChunk != null && !this.f41715r) {
            j4 = hlsMediaChunk.f43008g;
        }
        if (!hlsMediaPlaylist.f41964o && j4 >= j5) {
            return new Pair(Long.valueOf(hlsMediaPlaylist.f41960k + ((long) hlsMediaPlaylist.f41967r.size())), -1);
        }
        long j6 = j4 - j3;
        int iM32990f = Util.m32990f(hlsMediaPlaylist.f41967r, Long.valueOf(j6), true, !this.f41704g.mo35293f() || hlsMediaChunk == null);
        long j7 = ((long) iM32990f) + hlsMediaPlaylist.f41960k;
        if (iM32990f >= 0) {
            HlsMediaPlaylist.Segment segment = (HlsMediaPlaylist.Segment) hlsMediaPlaylist.f41967r.get(iM32990f);
            List list = j6 < segment.f41983g + segment.f41981d ? segment.f41978o : hlsMediaPlaylist.f41968s;
            for (int i5 = 0; i5 < list.size(); i5++) {
                HlsMediaPlaylist.Part part = (HlsMediaPlaylist.Part) list.get(i5);
                if (j6 < part.f41983g + part.f41981d) {
                    if (!part.f41972n) {
                        break;
                    }
                    j7 += list == hlsMediaPlaylist.f41968s ? 1L : 0L;
                    i3 = i5;
                    break;
                }
            }
        }
        return new Pair(Long.valueOf(j7), Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: h */
    private static SegmentBaseHolder m35073h(HlsMediaPlaylist hlsMediaPlaylist, long j3, int i3) {
        int i4 = (int) (j3 - hlsMediaPlaylist.f41960k);
        if (i4 == hlsMediaPlaylist.f41967r.size()) {
            if (i3 == -1) {
                i3 = 0;
            }
            if (i3 < hlsMediaPlaylist.f41968s.size()) {
                return new SegmentBaseHolder((HlsMediaPlaylist.SegmentBase) hlsMediaPlaylist.f41968s.get(i3), j3, i3);
            }
            return null;
        }
        HlsMediaPlaylist.Segment segment = (HlsMediaPlaylist.Segment) hlsMediaPlaylist.f41967r.get(i4);
        if (i3 == -1) {
            return new SegmentBaseHolder(segment, j3, -1);
        }
        if (i3 < segment.f41978o.size()) {
            return new SegmentBaseHolder((HlsMediaPlaylist.SegmentBase) segment.f41978o.get(i3), j3, i3);
        }
        int i5 = i4 + 1;
        if (i5 < hlsMediaPlaylist.f41967r.size()) {
            return new SegmentBaseHolder((HlsMediaPlaylist.SegmentBase) hlsMediaPlaylist.f41967r.get(i5), j3 + 1, -1);
        }
        if (hlsMediaPlaylist.f41968s.isEmpty()) {
            return null;
        }
        return new SegmentBaseHolder((HlsMediaPlaylist.SegmentBase) hlsMediaPlaylist.f41968s.get(0), j3 + 1, 0);
    }

    /* JADX INFO: renamed from: j */
    static List m35074j(HlsMediaPlaylist hlsMediaPlaylist, long j3, int i3) {
        int i4 = (int) (j3 - hlsMediaPlaylist.f41960k);
        if (i4 < 0 || hlsMediaPlaylist.f41967r.size() < i4) {
            return ImmutableList.m80208z();
        }
        ArrayList arrayList = new ArrayList();
        if (i4 < hlsMediaPlaylist.f41967r.size()) {
            if (i3 != -1) {
                HlsMediaPlaylist.Segment segment = (HlsMediaPlaylist.Segment) hlsMediaPlaylist.f41967r.get(i4);
                if (i3 == 0) {
                    arrayList.add(segment);
                } else if (i3 < segment.f41978o.size()) {
                    List list = segment.f41978o;
                    arrayList.addAll(list.subList(i3, list.size()));
                }
                i4++;
            }
            List list2 = hlsMediaPlaylist.f41967r;
            arrayList.addAll(list2.subList(i4, list2.size()));
            i3 = 0;
        }
        if (hlsMediaPlaylist.f41963n != C16907C.TIME_UNSET) {
            int i5 = i3 != -1 ? i3 : 0;
            if (i5 < hlsMediaPlaylist.f41968s.size()) {
                List list3 = hlsMediaPlaylist.f41968s;
                arrayList.addAll(list3.subList(i5, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: m */
    private Chunk m35075m(Uri uri, int i3, boolean z2, CmcdData.Factory factory) {
        if (uri == null) {
            return null;
        }
        byte[] bArrM35069c = this.f41707j.m35069c(uri);
        if (bArrM35069c != null) {
            this.f41707j.m35068b(uri, bArrM35069c);
            return null;
        }
        DataSpec dataSpecM33130a = new DataSpec.Builder().m33138i(uri).m33131b(1).m33130a();
        if (factory != null) {
            if (z2) {
                factory.m36755g("i");
            }
            dataSpecM33130a = factory.m36751a().m36697a(dataSpecM33130a);
        }
        return new EncryptionKeyChunk(this.f41700c, dataSpecM33130a, this.f41703f[i3], this.f41716s.getSelectionReason(), this.f41716s.getSelectionData(), this.f41712o);
    }

    /* JADX INFO: renamed from: t */
    private long m35076t(long j3) {
        long j4 = this.f41717t;
        return j4 != C16907C.TIME_UNSET ? j4 - j3 : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: x */
    private void m35077x(HlsMediaPlaylist hlsMediaPlaylist) {
        this.f41717t = hlsMediaPlaylist.f41964o ? C16907C.TIME_UNSET : hlsMediaPlaylist.m35324d() - this.f41704g.mo35288a();
    }

    /* JADX INFO: renamed from: a */
    public MediaChunkIterator[] m35078a(HlsMediaChunk hlsMediaChunk, long j3) {
        int i3;
        int iM32405d = hlsMediaChunk == null ? -1 : this.f41705h.m32405d(hlsMediaChunk.f43005d);
        int length = this.f41716s.length();
        MediaChunkIterator[] mediaChunkIteratorArr = new MediaChunkIterator[length];
        boolean z2 = false;
        int i4 = 0;
        while (i4 < length) {
            int indexInTrackGroup = this.f41716s.getIndexInTrackGroup(i4);
            Uri uri = this.f41702e[indexInTrackGroup];
            if (this.f41704g.mo35292e(uri)) {
                HlsMediaPlaylist hlsMediaPlaylistMo35296i = this.f41704g.mo35296i(uri, z2);
                Assertions.m32644e(hlsMediaPlaylistMo35296i);
                long jMo35288a = hlsMediaPlaylistMo35296i.f41957h - this.f41704g.mo35288a();
                i3 = i4;
                Pair pairM35072g = m35072g(hlsMediaChunk, indexInTrackGroup != iM32405d, hlsMediaPlaylistMo35296i, jMo35288a, j3);
                mediaChunkIteratorArr[i3] = new HlsMediaPlaylistSegmentIterator(hlsMediaPlaylistMo35296i.f42016a, jMo35288a, m35074j(hlsMediaPlaylistMo35296i, ((Long) pairM35072g.first).longValue(), ((Integer) pairM35072g.second).intValue()));
            } else {
                mediaChunkIteratorArr[i4] = MediaChunkIterator.f43051a;
                i3 = i4;
            }
            i4 = i3 + 1;
            z2 = false;
        }
        return mediaChunkIteratorArr;
    }

    /* JADX INFO: renamed from: b */
    public long m35079b(long j3, SeekParameters seekParameters) {
        int selectedIndex = this.f41716s.getSelectedIndex();
        Uri[] uriArr = this.f41702e;
        HlsMediaPlaylist hlsMediaPlaylistMo35296i = (selectedIndex >= uriArr.length || selectedIndex == -1) ? null : this.f41704g.mo35296i(uriArr[this.f41716s.getSelectedIndexInTrackGroup()], true);
        if (hlsMediaPlaylistMo35296i == null || hlsMediaPlaylistMo35296i.f41967r.isEmpty() || !hlsMediaPlaylistMo35296i.f42018c) {
            return j3;
        }
        long jMo35288a = hlsMediaPlaylistMo35296i.f41957h - this.f41704g.mo35288a();
        long j4 = j3 - jMo35288a;
        int iM32990f = Util.m32990f(hlsMediaPlaylistMo35296i.f41967r, Long.valueOf(j4), true, true);
        long j5 = ((HlsMediaPlaylist.Segment) hlsMediaPlaylistMo35296i.f41967r.get(iM32990f)).f41983g;
        return seekParameters.m34029a(j4, j5, iM32990f != hlsMediaPlaylistMo35296i.f41967r.size() - 1 ? ((HlsMediaPlaylist.Segment) hlsMediaPlaylistMo35296i.f41967r.get(iM32990f + 1)).f41983g : j5) + jMo35288a;
    }

    /* JADX INFO: renamed from: c */
    public int m35080c(HlsMediaChunk hlsMediaChunk) {
        if (hlsMediaChunk.f41753o == -1) {
            return 1;
        }
        HlsMediaPlaylist hlsMediaPlaylist = (HlsMediaPlaylist) Assertions.m32644e(this.f41704g.mo35296i(this.f41702e[this.f41705h.m32405d(hlsMediaChunk.f43005d)], false));
        int i3 = (int) (hlsMediaChunk.f43050j - hlsMediaPlaylist.f41960k);
        if (i3 < 0) {
            return 1;
        }
        List list = i3 < hlsMediaPlaylist.f41967r.size() ? ((HlsMediaPlaylist.Segment) hlsMediaPlaylist.f41967r.get(i3)).f41978o : hlsMediaPlaylist.f41968s;
        if (hlsMediaChunk.f41753o >= list.size()) {
            return 2;
        }
        HlsMediaPlaylist.Part part = (HlsMediaPlaylist.Part) list.get(hlsMediaChunk.f41753o);
        if (part.f41973o) {
            return 0;
        }
        return Util.m32981c(Uri.parse(UriUtil.m32921d(hlsMediaPlaylist.f42016a, part.f41979b)), hlsMediaChunk.f43003b.f40074a) ? 1 : 2;
    }

    /* JADX INFO: renamed from: f */
    public void m35081f(LoadingInfo loadingInfo, long j3, List list, boolean z2, HlsChunkHolder hlsChunkHolder) {
        HlsMediaPlaylist hlsMediaPlaylist;
        int i3;
        long jMo35288a;
        Uri uri;
        Uri uri2;
        HlsMediaChunk hlsMediaChunk;
        HlsMediaChunk hlsMediaChunk2 = list.isEmpty() ? null : (HlsMediaChunk) Iterables.m80393i(list);
        int iM32405d = hlsMediaChunk2 == null ? -1 : this.f41705h.m32405d(hlsMediaChunk2.f43005d);
        long j4 = loadingInfo.f40670a;
        long jMax = j3 - j4;
        long jM35076t = m35076t(j4);
        if (hlsMediaChunk2 != null && !this.f41715r) {
            long jM36326b = hlsMediaChunk2.m36326b();
            jMax = Math.max(0L, jMax - jM36326b);
            if (jM35076t != C16907C.TIME_UNSET) {
                jM35076t = Math.max(0L, jM35076t - jM36326b);
            }
        }
        long j5 = jM35076t;
        long j6 = jMax;
        this.f41716s.mo35099h(j4, j6, j5, list, m35078a(hlsMediaChunk2, j3));
        int selectedIndexInTrackGroup = this.f41716s.getSelectedIndexInTrackGroup();
        boolean z3 = iM32405d != selectedIndexInTrackGroup;
        Uri uri3 = this.f41702e[selectedIndexInTrackGroup];
        if (!this.f41704g.mo35292e(uri3)) {
            hlsChunkHolder.f41723c = uri3;
            this.f41718u &= uri3.equals(this.f41714q);
            this.f41714q = uri3;
            return;
        }
        HlsMediaPlaylist hlsMediaPlaylistMo35296i = this.f41704g.mo35296i(uri3, true);
        Assertions.m32644e(hlsMediaPlaylistMo35296i);
        this.f41715r = hlsMediaPlaylistMo35296i.f42018c;
        m35077x(hlsMediaPlaylistMo35296i);
        long jMo35288a2 = hlsMediaPlaylistMo35296i.f41957h - this.f41704g.mo35288a();
        int i4 = iM32405d;
        Pair pairM35072g = m35072g(hlsMediaChunk2, z3, hlsMediaPlaylistMo35296i, jMo35288a2, j3);
        long jLongValue = ((Long) pairM35072g.first).longValue();
        int iIntValue = ((Integer) pairM35072g.second).intValue();
        if (jLongValue >= hlsMediaPlaylistMo35296i.f41960k || hlsMediaChunk2 == null || !z3) {
            hlsMediaPlaylist = hlsMediaPlaylistMo35296i;
            i3 = selectedIndexInTrackGroup;
            jMo35288a = jMo35288a2;
            uri = uri3;
        } else {
            Uri uri4 = this.f41702e[i4];
            HlsMediaPlaylist hlsMediaPlaylistMo35296i2 = this.f41704g.mo35296i(uri4, true);
            Assertions.m32644e(hlsMediaPlaylistMo35296i2);
            jMo35288a = hlsMediaPlaylistMo35296i2.f41957h - this.f41704g.mo35288a();
            Pair pairM35072g2 = m35072g(hlsMediaChunk2, false, hlsMediaPlaylistMo35296i2, jMo35288a, j3);
            jLongValue = ((Long) pairM35072g2.first).longValue();
            iIntValue = ((Integer) pairM35072g2.second).intValue();
            uri = uri4;
            hlsMediaPlaylist = hlsMediaPlaylistMo35296i2;
            i3 = i4;
        }
        if (jLongValue < hlsMediaPlaylist.f41960k) {
            this.f41713p = new BehindLiveWindowException();
            return;
        }
        SegmentBaseHolder segmentBaseHolderM35073h = m35073h(hlsMediaPlaylist, jLongValue, iIntValue);
        if (segmentBaseHolderM35073h == null) {
            if (!hlsMediaPlaylist.f41964o) {
                hlsChunkHolder.f41723c = uri;
                this.f41718u &= uri.equals(this.f41714q);
                this.f41714q = uri;
                return;
            } else {
                if (z2 || hlsMediaPlaylist.f41967r.isEmpty()) {
                    hlsChunkHolder.f41722b = true;
                    return;
                }
                segmentBaseHolderM35073h = new SegmentBaseHolder((HlsMediaPlaylist.SegmentBase) Iterables.m80393i(hlsMediaPlaylist.f41967r), (hlsMediaPlaylist.f41960k + ((long) hlsMediaPlaylist.f41967r.size())) - 1, -1);
            }
        }
        SegmentBaseHolder segmentBaseHolder = segmentBaseHolderM35073h;
        this.f41718u = false;
        CmcdData.Factory factoryM36755g = null;
        this.f41714q = null;
        if (this.f41709l != null) {
            uri2 = uri;
            hlsMediaChunk = hlsMediaChunk2;
            factoryM36755g = new CmcdData.Factory(this.f41709l, this.f41716s, Math.max(0L, j6), loadingInfo.f40671b, "h", !hlsMediaPlaylist.f41964o, loadingInfo.m33833b(this.f41719v), list.isEmpty()).m36755g(m35071e() ? "av" : CmcdData.Factory.m36749c(this.f41716s));
            if (iIntValue == -1) {
                jLongValue = jLongValue == -1 ? -1L : jLongValue + 1;
            }
            SegmentBaseHolder segmentBaseHolderM35073h2 = m35073h(hlsMediaPlaylist, jLongValue, iIntValue == -1 ? -1 : iIntValue + 1);
            if (segmentBaseHolderM35073h2 != null) {
                factoryM36755g.m36753e(UriUtil.m32918a(UriUtil.m32922e(hlsMediaPlaylist.f42016a, segmentBaseHolder.f41728a.f41979b), UriUtil.m32922e(hlsMediaPlaylist.f42016a, segmentBaseHolderM35073h2.f41728a.f41979b)));
                String string = segmentBaseHolderM35073h2.f41728a.f41987k + "-";
                if (segmentBaseHolderM35073h2.f41728a.f41988l != -1) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(string);
                    HlsMediaPlaylist.SegmentBase segmentBase = segmentBaseHolderM35073h2.f41728a;
                    sb.append(segmentBase.f41987k + segmentBase.f41988l);
                    string = sb.toString();
                }
                factoryM36755g.m36754f(string);
            }
        } else {
            uri2 = uri;
            hlsMediaChunk = hlsMediaChunk2;
        }
        CmcdData.Factory factory = factoryM36755g;
        this.f41719v = SystemClock.elapsedRealtime();
        Uri uriM35070d = m35070d(hlsMediaPlaylist, segmentBaseHolder.f41728a.f41980c);
        Chunk chunkM35075m = m35075m(uriM35070d, i3, true, factory);
        hlsChunkHolder.f41721a = chunkM35075m;
        if (chunkM35075m != null) {
            return;
        }
        Uri uriM35070d2 = m35070d(hlsMediaPlaylist, segmentBaseHolder.f41728a);
        Chunk chunkM35075m2 = m35075m(uriM35070d2, i3, false, factory);
        hlsChunkHolder.f41721a = chunkM35075m2;
        if (chunkM35075m2 != null) {
            return;
        }
        boolean zM35109u = HlsMediaChunk.m35109u(hlsMediaChunk, uri2, hlsMediaPlaylist, segmentBaseHolder, jMo35288a);
        if (zM35109u && segmentBaseHolder.f41731d) {
            return;
        }
        hlsChunkHolder.f41721a = HlsMediaChunk.m35101h(this.f41698a, this.f41699b, this.f41703f[i3], jMo35288a, hlsMediaPlaylist, segmentBaseHolder, uri2, this.f41706i, this.f41716s.getSelectionReason(), this.f41716s.getSelectionData(), this.f41711n, this.f41701d, this.f41710m, hlsMediaChunk, this.f41707j.m35067a(uriM35070d2), this.f41707j.m35067a(uriM35070d), zM35109u, this.f41708k, factory);
    }

    /* JADX INFO: renamed from: i */
    public int m35082i(long j3, List list) {
        return (this.f41713p != null || this.f41716s.length() < 2) ? list.size() : this.f41716s.evaluateQueueSize(j3, list);
    }

    /* JADX INFO: renamed from: k */
    public TrackGroup m35083k() {
        return this.f41705h;
    }

    /* JADX INFO: renamed from: l */
    public ExoTrackSelection m35084l() {
        return this.f41716s;
    }

    /* JADX INFO: renamed from: n */
    public boolean m35085n(Chunk chunk, long j3) {
        ExoTrackSelection exoTrackSelection = this.f41716s;
        return exoTrackSelection.mo36046c(exoTrackSelection.indexOf(this.f41705h.m32405d(chunk.f43005d)), j3);
    }

    /* JADX INFO: renamed from: o */
    public void m35086o() throws IOException {
        IOException iOException = this.f41713p;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.f41714q;
        if (uri == null || !this.f41718u) {
            return;
        }
        this.f41704g.mo35289b(uri);
    }

    /* JADX INFO: renamed from: p */
    public boolean m35087p(Uri uri) {
        return Util.m33024r(this.f41702e, uri);
    }

    /* JADX INFO: renamed from: q */
    public void m35088q(Chunk chunk) {
        if (chunk instanceof EncryptionKeyChunk) {
            EncryptionKeyChunk encryptionKeyChunk = (EncryptionKeyChunk) chunk;
            this.f41712o = encryptionKeyChunk.m36356f();
            this.f41707j.m35068b(encryptionKeyChunk.f43003b.f40074a, (byte[]) Assertions.m32644e(encryptionKeyChunk.m35095h()));
        }
    }

    /* JADX INFO: renamed from: r */
    public boolean m35089r(Uri uri, long j3) {
        int iIndexOf;
        int i3 = 0;
        while (true) {
            Uri[] uriArr = this.f41702e;
            if (i3 >= uriArr.length) {
                i3 = -1;
                break;
            }
            if (uriArr[i3].equals(uri)) {
                break;
            }
            i3++;
        }
        if (i3 == -1 || (iIndexOf = this.f41716s.indexOf(i3)) == -1) {
            return true;
        }
        this.f41718u |= uri.equals(this.f41714q);
        return j3 == C16907C.TIME_UNSET || (this.f41716s.mo36046c(iIndexOf, j3) && this.f41704g.mo35294g(uri, j3));
    }

    /* JADX INFO: renamed from: s */
    public void m35090s() {
        this.f41713p = null;
    }

    /* JADX INFO: renamed from: u */
    public void m35091u(boolean z2) {
        this.f41711n = z2;
    }

    /* JADX INFO: renamed from: v */
    public void m35092v(ExoTrackSelection exoTrackSelection) {
        this.f41716s = exoTrackSelection;
    }

    /* JADX INFO: renamed from: w */
    public boolean m35093w(long j3, Chunk chunk, List list) {
        if (this.f41713p != null) {
            return false;
        }
        return this.f41716s.mo36050g(j3, chunk, list);
    }
}
