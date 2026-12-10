package androidx.media3.exoplayer.hls;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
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

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class HlsMediaPeriod implements MediaPeriod, HlsPlaylistTracker.PlaylistEventListener {

    /* JADX INFO: renamed from: B */
    private int f41766B;

    /* JADX INFO: renamed from: C */
    private SequenceableLoader f41767C;

    /* JADX INFO: renamed from: b */
    private final HlsExtractorFactory f41768b;

    /* JADX INFO: renamed from: c */
    private final HlsPlaylistTracker f41769c;

    /* JADX INFO: renamed from: d */
    private final HlsDataSourceFactory f41770d;

    /* JADX INFO: renamed from: f */
    private final TransferListener f41771f;

    /* JADX INFO: renamed from: g */
    private final CmcdConfiguration f41772g;

    /* JADX INFO: renamed from: h */
    private final DrmSessionManager f41773h;

    /* JADX INFO: renamed from: i */
    private final DrmSessionEventListener.EventDispatcher f41774i;

    /* JADX INFO: renamed from: j */
    private final LoadErrorHandlingPolicy f41775j;

    /* JADX INFO: renamed from: k */
    private final MediaSourceEventListener.EventDispatcher f41776k;

    /* JADX INFO: renamed from: l */
    private final Allocator f41777l;

    /* JADX INFO: renamed from: o */
    private final CompositeSequenceableLoaderFactory f41780o;

    /* JADX INFO: renamed from: p */
    private final boolean f41781p;

    /* JADX INFO: renamed from: q */
    private final int f41782q;

    /* JADX INFO: renamed from: r */
    private final boolean f41783r;

    /* JADX INFO: renamed from: s */
    private final PlayerId f41784s;

    /* JADX INFO: renamed from: u */
    private final long f41786u;

    /* JADX INFO: renamed from: v */
    private MediaPeriod.Callback f41787v;

    /* JADX INFO: renamed from: w */
    private int f41788w;

    /* JADX INFO: renamed from: x */
    private TrackGroupArray f41789x;

    /* JADX INFO: renamed from: t */
    private final HlsSampleStreamWrapper.Callback f41785t = new SampleStreamWrapperCallback();

    /* JADX INFO: renamed from: m */
    private final IdentityHashMap f41778m = new IdentityHashMap();

    /* JADX INFO: renamed from: n */
    private final TimestampAdjusterProvider f41779n = new TimestampAdjusterProvider();

    /* JADX INFO: renamed from: y */
    private HlsSampleStreamWrapper[] f41790y = new HlsSampleStreamWrapper[0];

    /* JADX INFO: renamed from: z */
    private HlsSampleStreamWrapper[] f41791z = new HlsSampleStreamWrapper[0];

    /* JADX INFO: renamed from: A */
    private int[][] f41765A = new int[0][];

    /* JADX INFO: loaded from: classes.dex */
    private class SampleStreamWrapperCallback implements HlsSampleStreamWrapper.Callback {
        private SampleStreamWrapperCallback() {
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo33809h(HlsSampleStreamWrapper hlsSampleStreamWrapper) {
            HlsMediaPeriod.this.f41787v.mo33809h(HlsMediaPeriod.this);
        }

        @Override // androidx.media3.exoplayer.hls.HlsSampleStreamWrapper.Callback
        /* JADX INFO: renamed from: c */
        public void mo35136c(Uri uri) {
            HlsMediaPeriod.this.f41769c.mo35291d(uri);
        }

        @Override // androidx.media3.exoplayer.hls.HlsSampleStreamWrapper.Callback
        public void onPrepared() {
            if (HlsMediaPeriod.m35116g(HlsMediaPeriod.this) > 0) {
                return;
            }
            int i3 = 0;
            for (HlsSampleStreamWrapper hlsSampleStreamWrapper : HlsMediaPeriod.this.f41790y) {
                i3 += hlsSampleStreamWrapper.getTrackGroups().f42897b;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i3];
            int i4 = 0;
            for (HlsSampleStreamWrapper hlsSampleStreamWrapper2 : HlsMediaPeriod.this.f41790y) {
                int i5 = hlsSampleStreamWrapper2.getTrackGroups().f42897b;
                int i6 = 0;
                while (i6 < i5) {
                    trackGroupArr[i4] = hlsSampleStreamWrapper2.getTrackGroups().m36219b(i6);
                    i6++;
                    i4++;
                }
            }
            HlsMediaPeriod.this.f41789x = new TrackGroupArray(trackGroupArr);
            HlsMediaPeriod.this.f41787v.mo33808g(HlsMediaPeriod.this);
        }
    }

    public HlsMediaPeriod(HlsExtractorFactory hlsExtractorFactory, HlsPlaylistTracker hlsPlaylistTracker, HlsDataSourceFactory hlsDataSourceFactory, TransferListener transferListener, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, Allocator allocator, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, boolean z2, int i3, boolean z3, PlayerId playerId, long j3) {
        this.f41768b = hlsExtractorFactory;
        this.f41769c = hlsPlaylistTracker;
        this.f41770d = hlsDataSourceFactory;
        this.f41771f = transferListener;
        this.f41772g = cmcdConfiguration;
        this.f41773h = drmSessionManager;
        this.f41774i = eventDispatcher;
        this.f41775j = loadErrorHandlingPolicy;
        this.f41776k = eventDispatcher2;
        this.f41777l = allocator;
        this.f41780o = compositeSequenceableLoaderFactory;
        this.f41781p = z2;
        this.f41782q = i3;
        this.f41783r = z3;
        this.f41784s = playerId;
        this.f41786u = j3;
        this.f41767C = compositeSequenceableLoaderFactory.mo35899a(new SequenceableLoader[0]);
    }

    /* JADX INFO: renamed from: g */
    static /* synthetic */ int m35116g(HlsMediaPeriod hlsMediaPeriod) {
        int i3 = hlsMediaPeriod.f41788w - 1;
        hlsMediaPeriod.f41788w = i3;
        return i3;
    }

    /* JADX INFO: renamed from: l */
    private void m35121l(long j3, List list, List list2, List list3, Map map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < list.size(); i3++) {
            String str = ((HlsMultivariantPlaylist.Rendition) list.get(i3)).f42009d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z2 = true;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    if (Util.m32981c(str, ((HlsMultivariantPlaylist.Rendition) list.get(i4)).f42009d)) {
                        HlsMultivariantPlaylist.Rendition rendition = (HlsMultivariantPlaylist.Rendition) list.get(i4);
                        arrayList3.add(Integer.valueOf(i4));
                        arrayList.add(rendition.f42006a);
                        arrayList2.add(rendition.f42007b);
                        z2 &= Util.m32945L(rendition.f42007b.f38944k, 1) == 1;
                    }
                }
                String str2 = "audio:" + str;
                HlsSampleStreamWrapper hlsSampleStreamWrapperM35124o = m35124o(str2, 1, (Uri[]) arrayList.toArray((Uri[]) Util.m33002j(new Uri[0])), (Format[]) arrayList2.toArray(new Format[0]), null, Collections.emptyList(), map, j3);
                list3.add(Ints.m81720n(arrayList3));
                list2.add(hlsSampleStreamWrapperM35124o);
                if (this.f41781p && z2) {
                    hlsSampleStreamWrapperM35124o.m35199R(new TrackGroup[]{new TrackGroup(str2, (Format[]) arrayList2.toArray(new Format[0]))}, 0, new int[0]);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
    /* JADX INFO: renamed from: m */
    private void m35122m(HlsMultivariantPlaylist hlsMultivariantPlaylist, long j3, List list, List list2, Map map) {
        boolean z2;
        boolean z3;
        Uri[] uriArr;
        Format[] formatArr;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int size = hlsMultivariantPlaylist.f41997e.size();
        int[] iArr2 = new int[size];
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < hlsMultivariantPlaylist.f41997e.size(); i8++) {
            Format format = ((HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylist.f41997e.get(i8)).f42011b;
            if (format.f38953t > 0 || Util.m32947M(format.f38944k, 2) != null) {
                iArr2[i8] = 2;
                i6++;
            } else if (Util.m32947M(format.f38944k, 1) != null) {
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
            for (i3 = 0; i3 < hlsMultivariantPlaylist.f41997e.size(); i3++) {
                if ((z2 || iArr2[i3] == 2) && (!z3 || iArr2[i3] != 1)) {
                    HlsMultivariantPlaylist.Variant variant = (HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylist.f41997e.get(i3);
                    uriArr[i4] = variant.f42010a;
                    formatArr[i4] = variant.f42011b;
                    iArr[i4] = i3;
                    i4++;
                }
            }
            String str = formatArr[0].f38944k;
            int iM32945L = Util.m32945L(str, 2);
            int iM32945L2 = Util.m32945L(str, 1);
            boolean z4 = (iM32945L2 != 1 || (iM32945L2 == 0 && hlsMultivariantPlaylist.f41999g.isEmpty())) && iM32945L <= 1 && iM32945L2 + iM32945L > 0;
            if (!z2 || iM32945L2 <= 0) {
                i5 = 0;
            } else {
                i5 = 1;
            }
            HlsSampleStreamWrapper hlsSampleStreamWrapperM35124o = m35124o(C14170v8.h.f104162Z, i5, uriArr, formatArr, hlsMultivariantPlaylist.f42002j, hlsMultivariantPlaylist.f42003k, map, j3);
            list.add(hlsSampleStreamWrapperM35124o);
            list2.add(iArr);
            if (this.f41781p || !z4) {
            }
            ArrayList arrayList = new ArrayList();
            if (iM32945L > 0) {
                Format[] formatArr2 = new Format[size];
                for (int i9 = 0; i9 < size; i9++) {
                    formatArr2[i9] = m35127r(formatArr[i9]);
                }
                arrayList.add(new TrackGroup(C14170v8.h.f104162Z, formatArr2));
                if (iM32945L2 > 0 && (hlsMultivariantPlaylist.f42002j != null || hlsMultivariantPlaylist.f41999g.isEmpty())) {
                    arrayList.add(new TrackGroup(C14170v8.h.f104162Z + ":audio", m35125p(formatArr[0], hlsMultivariantPlaylist.f42002j, false)));
                }
                List list3 = hlsMultivariantPlaylist.f42003k;
                if (list3 != null) {
                    for (int i10 = 0; i10 < list3.size(); i10++) {
                        arrayList.add(new TrackGroup(C14170v8.h.f104162Z + ":cc:" + i10, (Format) list3.get(i10)));
                    }
                }
            } else {
                Format[] formatArr3 = new Format[size];
                for (int i11 = 0; i11 < size; i11++) {
                    formatArr3[i11] = m35125p(formatArr[i11], hlsMultivariantPlaylist.f42002j, true);
                }
                arrayList.add(new TrackGroup(C14170v8.h.f104162Z, formatArr3));
            }
            TrackGroup trackGroup = new TrackGroup(C14170v8.h.f104162Z + ":id3", new Format.Builder().m31897W("ID3").m31909i0(MimeTypes.APPLICATION_ID3).m31882H());
            arrayList.add(trackGroup);
            hlsSampleStreamWrapperM35124o.m35199R((TrackGroup[]) arrayList.toArray(new TrackGroup[0]), 0, arrayList.indexOf(trackGroup));
            return;
        }
        size = i6;
        z2 = true;
        z3 = false;
        uriArr = new Uri[size];
        formatArr = new Format[size];
        iArr = new int[size];
        i4 = 0;
        while (i3 < hlsMultivariantPlaylist.f41997e.size()) {
            if (z2) {
                HlsMultivariantPlaylist.Variant variant2 = (HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylist.f41997e.get(i3);
                uriArr[i4] = variant2.f42010a;
                formatArr[i4] = variant2.f42011b;
                iArr[i4] = i3;
                i4++;
            } else {
                HlsMultivariantPlaylist.Variant variant3 = (HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylist.f41997e.get(i3);
                uriArr[i4] = variant3.f42010a;
                formatArr[i4] = variant3.f42011b;
                iArr[i4] = i3;
                i4++;
            }
        }
        String str2 = formatArr[0].f38944k;
        int iM32945L3 = Util.m32945L(str2, 2);
        int iM32945L4 = Util.m32945L(str2, 1);
        if (iM32945L4 != 1) {
        }
        if (z2) {
            i5 = 0;
        } else {
            i5 = 0;
        }
        HlsSampleStreamWrapper hlsSampleStreamWrapperM35124o2 = m35124o(C14170v8.h.f104162Z, i5, uriArr, formatArr, hlsMultivariantPlaylist.f42002j, hlsMultivariantPlaylist.f42003k, map, j3);
        list.add(hlsSampleStreamWrapperM35124o2);
        list2.add(iArr);
        if (this.f41781p) {
        }
    }

    /* JADX INFO: renamed from: n */
    private void m35123n(long j3) {
        char c3 = 0;
        int i3 = 1;
        HlsMultivariantPlaylist hlsMultivariantPlaylist = (HlsMultivariantPlaylist) Assertions.m32644e(this.f41769c.mo35290c());
        Map mapM35126q = this.f41783r ? m35126q(hlsMultivariantPlaylist.f42005m) : Collections.emptyMap();
        boolean zIsEmpty = hlsMultivariantPlaylist.f41997e.isEmpty();
        List list = hlsMultivariantPlaylist.f41999g;
        List list2 = hlsMultivariantPlaylist.f42000h;
        this.f41788w = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!zIsEmpty) {
            m35122m(hlsMultivariantPlaylist, j3, arrayList, arrayList2, mapM35126q);
        }
        m35121l(j3, list, arrayList, arrayList2, mapM35126q);
        this.f41766B = arrayList.size();
        int i4 = 0;
        while (i4 < list2.size()) {
            HlsMultivariantPlaylist.Rendition rendition = (HlsMultivariantPlaylist.Rendition) list2.get(i4);
            String str = "subtitle:" + i4 + StringUtils.PROCESS_POSTFIX_DELIMITER + rendition.f42009d;
            Uri[] uriArr = new Uri[i3];
            uriArr[c3] = rendition.f42006a;
            Format[] formatArr = new Format[i3];
            formatArr[c3] = rendition.f42007b;
            ArrayList arrayList3 = arrayList2;
            int i5 = i4;
            HlsSampleStreamWrapper hlsSampleStreamWrapperM35124o = m35124o(str, 3, uriArr, formatArr, null, Collections.emptyList(), mapM35126q, j3);
            arrayList3.add(new int[]{i5});
            arrayList.add(hlsSampleStreamWrapperM35124o);
            hlsSampleStreamWrapperM35124o.m35199R(new TrackGroup[]{new TrackGroup(str, rendition.f42007b)}, 0, new int[0]);
            i4 = i5 + 1;
            arrayList2 = arrayList3;
            c3 = 0;
            i3 = 1;
        }
        this.f41790y = (HlsSampleStreamWrapper[]) arrayList.toArray(new HlsSampleStreamWrapper[0]);
        this.f41765A = (int[][]) arrayList2.toArray(new int[0][]);
        this.f41788w = this.f41790y.length;
        for (int i6 = 0; i6 < this.f41766B; i6++) {
            this.f41790y[i6].m35206a0(true);
        }
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f41790y) {
            hlsSampleStreamWrapper.m35216p();
        }
        this.f41791z = this.f41790y;
    }

    /* JADX INFO: renamed from: o */
    private HlsSampleStreamWrapper m35124o(String str, int i3, Uri[] uriArr, Format[] formatArr, Format format, List list, Map map, long j3) {
        return new HlsSampleStreamWrapper(str, i3, this.f41785t, new HlsChunkSource(this.f41768b, this.f41769c, uriArr, formatArr, this.f41770d, this.f41771f, this.f41779n, this.f41786u, list, this.f41784s, this.f41772g), map, this.f41777l, j3, format, this.f41773h, this.f41774i, this.f41775j, this.f41776k, this.f41782q);
    }

    /* JADX INFO: renamed from: p */
    private static Format m35125p(Format format, Format format2, boolean z2) {
        String strM32947M;
        Metadata metadata;
        int i3;
        String str;
        String str2;
        int i4;
        int i5;
        if (format2 != null) {
            strM32947M = format2.f38944k;
            metadata = format2.f38945l;
            i4 = format2.f38925A;
            i3 = format2.f38939f;
            i5 = format2.f38940g;
            str = format2.f38938d;
            str2 = format2.f38937c;
        } else {
            strM32947M = Util.m32947M(format.f38944k, 1);
            metadata = format.f38945l;
            if (z2) {
                i4 = format.f38925A;
                i3 = format.f38939f;
                i5 = format.f38940g;
                str = format.f38938d;
                str2 = format.f38937c;
            } else {
                i3 = 0;
                str = null;
                str2 = null;
                i4 = -1;
                i5 = 0;
            }
        }
        return new Format.Builder().m31897W(format.f38936b).m31899Y(str2).m31888N(format.f38946m).m31909i0(androidx.media3.common.MimeTypes.m32119g(strM32947M)).m31886L(strM32947M).m31902b0(metadata).m31884J(z2 ? format.f38941h : -1).m31904d0(z2 ? format.f38942i : -1).m31885K(i4).m31911k0(i3).m31907g0(i5).m31900Z(str).m31882H();
    }

    /* JADX INFO: renamed from: q */
    private static Map m35126q(List list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i3 = 0;
        while (i3 < arrayList.size()) {
            DrmInitData drmInitDataM31819f = (DrmInitData) list.get(i3);
            String str = drmInitDataM31819f.f38881d;
            i3++;
            int i4 = i3;
            while (i4 < arrayList.size()) {
                DrmInitData drmInitData = (DrmInitData) arrayList.get(i4);
                if (TextUtils.equals(drmInitData.f38881d, str)) {
                    drmInitDataM31819f = drmInitDataM31819f.m31819f(drmInitData);
                    arrayList.remove(i4);
                } else {
                    i4++;
                }
            }
            map.put(str, drmInitDataM31819f);
        }
        return map;
    }

    /* JADX INFO: renamed from: r */
    private static Format m35127r(Format format) {
        String strM32947M = Util.m32947M(format.f38944k, 2);
        return new Format.Builder().m31897W(format.f38936b).m31899Y(format.f38937c).m31888N(format.f38946m).m31909i0(androidx.media3.common.MimeTypes.m32119g(strM32947M)).m31886L(strM32947M).m31902b0(format.f38945l).m31884J(format.f38941h).m31904d0(format.f38942i).m31916p0(format.f38952s).m31895U(format.f38953t).m31894T(format.f38954u).m31911k0(format.f38939f).m31907g0(format.f38940g).m31882H();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
    /* JADX INFO: renamed from: a */
    public void mo35128a() {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f41790y) {
            hlsSampleStreamWrapper.m35198P();
        }
        this.f41787v.mo33809h(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: b */
    public boolean mo35129b(LoadingInfo loadingInfo) {
        if (this.f41789x != null) {
            return this.f41767C.mo35129b(loadingInfo);
        }
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f41790y) {
            hlsSampleStreamWrapper.m35216p();
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
    /* JADX INFO: renamed from: c */
    public boolean mo35130c(Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z2) {
        boolean zM35197O = true;
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f41790y) {
            zM35197O &= hlsSampleStreamWrapper.m35197O(uri, loadErrorInfo, z2);
        }
        this.f41787v.mo33809h(this);
        return zM35197O;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo35131d(long j3, SeekParameters seekParameters) {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f41791z) {
            if (hlsSampleStreamWrapper.m35190F()) {
                return hlsSampleStreamWrapper.m35210d(j3, seekParameters);
            }
        }
        return j3;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f41791z) {
            hlsSampleStreamWrapper.discardBuffer(j3, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: e */
    public long mo35132e(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        SampleStream[] sampleStreamArr2 = sampleStreamArr;
        int[] iArr = new int[exoTrackSelectionArr.length];
        int[] iArr2 = new int[exoTrackSelectionArr.length];
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            SampleStream sampleStream = sampleStreamArr2[i3];
            iArr[i3] = sampleStream == null ? -1 : ((Integer) this.f41778m.get(sampleStream)).intValue();
            iArr2[i3] = -1;
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
            if (exoTrackSelection != null) {
                TrackGroup trackGroup = exoTrackSelection.getTrackGroup();
                int i4 = 0;
                while (true) {
                    HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr = this.f41790y;
                    if (i4 >= hlsSampleStreamWrapperArr.length) {
                        break;
                    }
                    if (hlsSampleStreamWrapperArr[i4].getTrackGroups().m36220c(trackGroup) != -1) {
                        iArr2[i3] = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        this.f41778m.clear();
        int length = exoTrackSelectionArr.length;
        SampleStream[] sampleStreamArr3 = new SampleStream[length];
        SampleStream[] sampleStreamArr4 = new SampleStream[exoTrackSelectionArr.length];
        ExoTrackSelection[] exoTrackSelectionArr2 = new ExoTrackSelection[exoTrackSelectionArr.length];
        HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr2 = new HlsSampleStreamWrapper[this.f41790y.length];
        int i5 = 0;
        int i6 = 0;
        boolean z2 = false;
        while (i6 < this.f41790y.length) {
            for (int i7 = 0; i7 < exoTrackSelectionArr.length; i7++) {
                ExoTrackSelection exoTrackSelection2 = null;
                sampleStreamArr4[i7] = iArr[i7] == i6 ? sampleStreamArr2[i7] : null;
                if (iArr2[i7] == i6) {
                    exoTrackSelection2 = exoTrackSelectionArr[i7];
                }
                exoTrackSelectionArr2[i7] = exoTrackSelection2;
            }
            HlsSampleStreamWrapper hlsSampleStreamWrapper = this.f41790y[i6];
            int i8 = i5;
            int i9 = length;
            int i10 = i6;
            ExoTrackSelection[] exoTrackSelectionArr3 = exoTrackSelectionArr2;
            HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr3 = hlsSampleStreamWrapperArr2;
            boolean zM35203X = hlsSampleStreamWrapper.m35203X(exoTrackSelectionArr2, zArr, sampleStreamArr4, zArr2, j3, z2);
            int i11 = 0;
            boolean z3 = false;
            while (true) {
                if (i11 >= exoTrackSelectionArr.length) {
                    break;
                }
                SampleStream sampleStream2 = sampleStreamArr4[i11];
                if (iArr2[i11] == i10) {
                    Assertions.m32644e(sampleStream2);
                    sampleStreamArr3[i11] = sampleStream2;
                    this.f41778m.put(sampleStream2, Integer.valueOf(i10));
                    z3 = true;
                } else if (iArr[i11] == i10) {
                    Assertions.m32646g(sampleStream2 == null);
                }
                i11++;
            }
            if (z3) {
                hlsSampleStreamWrapperArr3[i8] = hlsSampleStreamWrapper;
                i5 = i8 + 1;
                if (i8 == 0) {
                    hlsSampleStreamWrapper.m35206a0(true);
                    if (zM35203X) {
                        this.f41779n.m35239b();
                        z2 = true;
                    } else {
                        HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr4 = this.f41791z;
                        if (hlsSampleStreamWrapperArr4.length == 0 || hlsSampleStreamWrapper != hlsSampleStreamWrapperArr4[0]) {
                            this.f41779n.m35239b();
                            z2 = true;
                        }
                    }
                } else {
                    hlsSampleStreamWrapper.m35206a0(i10 < this.f41766B);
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
        HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr5 = (HlsSampleStreamWrapper[]) Util.m32946L0(hlsSampleStreamWrapperArr2, i5);
        this.f41791z = hlsSampleStreamWrapperArr5;
        this.f41767C = this.f41780o.mo35899a(hlsSampleStreamWrapperArr5);
        return j3;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo35133f(MediaPeriod.Callback callback, long j3) {
        this.f41787v = callback;
        this.f41769c.mo35298l(this);
        m35123n(j3);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.f41767C.getBufferedPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return this.f41767C.getNextLoadPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return (TrackGroupArray) Assertions.m32644e(this.f41789x);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public boolean isLoading() {
        return this.f41767C.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void maybeThrowPrepareError() throws ParserException {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f41790y) {
            hlsSampleStreamWrapper.maybeThrowPrepareError();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long readDiscontinuity() {
        return C16907C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        this.f41767C.reevaluateBuffer(j3);
    }

    /* JADX INFO: renamed from: s */
    public void m35134s() {
        this.f41769c.mo35297k(this);
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.f41790y) {
            hlsSampleStreamWrapper.m35201T();
        }
        this.f41787v = null;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long seekToUs(long j3) {
        HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr = this.f41791z;
        if (hlsSampleStreamWrapperArr.length > 0) {
            boolean zM35202W = hlsSampleStreamWrapperArr[0].m35202W(j3, false);
            int i3 = 1;
            while (true) {
                HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr2 = this.f41791z;
                if (i3 >= hlsSampleStreamWrapperArr2.length) {
                    break;
                }
                hlsSampleStreamWrapperArr2[i3].m35202W(j3, zM35202W);
                i3++;
            }
            if (zM35202W) {
                this.f41779n.m35239b();
            }
        }
        return j3;
    }
}
