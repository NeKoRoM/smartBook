package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.BaseMediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.DataChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.trackselection.BaseTrackSelection;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.primitives.Ints;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
class HlsChunkSource {

    /* JADX INFO: renamed from: a */
    private final HlsExtractorFactory f77796a;

    /* JADX INFO: renamed from: b */
    private final DataSource f77797b;

    /* JADX INFO: renamed from: c */
    private final DataSource f77798c;

    /* JADX INFO: renamed from: d */
    private final TimestampAdjusterProvider f77799d;

    /* JADX INFO: renamed from: e */
    private final Uri[] f77800e;

    /* JADX INFO: renamed from: f */
    private final Format[] f77801f;

    /* JADX INFO: renamed from: g */
    private final HlsPlaylistTracker f77802g;

    /* JADX INFO: renamed from: h */
    private final TrackGroup f77803h;

    /* JADX INFO: renamed from: i */
    private final List f77804i;

    /* JADX INFO: renamed from: k */
    private final PlayerId f77806k;

    /* JADX INFO: renamed from: l */
    private final CmcdConfiguration f77807l;

    /* JADX INFO: renamed from: m */
    private final long f77808m;

    /* JADX INFO: renamed from: n */
    private boolean f77809n;

    /* JADX INFO: renamed from: p */
    private IOException f77811p;

    /* JADX INFO: renamed from: q */
    private Uri f77812q;

    /* JADX INFO: renamed from: r */
    private boolean f77813r;

    /* JADX INFO: renamed from: s */
    private ExoTrackSelection f77814s;

    /* JADX INFO: renamed from: u */
    private boolean f77816u;

    /* JADX INFO: renamed from: j */
    private final FullSegmentEncryptionKeyCache f77805j = new FullSegmentEncryptionKeyCache(4);

    /* JADX INFO: renamed from: o */
    private byte[] f77810o = Util.f80622f;

    /* JADX INFO: renamed from: t */
    private long f77815t = C16907C.TIME_UNSET;

    /* JADX INFO: loaded from: classes2.dex */
    private static final class EncryptionKeyChunk extends DataChunk {

        /* JADX INFO: renamed from: l */
        private byte[] f77817l;

        public EncryptionKeyChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i3, Object obj, byte[] bArr) {
            super(dataSource, dataSpec, 3, format, i3, obj, bArr);
        }

        @Override // com.google.android.exoplayer2.source.chunk.DataChunk
        /* JADX INFO: renamed from: e */
        protected void mo71222e(byte[] bArr, int i3) {
            this.f77817l = Arrays.copyOf(bArr, i3);
        }

