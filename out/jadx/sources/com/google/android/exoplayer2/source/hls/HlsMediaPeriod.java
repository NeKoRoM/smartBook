package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.playlist.HlsMultivariantPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class HlsMediaPeriod implements MediaPeriod, HlsPlaylistTracker.PlaylistEventListener {

    /* JADX INFO: renamed from: B */
    private int f77863B;

    /* JADX INFO: renamed from: C */
    private SequenceableLoader f77864C;

    /* JADX INFO: renamed from: b */
    private final HlsExtractorFactory f77865b;

    /* JADX INFO: renamed from: c */
    private final HlsPlaylistTracker f77866c;

    /* JADX INFO: renamed from: d */
    private final HlsDataSourceFactory f77867d;

    /* JADX INFO: renamed from: f */
    private final TransferListener f77868f;

    /* JADX INFO: renamed from: g */
    private final CmcdConfiguration f77869g;

    /* JADX INFO: renamed from: h */
    private final DrmSessionManager f77870h;

    /* JADX INFO: renamed from: i */
    private final DrmSessionEventListener.EventDispatcher f77871i;

    /* JADX INFO: renamed from: j */
    private final LoadErrorHandlingPolicy f77872j;

    /* JADX INFO: renamed from: k */
    private final MediaSourceEventListener.EventDispatcher f77873k;

    /* JADX INFO: renamed from: l */
    private final Allocator f77874l;

    /* JADX INFO: renamed from: o */
    private final CompositeSequenceableLoaderFactory f77877o;

    /* JADX INFO: renamed from: p */
    private final boolean f77878p;

    /* JADX INFO: renamed from: q */
    private final int f77879q;

    /* JADX INFO: renamed from: r */
    private final boolean f77880r;

    /* JADX INFO: renamed from: s */
    private final PlayerId f77881s;

    /* JADX INFO: renamed from: u */
    private final long f77883u;

    /* JADX INFO: renamed from: v */
    private MediaPeriod.Callback f77884v;

    /* JADX INFO: renamed from: w */
    private int f77885w;

    /* JADX INFO: renamed from: x */
    private TrackGroupArray f77886x;

    /* JADX INFO: renamed from: t */
    private final HlsSampleStreamWrapper.Callback f77882t = new SampleStreamWrapperCallback();

    /* JADX INFO: renamed from: m */
    private final IdentityHashMap f77875m = new IdentityHashMap();

    /* JADX INFO: renamed from: n */
    private final TimestampAdjusterProvider f77876n = new TimestampAdjusterProvider();

    /* JADX INFO: renamed from: y */
    private HlsSampleStreamWrapper[] f77887y = new HlsSampleStreamWrapper[0];

    /* JADX INFO: renamed from: z */
    private HlsSampleStreamWrapper[] f77888z = new HlsSampleStreamWrapper[0];

    /* JADX INFO: renamed from: A */
    private int[][] f77862A = new int[0][];

    /* JADX INFO: loaded from: classes9.dex */
    private class SampleStreamWrapperCallback implements HlsSampleStreamWrapper.Callback {
        private SampleStreamWrapperCallback() {
        }

        @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo67543e(HlsSampleStreamWrapper hlsSampleStreamWrapper) {
            HlsMediaPeriod.this.f77884v.mo67543e(HlsMediaPeriod.this);
        }

        @Override // com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.Callback
        /* JADX INFO: renamed from: c */
        public void mo71575c(Uri uri) {
            HlsMediaPeriod.this.f77866c.mo71696d(uri);
        }

        @Override // com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.Callback
        public void onPrepared() {
            if (HlsMediaPeriod.m71559e(HlsMediaPeriod.this) > 0) {
                return;
            }
            int i3 = 0;
            for (HlsSampleStreamWrapper hlsSampleStreamWrapper : HlsMediaPeriod.this.f77887y) {
                i3 += hlsSampleStreamWrapper.getTrackGroups().f77304b;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i3];
            int i4 = 0;
            for (HlsSampleStreamWrapper hlsSampleStreamWrapper2 : HlsMediaPeriod.this.f77887y) {
                int i5 = hlsSampleStreamWrapper2.getTrackGroups().f77304b;
                int i6 = 0;
                while (i6 < i5) {
                    trackGroupArr[i4] = hlsSampleStreamWrapper2.getTrackGroups().m71037b(i6);
                    i6++;
                    i4++;
                }
            }
            HlsMediaPeriod.this.f77886x = new TrackGroupArray(trackGroupArr);
            HlsMediaPeriod.this.f77884v.mo67545g(HlsMediaPeriod.this);
        }
    }

    public HlsMediaPeriod(HlsExtractorFactory hlsExtractorFactory, HlsPlaylistTracker hlsPlaylistTracker, HlsDataSourceFactory hlsDataSourceFactory, TransferListener transferListener, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, Allocator allocator, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, boolean z2, int i3, boolean z3, PlayerId playerId, long j3) {
        this.f77865b = hlsExtractorFactory;
        this.f77866c = hlsPlaylistTracker;
        this.f77867d = hlsDataSourceFactory;
        this.f77868f = transferListener;
        this.f77869g = cmcdConfiguration;
        this.f77870h = drmSessionManager;
        this.f77871i = eventDispatcher;
        this.f77872j = loadErrorHandlingPolicy;
        this.f77873k = eventDispatcher2;
        this.f77874l = allocator;
        this.f77877o = compositeSequenceableLoaderFactory;
        this.f77878p = z2;
        this.f77879q = i3;
        this.f77880r = z3;
        this.f77881s = playerId;
        this.f77883u = j3;
        this.f77864C = compositeSequenceableLoaderFactory.mo70700a(new SequenceableLoader[0]);
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ int m71559e(HlsMediaPeriod hlsMediaPeriod) {
        int i3 = hlsMediaPeriod.f77885w - 1;
        hlsMediaPeriod.f77885w = i3;
        return i3;
    }

    /* JADX INFO: renamed from: k */
    private void m71564k(long j3, List list, List list2, List list3, Map map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < list.size(); i3++) {
            String str = ((HlsMultivariantPlaylist.Rendition) list.get(i3)).f78107d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z2 = true;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    if (Util.m74015c(str, ((HlsMultivariantPlaylist.Rendition) list.get(i4)).f78107d)) {
                        HlsMultivariantPlaylist.Rendition rendition = (HlsMultivariantPlaylist.Rendition) list.get(i4);
                        arrayList3.add(Integer.valueOf(i4));
                        arrayList.add(rendition.f78104a);
                        arrayList2.add(rendition.f78105b);
                        z2 &= Util.m73977K(rendition.f78105b.f73594k, 1) == 1;
                    }
                }
                String str2 = "audio:" + str;
                HlsSampleStreamWrapper hlsSampleStreamWrapperM71567n = m71567n(str2, 1, (Uri[]) arrayList.toArray((Uri[]) Util.m74038k(new Uri[0])), (Format[]) arrayList2.toArray(new Format[0]), null, Collections.emptyList(), map, j3);
                list3.add(Ints.m81720n(arrayList3));
                list2.add(hlsSampleStreamWrapperM71567n);
                if (this.f77878p && z2) {
                    hlsSampleStreamWrapperM71567n.m71628Q(new TrackGroup[]{new TrackGroup(str2, (Format[]) arrayList2.toArray(new Format[0]))}, 0, new int[0]);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
    /* JADX INFO: renamed from: l */
    private void m71565l(HlsMultivariantPlaylist hlsMultivariantPlaylist, long j3, List list, List list2, Map map) {
        boolean z2;
        boolean z3;
        Uri[] uriArr;
        Format[] formatArr;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int size = hlsMultivariantPlaylist.f78095e.size();
        int[] iArr2 = new int[size];
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < hlsMultivariantPlaylist.f78095e.size(); i8++) {
            Format format = ((HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylist.f78095e.get(i8)).f78109b;
            if (format.f73603t > 0 || Util.m73979L(format.f73594k, 2) != null) {
                iArr2[i8] = 2;
                i6++;
            } else if (Util.m73979L(format.f73594k, 1) != null) {
                iArr2[i8] = 1;
                i7++;
            } else {
                iArr2[i8] = -1;
            }
        }
        if (i6 <= 0) {
            if (i7 < size) {
                size -= i7;
                z2 = false;
                z3 = true;
            } else {
                z2 = false;
            }
            uriArr = new Uri[size];
            formatArr = new Format[size];
            iArr = new int[size];
            i4 = 0;
            for (i3 = 0; i3 < hlsMultivariantPlaylist.f78095e.size(); i3++) {
                if ((z2 || iArr2[i3] == 2) && (!z3 || iArr2[i3] != 1)) {
                    HlsMultivariantPlaylist.Variant variant = (HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylist.f78095e.get(i3);
                    uriArr[i4] = variant.f78108a;
                    formatArr[i4] = variant.f78109b;
                    iArr[i4] = i3;
                    i4++;
                }
            }
            String str = formatArr[0].f73594k;
            int iM73977K = Util.m73977K(str, 2);
            int iM73977K2 = Util.m73977K(str, 1);
            boolean z4 = (iM73977K2 != 1 || (iM73977K2 == 0 && hlsMultivariantPlaylist.f78097g.isEmpty())) && iM73977K <= 1 && iM73977K2 + iM73977K > 0;
            if (!z2 || iM73977K2 <= 0) {
                i5 = 0;
            } else {
                i5 = 1;
            }
            HlsSampleStreamWrapper hlsSampleStreamWrapperM71567n = m71567n(C14170v8.h.f104162Z, i5, uriArr, formatArr, hlsMultivariantPlaylist.f78100j, hlsMultivariantPlaylist.f78101k, map, j3);
            list.add(hlsSampleStreamWrapperM71567n);
            list2.add(iArr);
            if (this.f77878p || !z4) {
            }
            ArrayList arrayList = new ArrayList();
            if (iM73977K > 0) {
                Format[] formatArr2 = new Format[size];
                for (int i9 = 0; i9 < size; i9++) {
                    formatArr2[i9] = m71570q(formatArr[i9]);
                }
                arrayList.add(new TrackGroup(C14170v8.h.f104162Z, formatArr2));
                if (iM73977K2 > 0 && (hlsMultivariantPlaylist.f78100j != null || hlsMultivariantPlaylist.f78097g.isEmpty())) {
                    arrayList.add(new TrackGroup(C14170v8.h.f104162Z + ":audio", m71568o(formatArr[0], hlsMultivariantPlaylist.f78100j, false)));
                }
                List list3 = hlsMultivariantPlaylist.f78101k;
                if (list3 != null) {
                    for (int i10 = 0; i10 < list3.size(); i10++) {
                        arrayList.add(new TrackGroup(C14170v8.h.f104162Z + ":cc:" + i10, (Format) list3.get(i10)));
                    }
                }
            } else {
                Format[] formatArr3 = new Format[size];
                for (int i11 = 0; i11 < size; i11++) {
                    formatArr3[i11] = m71568o(formatArr[i11], hlsMultivariantPlaylist.f78100j, true);
                }
                arrayList.add(new TrackGroup(C14170v8.h.f104162Z, formatArr3));
            }
            TrackGroup trackGroup = new TrackGroup(C14170v8.h.f104162Z + ":id3", new Format.Builder().m67622U("ID3").m67634g0(MimeTypes.APPLICATION_ID3).m67608G());
            arrayList.add(trackGroup);
            hlsSampleStreamWrapperM71567n.m71628Q((TrackGroup[]) arrayList.toArray(new TrackGroup[0]), 0, arrayList.indexOf(trackGroup));
            return;
        }
        size = i6;
        z2 = true;
        z3 = false;
        uriArr = new Uri[size];
        formatArr = new Format[size];
        iArr = new int[size];
        i4 = 0;
        while (i3 < hlsMultivariantPlaylist.f78095e.size()) {
            if (z2) {
                HlsMultivariantPlaylist.Variant variant2 = (HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylist.f78095e.get(i3);
                uriArr[i4] = variant2.f78108a;
                formatArr[i4] = variant2.f78109b;
                iArr[i4] = i3;
                i4++;
            } else {
                HlsMultivariantPlaylist.Variant variant3 = (HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylist.f78095e.get(i3);
                uriArr[i4] = variant3.f78108a;
                formatArr[i4] = variant3.f78109b;
                iArr[i4] = i3;
                i4++;
            }
        }
        String str2 = formatArr[0].f73594k;
        int iM73977K3 = Util.m73977K(str2, 2);
        int iM73977K4 = Util.m73977K(str2, 1);
        if (iM73977K4 != 1) {
        }
        if (z2) {
            i5 = 0;
        } else {
            i5 = 0;
        }
        HlsSampleStreamWrapper hlsSampleStreamWrapperM71567n2 = m71567n(C14170v8.h.f104162Z, i5, uriArr, formatArr, hlsMultivariantPlaylist.f78100j, hlsMultivariantPlaylist.f78101k, map, j3);
        list.add(hlsSampleStreamWrapperM71567n2);
        list2.add(iArr);
        if (this.f77878p) {
        }
    }

    /* JADX INFO: renamed from: m */
    private void m71566m(long j3) {
        char c3 = 0;
        int i3 = 1;
        HlsMultivariantPlaylist hlsMultivariantPlaylist = (HlsMultivariantPlaylist) Assertions.m73586e(this.f77866c.mo71695c());
        Map mapM71569p = this.f77880r ? m71569p(hlsMultivariantPlaylist.f78103m) : Collections.emptyMap();
        boolean zIsEmpty = hlsMultivariantPlaylist.f78095e.isEmpty();
        List list = hlsMultivariantPlaylist.f78097g;
        List list2 = hlsMultivariantPlaylist.f78098h;
        this.f77885w = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!zIsEmpty) {
            m71565l(hlsMultivariantPlaylist, j3, arrayList, arrayList2, mapM71569p);
        }
        m71564k(j3, list, arrayList, arrayList2, mapM71569p);
        this.f77863B = arrayList.size();
        int i4 = 0;
        while (i4 < list2.size()) {
            HlsMultivariantPlaylist.Rendition rendition = (HlsMultivariantPlaylist.Rendition) list2.get(i4);
            String str = "subtitle:" + i4 + StringUtils.PROCESS_POSTFIX_DELIMITER + rendition.f78107d;
            Uri[] uriArr = new Uri[i3];
            uriArr[c3] = rendition.f78104a;
            Format[] formatArr = new Format[i3];
            formatArr[c3] = rendition.f78105b;
            ArrayList arrayList3 = arrayList2;
            int i5 = i4;
            HlsSampleStreamWrapper hlsSampleStreamWrapperM71567n = m71567n(str, 3, uriArr, formatArr, null, Collections.emptyList(), mapM71569p, j3);
            arrayList3.add(new int[]{i5});
            arrayList.add(hlsSampleStreamWrapperM71567n);
            hlsSampleStreamWrapperM71567n.m71628Q(new TrackGroup[]{new TrackGroup(str, rendition.f78105b)}, 0, new int[0]);
            i4 = i5 + 1;
            arrayList2 = arrayList3;
            c3 = 0;
            i3 = 1;
        }
        this.f77887y = (HlsSampleStreamWrapper[]) arrayList.toArray(new HlsSampleStreamWrapper[0]);
        this.f77862A = (int[][]) arrayList2.toArray(new int[0][]);
        this.f77885w = this.f77887y.length;
        for (int i6 = 0; i6 < this.f77863B; i6++) {
            this.f77887y[i6].m71634Z(true);
        }
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f77887y) {
            hlsSampleStreamWrapper.m71640l();
        }
        this.f77888z = this.f77887y;
    }

    /* JADX INFO: renamed from: n */
    private HlsSampleStreamWrapper m71567n(String str, int i3, Uri[] uriArr, Format[] formatArr, Format format, List list, Map map, long j3) {
        return new HlsSampleStreamWrapper(str, i3, this.f77882t, new HlsChunkSource(this.f77865b, this.f77866c, uriArr, formatArr, this.f77867d, this.f77868f, this.f77876n, this.f77883u, list, this.f77881s, this.f77869g), map, this.f77874l, j3, format, this.f77870h, this.f77871i, this.f77872j, this.f77873k, this.f77879q);
    }

    /* JADX INFO: renamed from: o */
    private static Format m71568o(Format format, Format format2, boolean z2) {
        String strM73979L;
        Metadata metadata;
        int i3;
        String str;
        String str2;
        int i4;
        int i5;
        if (format2 != null) {
            strM73979L = format2.f73594k;
            metadata = format2.f73595l;
            i4 = format2.f73576A;
            i3 = format2.f73589f;
            i5 = format2.f73590g;
            str = format2.f73588d;
            str2 = format2.f73587c;
        } else {
            strM73979L = Util.m73979L(format.f73594k, 1);
            metadata = format.f73595l;
            if (z2) {
                i4 = format.f73576A;
                i3 = format.f73589f;
                i5 = format.f73590g;
                str = format.f73588d;
                str2 = format.f73587c;
            } else {
                i3 = 0;
                str = null;
                str2 = null;
                i4 = -1;
                i5 = 0;
            }
        }
        return new Format.Builder().m67622U(format.f73586b).m67624W(str2).m67614M(format.f73596m).m67634g0(com.google.android.exoplayer2.util.MimeTypes.m73770g(strM73979L)).m67612K(strM73979L).m67627Z(metadata).m67610I(z2 ? format.f73591h : -1).m67629b0(z2 ? format.f73592i : -1).m67611J(i4).m67636i0(i3).m67632e0(i5).m67625X(str).m67608G();
    }

    /* JADX INFO: renamed from: p */
    private static Map m71569p(List list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i3 = 0;
        while (i3 < arrayList.size()) {
            DrmInitData drmInitDataM69180f = (DrmInitData) list.get(i3);
            String str = drmInitDataM69180f.f75152d;
            i3++;
            int i4 = i3;
            while (i4 < arrayList.size()) {
                DrmInitData drmInitData = (DrmInitData) arrayList.get(i4);
                if (TextUtils.equals(drmInitData.f75152d, str)) {
                    drmInitDataM69180f = drmInitDataM69180f.m69180f(drmInitData);
                    arrayList.remove(i4);
                } else {
                    i4++;
                }
            }
            map.put(str, drmInitDataM69180f);
        }
        return map;
    }

    /* JADX INFO: renamed from: q */
    private static Format m71570q(Format format) {
        String strM73979L = Util.m73979L(format.f73594k, 2);
        return new Format.Builder().m67622U(format.f73586b).m67624W(format.f73587c).m67614M(format.f73596m).m67634g0(com.google.android.exoplayer2.util.MimeTypes.m73770g(strM73979L)).m67612K(strM73979L).m67627Z(format.f73595l).m67610I(format.f73591h).m67629b0(format.f73592i).m67641n0(format.f73602s).m67620S(format.f73603t).m67619R(format.f73604u).m67636i0(format.f73589f).m67632e0(format.f73590g).m67608G();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
    /* JADX INFO: renamed from: a */
    public void mo71571a() {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f77887y) {
            hlsSampleStreamWrapper.m71627N();
        }
        this.f77884v.mo67543e(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: b */
    public long mo70674b(long j3, SeekParameters seekParameters) {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f77888z) {
            if (hlsSampleStreamWrapper.m71619B()) {
                return hlsSampleStreamWrapper.m71636b(j3, seekParameters);
            }
        }
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
    /* JADX INFO: renamed from: c */
    public boolean mo71572c(Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z2) {
        boolean zM71626M = true;
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f77887y) {
            zM71626M &= hlsSampleStreamWrapper.m71626M(uri, loadErrorInfo, z2);
        }
        this.f77884v.mo67543e(this);
        return zM71626M;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j3) {
        if (this.f77886x != null) {
            return this.f77864C.continueLoading(j3);
        }
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f77887y) {
            hlsSampleStreamWrapper.m71640l();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        SampleStream[] sampleStreamArr2 = sampleStreamArr;
        int[] iArr = new int[exoTrackSelectionArr.length];
        int[] iArr2 = new int[exoTrackSelectionArr.length];
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            SampleStream sampleStream = sampleStreamArr2[i3];
            iArr[i3] = sampleStream == null ? -1 : ((Integer) this.f77875m.get(sampleStream)).intValue();
            iArr2[i3] = -1;
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
            if (exoTrackSelection != null) {
                TrackGroup trackGroup = exoTrackSelection.getTrackGroup();
                int i4 = 0;
                while (true) {
                    HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr = this.f77887y;
                    if (i4 >= hlsSampleStreamWrapperArr.length) {
                        break;
                    }
                    if (hlsSampleStreamWrapperArr[i4].getTrackGroups().m71038c(trackGroup) != -1) {
                        iArr2[i3] = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        this.f77875m.clear();
        int length = exoTrackSelectionArr.length;
        SampleStream[] sampleStreamArr3 = new SampleStream[length];
        SampleStream[] sampleStreamArr4 = new SampleStream[exoTrackSelectionArr.length];
        ExoTrackSelection[] exoTrackSelectionArr2 = new ExoTrackSelection[exoTrackSelectionArr.length];
        HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr2 = new HlsSampleStreamWrapper[this.f77887y.length];
        int i5 = 0;
        int i6 = 0;
        boolean z2 = false;
        while (i6 < this.f77887y.length) {
            for (int i7 = 0; i7 < exoTrackSelectionArr.length; i7++) {
                ExoTrackSelection exoTrackSelection2 = null;
                sampleStreamArr4[i7] = iArr[i7] == i6 ? sampleStreamArr2[i7] : null;
                if (iArr2[i7] == i6) {
                    exoTrackSelection2 = exoTrackSelectionArr[i7];
                }
                exoTrackSelectionArr2[i7] = exoTrackSelection2;
            }
            HlsSampleStreamWrapper hlsSampleStreamWrapper = this.f77887y[i6];
            int i8 = i5;
            int i9 = length;
            int i10 = i6;
            ExoTrackSelection[] exoTrackSelectionArr3 = exoTrackSelectionArr2;
            HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr3 = hlsSampleStreamWrapperArr2;
            boolean zM71632W = hlsSampleStreamWrapper.m71632W(exoTrackSelectionArr2, zArr, sampleStreamArr4, zArr2, j3, z2);
            int i11 = 0;
            boolean z3 = false;
            while (true) {
                if (i11 >= exoTrackSelectionArr.length) {
                    break;
                }
                SampleStream sampleStream2 = sampleStreamArr4[i11];
                if (iArr2[i11] == i10) {
                    Assertions.m73586e(sampleStream2);
                    sampleStreamArr3[i11] = sampleStream2;
                    this.f77875m.put(sampleStream2, Integer.valueOf(i10));
                    z3 = true;
                } else if (iArr[i11] == i10) {
                    Assertions.m73588g(sampleStream2 == null);
                }
                i11++;
            }
            if (z3) {
                hlsSampleStreamWrapperArr3[i8] = hlsSampleStreamWrapper;
                i5 = i8 + 1;
                if (i8 == 0) {
                    hlsSampleStreamWrapper.m71634Z(true);
                    if (zM71632W) {
                        this.f77876n.m71656b();
                        z2 = true;
                    } else {
                        HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr4 = this.f77888z;
                        if (hlsSampleStreamWrapperArr4.length == 0 || hlsSampleStreamWrapper != hlsSampleStreamWrapperArr4[0]) {
                            this.f77876n.m71656b();
                            z2 = true;
                        }
                    }
                } else {
                    hlsSampleStreamWrapper.m71634Z(i10 < this.f77863B);
                }
            } else {
                i5 = i8;
            }
            i6 = i10 + 1;
            sampleStreamArr2 = sampleStreamArr;
            hlsSampleStreamWrapperArr2 = hlsSampleStreamWrapperArr3;
            length = i9;
            exoTrackSelectionArr2 = exoTrackSelectionArr3;
        }
        System.arraycopy(sampleStreamArr3, 0, sampleStreamArr2, 0, length);
        HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr5 = (HlsSampleStreamWrapper[]) Util.m73970G0(hlsSampleStreamWrapperArr2, i5);
        this.f77888z = hlsSampleStreamWrapperArr5;
        this.f77864C = this.f77877o.mo70700a(hlsSampleStreamWrapperArr5);
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f77888z) {
            hlsSampleStreamWrapper.discardBuffer(j3, z2);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo70676f(MediaPeriod.Callback callback, long j3) {
        this.f77884v = callback;
        this.f77866c.mo71704l(this);
        m71566m(j3);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.f77864C.getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return this.f77864C.getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return (TrackGroupArray) Assertions.m73586e(this.f77886x);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f77864C.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws ParserException {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f77887y) {
            hlsSampleStreamWrapper.maybeThrowPrepareError();
        }
    }

    /* JADX INFO: renamed from: r */
    public void m71573r() {
        this.f77866c.mo71702j(this);
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f77887y) {
            hlsSampleStreamWrapper.m71630S();
        }
        this.f77884v = null;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        return C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        this.f77864C.reevaluateBuffer(j3);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j3) {
        HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr = this.f77888z;
        if (hlsSampleStreamWrapperArr.length > 0) {
            boolean zM71631V = hlsSampleStreamWrapperArr[0].m71631V(j3, false);
            int i3 = 1;
            while (true) {
                HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr2 = this.f77888z;
                if (i3 >= hlsSampleStreamWrapperArr2.length) {
                    break;
                }
                hlsSampleStreamWrapperArr2[i3].m71631V(j3, zM71631V);
                i3++;
            }
            if (zM71631V) {
                this.f77876n.m71656b();
            }
        }
        return j3;
    }
}