        /* JADX INFO: renamed from: h */
        public byte[] m71542h() {
            return this.f77817l;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class HlsChunkHolder {

        /* JADX INFO: renamed from: a */
        public Chunk f77818a;

        /* JADX INFO: renamed from: b */
        public boolean f77819b;

        /* JADX INFO: renamed from: c */
        public Uri f77820c;

        public HlsChunkHolder() {
            m71543a();
        }

        /* JADX INFO: renamed from: a */
        public void m71543a() {
            this.f77818a = null;
            this.f77819b = false;
            this.f77820c = null;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @VisibleForTesting
    static final class HlsMediaPlaylistSegmentIterator extends BaseMediaChunkIterator {

        /* JADX INFO: renamed from: e */
        private final List f77821e;

        /* JADX INFO: renamed from: f */
        private final long f77822f;

        /* JADX INFO: renamed from: g */
        private final String f77823g;

        public HlsMediaPlaylistSegmentIterator(String str, long j3, List list) {
            super(0L, list.size() - 1);
            this.f77823g = str;
            this.f77822f = j3;
            this.f77821e = list;
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* JADX INFO: renamed from: a */
        public long mo71225a() {
            m71165c();
            HlsMediaPlaylist.SegmentBase segmentBase = (HlsMediaPlaylist.SegmentBase) this.f77821e.get((int) m71166d());
            return this.f77822f + segmentBase.f78081g + segmentBase.f78079d;
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* JADX INFO: renamed from: b */
        public long mo71226b() {
            m71165c();
            return this.f77822f + ((HlsMediaPlaylist.SegmentBase) this.f77821e.get((int) m71166d())).f78081g;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class InitializationTrackSelection extends BaseTrackSelection {

        /* JADX INFO: renamed from: h */
        private int f77824h;

        public InitializationTrackSelection(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.f77824h = mo70852i(trackGroup.m71032c(iArr[0]));
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public int getSelectedIndex() {
            return this.f77824h;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public Object getSelectionData() {
            return null;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public int getSelectionReason() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: h */
        public void mo70470h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (mo70846b(this.f77824h, jElapsedRealtime)) {
                for (int i3 = this.f79234b - 1; i3 >= 0; i3--) {
                    if (!mo70846b(i3, jElapsedRealtime)) {
                        this.f77824h = i3;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class SegmentBaseHolder {

        /* JADX INFO: renamed from: a */
        public final HlsMediaPlaylist.SegmentBase f77825a;

        /* JADX INFO: renamed from: b */
        public final long f77826b;

        /* JADX INFO: renamed from: c */
        public final int f77827c;

        /* JADX INFO: renamed from: d */
        public final boolean f77828d;

        public SegmentBaseHolder(HlsMediaPlaylist.SegmentBase segmentBase, long j3, int i3) {
            this.f77825a = segmentBase;
            this.f77826b = j3;
            this.f77827c = i3;
            this.f77828d = (segmentBase instanceof HlsMediaPlaylist.Part) && ((HlsMediaPlaylist.Part) segmentBase).f78071o;
        }
    }

    public HlsChunkSource(HlsExtractorFactory hlsExtractorFactory, HlsPlaylistTracker hlsPlaylistTracker, Uri[] uriArr, Format[] formatArr, HlsDataSourceFactory hlsDataSourceFactory, TransferListener transferListener, TimestampAdjusterProvider timestampAdjusterProvider, long j3, List list, PlayerId playerId, CmcdConfiguration cmcdConfiguration) {
        this.f77796a = hlsExtractorFactory;
        this.f77802g = hlsPlaylistTracker;
        this.f77800e = uriArr;
        this.f77801f = formatArr;
        this.f77799d = timestampAdjusterProvider;
        this.f77808m = j3;
        this.f77804i = list;
        this.f77806k = playerId;
        this.f77807l = cmcdConfiguration;
        DataSource dataSourceMo71506a = hlsDataSourceFactory.mo71506a(1);
        this.f77797b = dataSourceMo71506a;
        if (transferListener != null) {
            dataSourceMo71506a.mo70780d(transferListener);
        }
        this.f77798c = hlsDataSourceFactory.mo71506a(3);
        this.f77803h = new TrackGroup(formatArr);
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < uriArr.length; i3++) {
            if ((formatArr[i3].f73590g & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        this.f77814s = new InitializationTrackSelection(this.f77803h, Ints.m81720n(arrayList));
    }

    /* JADX INFO: renamed from: d */
    private static Uri m71518d(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist.SegmentBase segmentBase) {
        String str;
        if (segmentBase == null || (str = segmentBase.f78083i) == null) {
            return null;
        }
        return UriUtil.m73956e(hlsMediaPlaylist.f78114a, str);
    }

    /* JADX INFO: renamed from: e */
    private boolean m71519e() {
        Format formatM71032c = this.f77803h.m71032c(this.f77814s.getSelectedIndex());
        return (MimeTypes.m73766c(formatM71032c.f73594k) == null || MimeTypes.m73777n(formatM71032c.f73594k) == null) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    private Pair m71520g(HlsMediaChunk hlsMediaChunk, boolean z2, HlsMediaPlaylist hlsMediaPlaylist, long j3, long j4) {
        int i3 = -1;
        if (hlsMediaChunk != null && !z2) {
            if (!hlsMediaChunk.mo71219f()) {
                return new Pair(Long.valueOf(hlsMediaChunk.f77490j), Integer.valueOf(hlsMediaChunk.f77850o));
            }
            Long lValueOf = Long.valueOf(hlsMediaChunk.f77850o == -1 ? hlsMediaChunk.mo71218e() : hlsMediaChunk.f77490j);
            int i4 = hlsMediaChunk.f77850o;
            return new Pair(lValueOf, Integer.valueOf(i4 != -1 ? i4 + 1 : -1));
        }
        long j5 = hlsMediaPlaylist.f78068u + j3;
        if (hlsMediaChunk != null && !this.f77813r) {
            j4 = hlsMediaChunk.f77445g;
        }
        if (!hlsMediaPlaylist.f78062o && j4 >= j5) {
            return new Pair(Long.valueOf(hlsMediaPlaylist.f78058k + ((long) hlsMediaPlaylist.f78065r.size())), -1);
        }
        long j6 = j4 - j3;
        int iM74027g = Util.m74027g(hlsMediaPlaylist.f78065r, Long.valueOf(j6), true, !this.f77802g.mo71698f() || hlsMediaChunk == null);
        long j7 = ((long) iM74027g) + hlsMediaPlaylist.f78058k;
        if (iM74027g >= 0) {
            HlsMediaPlaylist.Segment segment = (HlsMediaPlaylist.Segment) hlsMediaPlaylist.f78065r.get(iM74027g);
            List list = j6 < segment.f78081g + segment.f78079d ? segment.f78076o : hlsMediaPlaylist.f78066s;
            for (int i5 = 0; i5 < list.size(); i5++) {
                HlsMediaPlaylist.Part part = (HlsMediaPlaylist.Part) list.get(i5);
                if (j6 < part.f78081g + part.f78079d) {
                    if (!part.f78070n) {
                        break;
                    }
                    j7 += list == hlsMediaPlaylist.f78066s ? 1L : 0L;
                    i3 = i5;
                    break;
                }
            }
        }
        return new Pair(Long.valueOf(j7), Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: h */
    private static SegmentBaseHolder m71521h(HlsMediaPlaylist hlsMediaPlaylist, long j3, int i3) {
        int i4 = (int) (j3 - hlsMediaPlaylist.f78058k);
        if (i4 == hlsMediaPlaylist.f78065r.size()) {
            if (i3 == -1) {
                i3 = 0;
            }
            if (i3 < hlsMediaPlaylist.f78066s.size()) {
                return new SegmentBaseHolder((HlsMediaPlaylist.SegmentBase) hlsMediaPlaylist.f78066s.get(i3), j3, i3);
            }
            return null;
        }
        HlsMediaPlaylist.Segment segment = (HlsMediaPlaylist.Segment) hlsMediaPlaylist.f78065r.get(i4);
        if (i3 == -1) {
            return new SegmentBaseHolder(segment, j3, -1);
        }
        if (i3 < segment.f78076o.size()) {
            return new SegmentBaseHolder((HlsMediaPlaylist.SegmentBase) segment.f78076o.get(i3), j3, i3);
        }
        int i5 = i4 + 1;
        if (i5 < hlsMediaPlaylist.f78065r.size()) {
            return new SegmentBaseHolder((HlsMediaPlaylist.SegmentBase) hlsMediaPlaylist.f78065r.get(i5), j3 + 1, -1);
        }
        if (hlsMediaPlaylist.f78066s.isEmpty()) {
            return null;
        }
        return new SegmentBaseHolder((HlsMediaPlaylist.SegmentBase) hlsMediaPlaylist.f78066s.get(0), j3 + 1, 0);
    }

    /* JADX INFO: renamed from: j */
    static List m71522j(HlsMediaPlaylist hlsMediaPlaylist, long j3, int i3) {
        int i4 = (int) (j3 - hlsMediaPlaylist.f78058k);
        if (i4 < 0 || hlsMediaPlaylist.f78065r.size() < i4) {
            return ImmutableList.m80208z();
        }
        ArrayList arrayList = new ArrayList();
        if (i4 < hlsMediaPlaylist.f78065r.size()) {
            if (i3 != -1) {
                HlsMediaPlaylist.Segment segment = (HlsMediaPlaylist.Segment) hlsMediaPlaylist.f78065r.get(i4);
                if (i3 == 0) {
                    arrayList.add(segment);
                } else if (i3 < segment.f78076o.size()) {
                    List list = segment.f78076o;
                    arrayList.addAll(list.subList(i3, list.size()));
                }
                i4++;
            }
            List list2 = hlsMediaPlaylist.f78065r;
            arrayList.addAll(list2.subList(i4, list2.size()));
            i3 = 0;
        }
        if (hlsMediaPlaylist.f78061n != C16907C.TIME_UNSET) {
            int i5 = i3 != -1 ? i3 : 0;
            if (i5 < hlsMediaPlaylist.f78066s.size()) {
                List list3 = hlsMediaPlaylist.f78066s;
                arrayList.addAll(list3.subList(i5, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: m */
    private Chunk m71523m(Uri uri, int i3, boolean z2, CmcdHeadersFactory cmcdHeadersFactory) {
        if (uri == null) {
            return null;
        }
        byte[] bArrM71517c = this.f77805j.m71517c(uri);
        if (bArrM71517c != null) {
            this.f77805j.m71516b(uri, bArrM71517c);
            return null;
        }
        ImmutableMap immutableMapM80234p = ImmutableMap.m80234p();
        if (cmcdHeadersFactory != null) {
            if (z2) {
                cmcdHeadersFactory.m73243e("i");
            }
            immutableMapM80234p = cmcdHeadersFactory.m73241a();
        }
        return new EncryptionKeyChunk(this.f77798c, new DataSpec.Builder().m73302i(uri).m73295b(1).m73298e(immutableMapM80234p).m73294a(), this.f77801f[i3], this.f77814s.getSelectionReason(), this.f77814s.getSelectionData(), this.f77810o);
    }

    /* JADX INFO: renamed from: t */
    private long m71524t(long j3) {
        long j4 = this.f77815t;
        return j4 != C16907C.TIME_UNSET ? j4 - j3 : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: x */
    private void m71525x(HlsMediaPlaylist hlsMediaPlaylist) {
        this.f77815t = hlsMediaPlaylist.f78062o ? C16907C.TIME_UNSET : hlsMediaPlaylist.m71729d() - this.f77802g.mo71693a();
    }

    /* JADX INFO: renamed from: a */
    public MediaChunkIterator[] m71526a(HlsMediaChunk hlsMediaChunk, long j3) {
        int i3;
        int iM71033d = hlsMediaChunk == null ? -1 : this.f77803h.m71033d(hlsMediaChunk.f77442d);
        int length = this.f77814s.length();
        MediaChunkIterator[] mediaChunkIteratorArr = new MediaChunkIterator[length];
        boolean z2 = false;
        int i4 = 0;
        while (i4 < length) {
            int indexInTrackGroup = this.f77814s.getIndexInTrackGroup(i4);
            Uri uri = this.f77800e[indexInTrackGroup];
            if (this.f77802g.mo71697e(uri)) {
                HlsMediaPlaylist hlsMediaPlaylistMo71701i = this.f77802g.mo71701i(uri, z2);
                Assertions.m73586e(hlsMediaPlaylistMo71701i);
                long jMo71693a = hlsMediaPlaylistMo71701i.f78055h - this.f77802g.mo71693a();
                i3 = i4;
                Pair pairM71520g = m71520g(hlsMediaChunk, indexInTrackGroup != iM71033d, hlsMediaPlaylistMo71701i, jMo71693a, j3);
                mediaChunkIteratorArr[i3] = new HlsMediaPlaylistSegmentIterator(hlsMediaPlaylistMo71701i.f78114a, jMo71693a, m71522j(hlsMediaPlaylistMo71701i, ((Long) pairM71520g.first).longValue(), ((Integer) pairM71520g.second).intValue()));
            } else {
                mediaChunkIteratorArr[i4] = MediaChunkIterator.f77491a;
                i3 = i4;
            }
            i4 = i3 + 1;
            z2 = false;
        }
        return mediaChunkIteratorArr;
    }

    /* JADX INFO: renamed from: b */
    public long m71527b(long j3, SeekParameters seekParameters) {
        int selectedIndex = this.f77814s.getSelectedIndex();
        Uri[] uriArr = this.f77800e;
        HlsMediaPlaylist hlsMediaPlaylistMo71701i = (selectedIndex >= uriArr.length || selectedIndex == -1) ? null : this.f77802g.mo71701i(uriArr[this.f77814s.getSelectedIndexInTrackGroup()], true);
        if (hlsMediaPlaylistMo71701i == null || hlsMediaPlaylistMo71701i.f78065r.isEmpty() || !hlsMediaPlaylistMo71701i.f78116c) {
            return j3;
        }
        long jMo71693a = hlsMediaPlaylistMo71701i.f78055h - this.f77802g.mo71693a();
        long j4 = j3 - jMo71693a;
        int iM74027g = Util.m74027g(hlsMediaPlaylistMo71701i.f78065r, Long.valueOf(j4), true, true);
        long j5 = ((HlsMediaPlaylist.Segment) hlsMediaPlaylistMo71701i.f78065r.get(iM74027g)).f78081g;
        return seekParameters.m68037a(j4, j5, iM74027g != hlsMediaPlaylistMo71701i.f78065r.size() - 1 ? ((HlsMediaPlaylist.Segment) hlsMediaPlaylistMo71701i.f78065r.get(iM74027g + 1)).f78081g : j5) + jMo71693a;
    }

    /* JADX INFO: renamed from: c */
    public int m71528c(HlsMediaChunk hlsMediaChunk) {
        if (hlsMediaChunk.f77850o == -1) {
            return 1;
        }
        HlsMediaPlaylist hlsMediaPlaylist = (HlsMediaPlaylist) Assertions.m73586e(this.f77802g.mo71701i(this.f77800e[this.f77803h.m71033d(hlsMediaChunk.f77442d)], false));
        int i3 = (int) (hlsMediaChunk.f77490j - hlsMediaPlaylist.f78058k);
        if (i3 < 0) {
            return 1;
        }
        List list = i3 < hlsMediaPlaylist.f78065r.size() ? ((HlsMediaPlaylist.Segment) hlsMediaPlaylist.f78065r.get(i3)).f78076o : hlsMediaPlaylist.f78066s;
        if (hlsMediaChunk.f77850o >= list.size()) {
            return 2;
        }
        HlsMediaPlaylist.Part part = (HlsMediaPlaylist.Part) list.get(hlsMediaChunk.f77850o);
        if (part.f78071o) {
            return 0;
        }
        return Util.m74015c(Uri.parse(UriUtil.m73955d(hlsMediaPlaylist.f78114a, part.f78077b)), hlsMediaChunk.f77440b.f80035a) ? 1 : 2;
    }

    /* JADX INFO: renamed from: f */
    public void m71529f(long j3, long j4, List list, boolean z2, HlsChunkHolder hlsChunkHolder) {
        HlsMediaPlaylist hlsMediaPlaylist;
        long jMo71693a;
        Uri uri;
        int i3;
        CmcdHeadersFactory cmcdHeadersFactoryM73243e;
        HlsMediaChunk hlsMediaChunk = list.isEmpty() ? null : (HlsMediaChunk) Iterables.m80393i(list);
        int iM71033d = hlsMediaChunk == null ? -1 : this.f77803h.m71033d(hlsMediaChunk.f77442d);
        long jMax = j4 - j3;
        long jM71524t = m71524t(j3);
        if (hlsMediaChunk != null && !this.f77813r) {
            long jM71179b = hlsMediaChunk.m71179b();
            jMax = Math.max(0L, jMax - jM71179b);
            if (jM71524t != C16907C.TIME_UNSET) {
                jM71524t = Math.max(0L, jM71524t - jM71179b);
            }
        }
        long j5 = jMax;
        this.f77814s.mo70470h(j3, j5, jM71524t, list, m71526a(hlsMediaChunk, j4));
        int selectedIndexInTrackGroup = this.f77814s.getSelectedIndexInTrackGroup();
        boolean z3 = iM71033d != selectedIndexInTrackGroup;
        Uri uri2 = this.f77800e[selectedIndexInTrackGroup];
        if (!this.f77802g.mo71697e(uri2)) {
            hlsChunkHolder.f77820c = uri2;
            this.f77816u &= uri2.equals(this.f77812q);
            this.f77812q = uri2;
            return;
        }
        HlsMediaPlaylist hlsMediaPlaylistMo71701i = this.f77802g.mo71701i(uri2, true);
        Assertions.m73586e(hlsMediaPlaylistMo71701i);
        this.f77813r = hlsMediaPlaylistMo71701i.f78116c;
        m71525x(hlsMediaPlaylistMo71701i);
        long jMo71693a2 = hlsMediaPlaylistMo71701i.f78055h - this.f77802g.mo71693a();
        Pair pairM71520g = m71520g(hlsMediaChunk, z3, hlsMediaPlaylistMo71701i, jMo71693a2, j4);
        long jLongValue = ((Long) pairM71520g.first).longValue();
        int iIntValue = ((Integer) pairM71520g.second).intValue();
        if (jLongValue >= hlsMediaPlaylistMo71701i.f78058k || hlsMediaChunk == null || !z3) {
            hlsMediaPlaylist = hlsMediaPlaylistMo71701i;
            jMo71693a = jMo71693a2;
            uri = uri2;
            i3 = selectedIndexInTrackGroup;
        } else {
            Uri uri3 = this.f77800e[iM71033d];
            HlsMediaPlaylist hlsMediaPlaylistMo71701i2 = this.f77802g.mo71701i(uri3, true);
            Assertions.m73586e(hlsMediaPlaylistMo71701i2);
            jMo71693a = hlsMediaPlaylistMo71701i2.f78055h - this.f77802g.mo71693a();
            Pair pairM71520g2 = m71520g(hlsMediaChunk, false, hlsMediaPlaylistMo71701i2, jMo71693a, j4);
            jLongValue = ((Long) pairM71520g2.first).longValue();
            iIntValue = ((Integer) pairM71520g2.second).intValue();
            i3 = iM71033d;
            uri = uri3;
            hlsMediaPlaylist = hlsMediaPlaylistMo71701i2;
        }
        if (jLongValue < hlsMediaPlaylist.f78058k) {
            this.f77811p = new BehindLiveWindowException();
            return;
        }
        SegmentBaseHolder segmentBaseHolderM71521h = m71521h(hlsMediaPlaylist, jLongValue, iIntValue);
        if (segmentBaseHolderM71521h == null) {
            if (!hlsMediaPlaylist.f78062o) {
                hlsChunkHolder.f77820c = uri;
                this.f77816u &= uri.equals(this.f77812q);
                this.f77812q = uri;
                return;
            } else {
                if (z2 || hlsMediaPlaylist.f78065r.isEmpty()) {
                    hlsChunkHolder.f77819b = true;
                    return;
                }
                segmentBaseHolderM71521h = new SegmentBaseHolder((HlsMediaPlaylist.SegmentBase) Iterables.m80393i(hlsMediaPlaylist.f78065r), (hlsMediaPlaylist.f78058k + ((long) hlsMediaPlaylist.f78065r.size())) - 1, -1);
            }
        }
        this.f77816u = false;
        this.f77812q = null;
        CmcdConfiguration cmcdConfiguration = this.f77807l;
        if (cmcdConfiguration == null) {
            cmcdHeadersFactoryM73243e = null;
        } else {
            cmcdHeadersFactoryM73243e = new CmcdHeadersFactory(cmcdConfiguration, this.f77814s, j5, "h", !hlsMediaPlaylist.f78062o).m73243e(m71519e() ? "av" : CmcdHeadersFactory.m73240c(this.f77814s));
        }
        Uri uriM71518d = m71518d(hlsMediaPlaylist, segmentBaseHolderM71521h.f77825a.f78078c);
        Chunk chunkM71523m = m71523m(uriM71518d, i3, true, cmcdHeadersFactoryM73243e);
        hlsChunkHolder.f77818a = chunkM71523m;
        if (chunkM71523m != null) {
            return;
        }
        Uri uriM71518d2 = m71518d(hlsMediaPlaylist, segmentBaseHolderM71521h.f77825a);
        Chunk chunkM71523m2 = m71523m(uriM71518d2, i3, false, cmcdHeadersFactoryM73243e);
        hlsChunkHolder.f77818a = chunkM71523m2;
        if (chunkM71523m2 != null) {
            return;
        }
        boolean zM71553u = HlsMediaChunk.m71553u(hlsMediaChunk, uri, hlsMediaPlaylist, segmentBaseHolderM71521h, jMo71693a);
        if (zM71553u && segmentBaseHolderM71521h.f77828d) {
            return;
        }
        hlsChunkHolder.f77818a = HlsMediaChunk.m71545h(this.f77796a, this.f77797b, this.f77801f[i3], jMo71693a, hlsMediaPlaylist, segmentBaseHolderM71521h, uri, this.f77804i, this.f77814s.getSelectionReason(), this.f77814s.getSelectionData(), this.f77809n, this.f77799d, this.f77808m, hlsMediaChunk, this.f77805j.m71515a(uriM71518d2), this.f77805j.m71515a(uriM71518d), zM71553u, this.f77806k, cmcdHeadersFactoryM73243e);
    }

    /* JADX INFO: renamed from: i */
    public int m71530i(long j3, List list) {
        return (this.f77811p != null || this.f77814s.length() < 2) ? list.size() : this.f77814s.evaluateQueueSize(j3, list);
    }

    /* JADX INFO: renamed from: k */
    public TrackGroup m71531k() {
        return this.f77803h;
    }

    /* JADX INFO: renamed from: l */
    public ExoTrackSelection m71532l() {
        return this.f77814s;
    }

    /* JADX INFO: renamed from: n */
    public boolean m71533n(Chunk chunk, long j3) {
        ExoTrackSelection exoTrackSelection = this.f77814s;
        return exoTrackSelection.mo70847c(exoTrackSelection.indexOf(this.f77803h.m71033d(chunk.f77442d)), j3);
    }

    /* JADX INFO: renamed from: o */
    public void m71534o() throws IOException {
        IOException iOException = this.f77811p;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.f77812q;
        if (uri == null || !this.f77816u) {
            return;
        }
        this.f77802g.mo71694b(uri);
    }

    /* JADX INFO: renamed from: p */
    public boolean m71535p(Uri uri) {
        return Util.m74054s(this.f77800e, uri);
    }

    /* JADX INFO: renamed from: q */
    public void m71536q(Chunk chunk) {
        if (chunk instanceof EncryptionKeyChunk) {
            EncryptionKeyChunk encryptionKeyChunk = (EncryptionKeyChunk) chunk;
            this.f77810o = encryptionKeyChunk.m71223f();
            this.f77805j.m71516b(encryptionKeyChunk.f77440b.f80035a, (byte[]) Assertions.m73586e(encryptionKeyChunk.m71542h()));
        }
    }

    /* JADX INFO: renamed from: r */
    public boolean m71537r(Uri uri, long j3) {
        int iIndexOf;
        int i3 = 0;
        while (true) {
            Uri[] uriArr = this.f77800e;
            if (i3 >= uriArr.length) {
                i3 = -1;
                break;
            }
            if (uriArr[i3].equals(uri)) {
                break;
            }
            i3++;
        }
        if (i3 == -1 || (iIndexOf = this.f77814s.indexOf(i3)) == -1) {
            return true;
        }
        this.f77816u |= uri.equals(this.f77812q);
        return j3 == C16907C.TIME_UNSET || (this.f77814s.mo70847c(iIndexOf, j3) && this.f77802g.mo71699g(uri, j3));
    }

    /* JADX INFO: renamed from: s */
    public void m71538s() {
        this.f77811p = null;
    }

    /* JADX INFO: renamed from: u */
    public void m71539u(boolean z2) {
        this.f77809n = z2;
    }

    /* JADX INFO: renamed from: v */
    public void m71540v(ExoTrackSelection exoTrackSelection) {
        this.f77814s = exoTrackSelection;
    }

    /* JADX INFO: renamed from: w */
    public boolean m71541w(long j3, Chunk chunk, List list) {
        if (this.f77811p != null) {
            return false;
        }
        return this.f77814s.mo70851g(j3, chunk, list);
    }
}
