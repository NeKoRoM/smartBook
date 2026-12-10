package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.ChunkSampleStream;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.Descriptor;
import com.google.android.exoplayer2.source.dash.manifest.EventStream;
import com.google.android.exoplayer2.source.dash.manifest.Period;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.Maps;
import com.google.common.primitives.Ints;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
final class DashMediaPeriod implements MediaPeriod, SequenceableLoader.Callback<ChunkSampleStream<DashChunkSource>>, ChunkSampleStream.ReleaseCallback<DashChunkSource> {

    /* JADX INFO: renamed from: B */
    private static final Pattern f77511B = Pattern.compile("CC([1-4])=(.+)");

    /* JADX INFO: renamed from: C */
    private static final Pattern f77512C = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* JADX INFO: renamed from: A */
    private List f77513A;

    /* JADX INFO: renamed from: b */
    final int f77514b;

    /* JADX INFO: renamed from: c */
    private final DashChunkSource.Factory f77515c;

    /* JADX INFO: renamed from: d */
    private final TransferListener f77516d;

    /* JADX INFO: renamed from: f */
    private final CmcdConfiguration f77517f;

    /* JADX INFO: renamed from: g */
    private final DrmSessionManager f77518g;

    /* JADX INFO: renamed from: h */
    private final LoadErrorHandlingPolicy f77519h;

    /* JADX INFO: renamed from: i */
    private final BaseUrlExclusionList f77520i;

    /* JADX INFO: renamed from: j */
    private final long f77521j;

    /* JADX INFO: renamed from: k */
    private final LoaderErrorThrower f77522k;

    /* JADX INFO: renamed from: l */
    private final Allocator f77523l;

    /* JADX INFO: renamed from: m */
    private final TrackGroupArray f77524m;

    /* JADX INFO: renamed from: n */
    private final TrackGroupInfo[] f77525n;

    /* JADX INFO: renamed from: o */
    private final CompositeSequenceableLoaderFactory f77526o;

    /* JADX INFO: renamed from: p */
    private final PlayerEmsgHandler f77527p;

    /* JADX INFO: renamed from: r */
    private final MediaSourceEventListener.EventDispatcher f77529r;

    /* JADX INFO: renamed from: s */
    private final DrmSessionEventListener.EventDispatcher f77530s;

    /* JADX INFO: renamed from: t */
    private final PlayerId f77531t;

    /* JADX INFO: renamed from: u */
    private MediaPeriod.Callback f77532u;

    /* JADX INFO: renamed from: x */
    private SequenceableLoader f77535x;

    /* JADX INFO: renamed from: y */
    private DashManifest f77536y;

    /* JADX INFO: renamed from: z */
    private int f77537z;

    /* JADX INFO: renamed from: v */
    private ChunkSampleStream[] f77533v = m71262u(0);

    /* JADX INFO: renamed from: w */
    private EventSampleStream[] f77534w = new EventSampleStream[0];

    /* JADX INFO: renamed from: q */
    private final IdentityHashMap f77528q = new IdentityHashMap();

    private static final class TrackGroupInfo {

        /* JADX INFO: renamed from: a */
        public final int[] f77538a;

        /* JADX INFO: renamed from: b */
        public final int f77539b;

        /* JADX INFO: renamed from: c */
        public final int f77540c;

        /* JADX INFO: renamed from: d */
        public final int f77541d;

        /* JADX INFO: renamed from: e */
        public final int f77542e;

        /* JADX INFO: renamed from: f */
        public final int f77543f;

        /* JADX INFO: renamed from: g */
        public final int f77544g;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface TrackGroupCategory {
        }

        private TrackGroupInfo(int i3, int i4, int[] iArr, int i5, int i6, int i7, int i8) {
            this.f77539b = i3;
            this.f77538a = iArr;
            this.f77540c = i4;
            this.f77542e = i5;
            this.f77543f = i6;
            this.f77544g = i7;
            this.f77541d = i8;
        }

        /* JADX INFO: renamed from: a */
        public static TrackGroupInfo m71269a(int[] iArr, int i3) {
            return new TrackGroupInfo(3, 1, iArr, i3, -1, -1, -1);
        }

        /* JADX INFO: renamed from: b */
        public static TrackGroupInfo m71270b(int[] iArr, int i3) {
            return new TrackGroupInfo(5, 1, iArr, i3, -1, -1, -1);
        }

        /* JADX INFO: renamed from: c */
        public static TrackGroupInfo m71271c(int i3) {
            return new TrackGroupInfo(5, 2, new int[0], -1, -1, -1, i3);
        }

        /* JADX INFO: renamed from: d */
        public static TrackGroupInfo m71272d(int i3, int[] iArr, int i4, int i5, int i6) {
            return new TrackGroupInfo(i3, 0, iArr, i4, i5, i6, -1);
        }
    }

    public DashMediaPeriod(int i3, DashManifest dashManifest, BaseUrlExclusionList baseUrlExclusionList, int i4, DashChunkSource.Factory factory, TransferListener transferListener, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, long j3, LoaderErrorThrower loaderErrorThrower, Allocator allocator, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, PlayerEmsgHandler.PlayerEmsgCallback playerEmsgCallback, PlayerId playerId) {
        this.f77514b = i3;
        this.f77536y = dashManifest;
        this.f77520i = baseUrlExclusionList;
        this.f77537z = i4;
        this.f77515c = factory;
        this.f77516d = transferListener;
        this.f77517f = cmcdConfiguration;
        this.f77518g = drmSessionManager;
        this.f77530s = eventDispatcher;
        this.f77519h = loadErrorHandlingPolicy;
        this.f77529r = eventDispatcher2;
        this.f77521j = j3;
        this.f77522k = loaderErrorThrower;
        this.f77523l = allocator;
        this.f77526o = compositeSequenceableLoaderFactory;
        this.f77531t = playerId;
        this.f77527p = new PlayerEmsgHandler(dashManifest, playerEmsgCallback, allocator);
        this.f77535x = compositeSequenceableLoaderFactory.mo70700a(this.f77533v);
        Period periodM71390c = dashManifest.m71390c(i4);
        List list = periodM71390c.f77715d;
        this.f77513A = list;
        Pair pairM71252k = m71252k(drmSessionManager, periodM71390c.f77714c, list);
        this.f77524m = (TrackGroupArray) pairM71252k.first;
        this.f77525n = (TrackGroupInfo[]) pairM71252k.second;
    }

    /* JADX INFO: renamed from: A */
    private void m71248A(ExoTrackSelection[] exoTrackSelectionArr, SampleStream[] sampleStreamArr, boolean[] zArr, long j3, int[] iArr) {
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
            if (exoTrackSelection != null) {
                SampleStream sampleStream = sampleStreamArr[i3];
                if (sampleStream == null) {
                    zArr[i3] = true;
                    TrackGroupInfo trackGroupInfo = this.f77525n[iArr[i3]];
                    int i4 = trackGroupInfo.f77540c;
                    if (i4 == 0) {
                        sampleStreamArr[i3] = m71251j(trackGroupInfo, exoTrackSelection, j3);
                    } else if (i4 == 2) {
                        sampleStreamArr[i3] = new EventSampleStream((EventStream) this.f77513A.get(trackGroupInfo.f77541d), exoTrackSelection.getTrackGroup().m71032c(0), this.f77536y.f77680d);
                    }
                } else if (sampleStream instanceof ChunkSampleStream) {
                    ((DashChunkSource) ((ChunkSampleStream) sampleStream).m71203n()).mo71245a(exoTrackSelection);
                }
            }
        }
        for (int i5 = 0; i5 < exoTrackSelectionArr.length; i5++) {
            if (sampleStreamArr[i5] == null && exoTrackSelectionArr[i5] != null) {
                TrackGroupInfo trackGroupInfo2 = this.f77525n[iArr[i5]];
                if (trackGroupInfo2.f77540c == 1) {
                    int iM71258q = m71258q(i5, iArr);
                    if (iM71258q == -1) {
                        sampleStreamArr[i5] = new EmptySampleStream();
                    } else {
                        sampleStreamArr[i5] = ((ChunkSampleStream) sampleStreamArr[iM71258q]).m71201C(j3, trackGroupInfo2.f77539b);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m71249h(List list, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr, int i3) {
        int i4 = 0;
        while (i4 < list.size()) {
            EventStream eventStream = (EventStream) list.get(i4);
            trackGroupArr[i3] = new TrackGroup(eventStream.m71468a() + StringUtils.PROCESS_POSTFIX_DELIMITER + i4, new Format.Builder().m67622U(eventStream.m71468a()).m67634g0(MimeTypes.APPLICATION_EMSG).m67608G());
            trackGroupInfoArr[i3] = TrackGroupInfo.m71271c(i4);
            i4++;
            i3++;
        }
    }

    /* JADX INFO: renamed from: i */
    private static int m71250i(DrmSessionManager drmSessionManager, List list, int[][] iArr, int i3, boolean[] zArr, Format[][] formatArr, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr) {
        int i4;
        int i5;
        int i6 = 0;
        int i7 = 0;
        while (i6 < i3) {
            int[] iArr2 = iArr[i6];
            ArrayList arrayList = new ArrayList();
            for (int i8 : iArr2) {
                arrayList.addAll(((AdaptationSet) list.get(i8)).f77669c);
            }
            int size = arrayList.size();
            Format[] formatArr2 = new Format[size];
            for (int i9 = 0; i9 < size; i9++) {
                Format format = ((Representation) arrayList.get(i9)).f77727b;
                formatArr2[i9] = format.m67571c(drmSessionManager.mo69157c(format));
            }
            AdaptationSet adaptationSet = (AdaptationSet) list.get(iArr2[0]);
            long j3 = adaptationSet.f77667a;
            String string = j3 != -1 ? Long.toString(j3) : "unset:" + i6;
            int i10 = i7 + 1;
            if (zArr[i6]) {
                i4 = i7 + 2;
            } else {
                i4 = i10;
                i10 = -1;
            }
            if (formatArr[i6].length != 0) {
                i5 = i4 + 1;
            } else {
                i5 = i4;
                i4 = -1;
            }
            trackGroupArr[i7] = new TrackGroup(string, formatArr2);
            trackGroupInfoArr[i7] = TrackGroupInfo.m71272d(adaptationSet.f77668b, iArr2, i7, i10, i4);
            if (i10 != -1) {
                String str = string + ":emsg";
                trackGroupArr[i10] = new TrackGroup(str, new Format.Builder().m67622U(str).m67634g0(MimeTypes.APPLICATION_EMSG).m67608G());
                trackGroupInfoArr[i10] = TrackGroupInfo.m71270b(iArr2, i7);
            }
            if (i4 != -1) {
                trackGroupArr[i4] = new TrackGroup(string + ":cc", formatArr[i6]);
                trackGroupInfoArr[i4] = TrackGroupInfo.m71269a(iArr2, i7);
            }
            i6++;
            i7 = i5;
        }
        return i7;
    }

    /* JADX INFO: renamed from: j */
    private ChunkSampleStream m71251j(TrackGroupInfo trackGroupInfo, ExoTrackSelection exoTrackSelection, long j3) {
        TrackGroup trackGroupM71037b;
        int i3;
        TrackGroup trackGroupM71037b2;
        int i4;
        int i5 = trackGroupInfo.f77543f;
        boolean z2 = i5 != -1;
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandlerM71375k = null;
        if (z2) {
            trackGroupM71037b = this.f77524m.m71037b(i5);
            i3 = 1;
        } else {
            trackGroupM71037b = null;
            i3 = 0;
        }
        int i6 = trackGroupInfo.f77544g;
        boolean z3 = i6 != -1;
        if (z3) {
            trackGroupM71037b2 = this.f77524m.m71037b(i6);
            i3 += trackGroupM71037b2.f77296b;
        } else {
            trackGroupM71037b2 = null;
        }
        Format[] formatArr = new Format[i3];
        int[] iArr = new int[i3];
        if (z2) {
            formatArr[0] = trackGroupM71037b.m71032c(0);
            iArr[0] = 5;
            i4 = 1;
        } else {
            i4 = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (z3) {
            for (int i7 = 0; i7 < trackGroupM71037b2.f77296b; i7++) {
                Format formatM71032c = trackGroupM71037b2.m71032c(i7);
                formatArr[i4] = formatM71032c;
                iArr[i4] = 3;
                arrayList.add(formatM71032c);
                i4++;
            }
        }
        if (this.f77536y.f77680d && z2) {
            playerTrackEmsgHandlerM71375k = this.f77527p.m71375k();
        }
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler = playerTrackEmsgHandlerM71375k;
        ChunkSampleStream chunkSampleStream = new ChunkSampleStream(trackGroupInfo.f77539b, iArr, formatArr, this.f77515c.mo71247a(this.f77522k, this.f77536y, this.f77520i, this.f77537z, trackGroupInfo.f77538a, exoTrackSelection, trackGroupInfo.f77539b, this.f77521j, z2, arrayList, playerTrackEmsgHandler, this.f77516d, this.f77531t, this.f77517f), this, this.f77523l, j3, this.f77518g, this.f77530s, this.f77519h, this.f77529r);
        synchronized (this) {
            this.f77528q.put(chunkSampleStream, playerTrackEmsgHandler);
        }
        return chunkSampleStream;
    }

    /* JADX INFO: renamed from: k */
    private static Pair m71252k(DrmSessionManager drmSessionManager, List list, List list2) {
        int[][] iArrM71257p = m71257p(list);
        int length = iArrM71257p.length;
        boolean[] zArr = new boolean[length];
        Format[][] formatArr = new Format[length][];
        int iM71261t = m71261t(length, list, iArrM71257p, zArr, formatArr) + length + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[iM71261t];
        TrackGroupInfo[] trackGroupInfoArr = new TrackGroupInfo[iM71261t];
        m71249h(list2, trackGroupArr, trackGroupInfoArr, m71250i(drmSessionManager, list, iArrM71257p, length, zArr, formatArr, trackGroupArr, trackGroupInfoArr));
        return Pair.create(new TrackGroupArray(trackGroupArr), trackGroupInfoArr);
    }

    /* JADX INFO: renamed from: l */
    private static Descriptor m71253l(List list) {
        return m71254m(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    /* JADX INFO: renamed from: m */
    private static Descriptor m71254m(List list, String str) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            Descriptor descriptor = (Descriptor) list.get(i3);
            if (str.equals(descriptor.f77704a)) {
                return descriptor;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private static Descriptor m71255n(List list) {
        return m71254m(list, "http://dashif.org/guidelines/trickmode");
    }

    /* JADX INFO: renamed from: o */
    private static Format[] m71256o(List list, int[] iArr) {
        for (int i3 : iArr) {
            AdaptationSet adaptationSet = (AdaptationSet) list.get(i3);
            List list2 = ((AdaptationSet) list.get(i3)).f77670d;
            for (int i4 = 0; i4 < list2.size(); i4++) {
                Descriptor descriptor = (Descriptor) list2.get(i4);
                if ("urn:scte:dash:cc:cea-608:2015".equals(descriptor.f77704a)) {
                    return m71263w(descriptor, f77511B, new Format.Builder().m67634g0(MimeTypes.APPLICATION_CEA608).m67622U(adaptationSet.f77667a + ":cea608").m67608G());
                }
                if ("urn:scte:dash:cc:cea-708:2015".equals(descriptor.f77704a)) {
                    return m71263w(descriptor, f77512C, new Format.Builder().m67634g0(MimeTypes.APPLICATION_CEA708).m67622U(adaptationSet.f77667a + ":cea708").m67608G());
                }
            }
        }
        return new Format[0];
    }

    /* JADX INFO: renamed from: p */
    private static int[][] m71257p(List list) {
        Descriptor descriptorM71253l;
        Integer num;
        int size = list.size();
        HashMap mapM80660B = Maps.m80660B(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i3 = 0; i3 < size; i3++) {
            mapM80660B.put(Long.valueOf(((AdaptationSet) list.get(i3)).f77667a), Integer.valueOf(i3));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i3));
            arrayList.add(arrayList2);
            sparseArray.put(i3, arrayList2);
        }
        for (int i4 = 0; i4 < size; i4++) {
            AdaptationSet adaptationSet = (AdaptationSet) list.get(i4);
            Descriptor descriptorM71255n = m71255n(adaptationSet.f77671e);
            if (descriptorM71255n == null) {
                descriptorM71255n = m71255n(adaptationSet.f77672f);
            }
            int iIntValue = (descriptorM71255n == null || (num = (Integer) mapM80660B.get(Long.valueOf(Long.parseLong(descriptorM71255n.f77705b)))) == null) ? i4 : num.intValue();
            if (iIntValue == i4 && (descriptorM71253l = m71253l(adaptationSet.f77672f)) != null) {
                for (String str : Util.m73998U0(descriptorM71253l.f77705b, StringUtils.COMMA)) {
                    Integer num2 = (Integer) mapM80660B.get(Long.valueOf(Long.parseLong(str)));
                    if (num2 != null) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                }
            }
            if (iIntValue != i4) {
                List list2 = (List) sparseArray.get(i4);
                List list3 = (List) sparseArray.get(iIntValue);
                list3.addAll(list2);
                sparseArray.put(i4, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i5 = 0; i5 < size2; i5++) {
            int[] iArrM81720n = Ints.m81720n((Collection) arrayList.get(i5));
            iArr[i5] = iArrM81720n;
            Arrays.sort(iArrM81720n);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: q */
    private int m71258q(int i3, int[] iArr) {
        int i4 = iArr[i3];
        if (i4 == -1) {
            return -1;
        }
        int i5 = this.f77525n[i4].f77542e;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            if (i7 == i5 && this.f77525n[i7].f77540c == 0) {
                return i6;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    private int[] m71259r(ExoTrackSelection[] exoTrackSelectionArr) {
        int[] iArr = new int[exoTrackSelectionArr.length];
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
            if (exoTrackSelection != null) {
                iArr[i3] = this.f77524m.m71038c(exoTrackSelection.getTrackGroup());
            } else {
                iArr[i3] = -1;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: s */
    private static boolean m71260s(List list, int[] iArr) {
        for (int i3 : iArr) {
            List list2 = ((AdaptationSet) list.get(i3)).f77669c;
            for (int i4 = 0; i4 < list2.size(); i4++) {
                if (!((Representation) list2.get(i4)).f77730e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    private static int m71261t(int i3, List list, int[][] iArr, boolean[] zArr, Format[][] formatArr) {
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            if (m71260s(list, iArr[i5])) {
                zArr[i5] = true;
                i4++;
            }
            Format[] formatArrM71256o = m71256o(list, iArr[i5]);
            formatArr[i5] = formatArrM71256o;
            if (formatArrM71256o.length != 0) {
                i4++;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: u */
    private static ChunkSampleStream[] m71262u(int i3) {
        return new ChunkSampleStream[i3];
    }

    /* JADX INFO: renamed from: w */
    private static Format[] m71263w(Descriptor descriptor, Pattern pattern, Format format) {
        String str = descriptor.f77705b;
        if (str == null) {
            return new Format[]{format};
        }
        String[] strArrM73998U0 = Util.m73998U0(str, Word.TAGS_SPLITTER);
        Format[] formatArr = new Format[strArrM73998U0.length];
        for (int i3 = 0; i3 < strArrM73998U0.length; i3++) {
            Matcher matcher = pattern.matcher(strArrM73998U0[i3]);
            if (!matcher.matches()) {
                return new Format[]{format};
            }
            int i4 = Integer.parseInt(matcher.group(1));
            formatArr[i3] = format.m67570b().m67622U(format.f73586b + StringUtils.PROCESS_POSTFIX_DELIMITER + i4).m67609H(i4).m67625X(matcher.group(2)).m67608G();
        }
        return formatArr;
    }

    /* JADX INFO: renamed from: y */
    private void m71264y(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr) {
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            if (exoTrackSelectionArr[i3] == null || !zArr[i3]) {
                SampleStream sampleStream = sampleStreamArr[i3];
                if (sampleStream instanceof ChunkSampleStream) {
                    ((ChunkSampleStream) sampleStream).m71209z(this);
                } else if (sampleStream instanceof ChunkSampleStream.EmbeddedSampleStream) {
                    ((ChunkSampleStream.EmbeddedSampleStream) sampleStream).m71211c();
                }
                sampleStreamArr[i3] = null;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private void m71265z(ExoTrackSelection[] exoTrackSelectionArr, SampleStream[] sampleStreamArr, int[] iArr) {
        boolean z2;
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            SampleStream sampleStream = sampleStreamArr[i3];
            if ((sampleStream instanceof EmptySampleStream) || (sampleStream instanceof ChunkSampleStream.EmbeddedSampleStream)) {
                int iM71258q = m71258q(i3, iArr);
                if (iM71258q == -1) {
                    z2 = sampleStreamArr[i3] instanceof EmptySampleStream;
                } else {
                    SampleStream sampleStream2 = sampleStreamArr[i3];
                    z2 = (sampleStream2 instanceof ChunkSampleStream.EmbeddedSampleStream) && ((ChunkSampleStream.EmbeddedSampleStream) sampleStream2).f77473b == sampleStreamArr[iM71258q];
                }
                if (!z2) {
                    SampleStream sampleStream3 = sampleStreamArr[i3];
                    if (sampleStream3 instanceof ChunkSampleStream.EmbeddedSampleStream) {
                        ((ChunkSampleStream.EmbeddedSampleStream) sampleStream3).m71211c();
                    }
                    sampleStreamArr[i3] = null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public void m71266B(DashManifest dashManifest, int i3) {
        this.f77536y = dashManifest;
        this.f77537z = i3;
        this.f77527p.m71379q(dashManifest);
        ChunkSampleStream[] chunkSampleStreamArr = this.f77533v;
        if (chunkSampleStreamArr != null) {
            for (ChunkSampleStream chunkSampleStream : chunkSampleStreamArr) {
                ((DashChunkSource) chunkSampleStream.m71203n()).mo71246g(dashManifest, i3);
            }
            this.f77532u.mo67543e(this);
        }
        this.f77513A = dashManifest.m71390c(i3).f77715d;
        for (EventSampleStream eventSampleStream : this.f77534w) {
            for (EventStream eventStream : this.f77513A) {
                if (eventStream.m71468a().equals(eventSampleStream.m71360b())) {
                    eventSampleStream.m71362d(eventStream, dashManifest.f77680d && i3 == dashManifest.m71391d() - 1);
                    break;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSampleStream.ReleaseCallback
    /* JADX INFO: renamed from: a */
    public synchronized void mo71212a(ChunkSampleStream chunkSampleStream) {
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler = (PlayerEmsgHandler.PlayerTrackEmsgHandler) this.f77528q.remove(chunkSampleStream);
        if (playerTrackEmsgHandler != null) {
            playerTrackEmsgHandler.m71387n();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: b */
    public long mo70674b(long j3, SeekParameters seekParameters) {
        for (ChunkSampleStream chunkSampleStream : this.f77533v) {
            if (chunkSampleStream.f77450b == 2) {
                return chunkSampleStream.m71202b(j3, seekParameters);
            }
        }
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j3) {
        return this.f77535x.continueLoading(j3);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        int[] iArrM71259r = m71259r(exoTrackSelectionArr);
        m71264y(exoTrackSelectionArr, zArr, sampleStreamArr);
        m71265z(exoTrackSelectionArr, sampleStreamArr, iArrM71259r);
        m71248A(exoTrackSelectionArr, sampleStreamArr, zArr2, j3, iArrM71259r);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SampleStream sampleStream : sampleStreamArr) {
            if (sampleStream instanceof ChunkSampleStream) {
                arrayList.add((ChunkSampleStream) sampleStream);
            } else if (sampleStream instanceof EventSampleStream) {
                arrayList2.add((EventSampleStream) sampleStream);
            }
        }
        ChunkSampleStream[] chunkSampleStreamArrM71262u = m71262u(arrayList.size());
        this.f77533v = chunkSampleStreamArrM71262u;
        arrayList.toArray(chunkSampleStreamArrM71262u);
        EventSampleStream[] eventSampleStreamArr = new EventSampleStream[arrayList2.size()];
        this.f77534w = eventSampleStreamArr;
        arrayList2.toArray(eventSampleStreamArr);
        this.f77535x = this.f77526o.mo70700a(this.f77533v);
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        for (ChunkSampleStream chunkSampleStream : this.f77533v) {
            chunkSampleStream.discardBuffer(j3, z2);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo70676f(MediaPeriod.Callback callback, long j3) {
        this.f77532u = callback;
        callback.mo67545g(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.f77535x.getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return this.f77535x.getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return this.f77524m;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f77535x.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() {
        this.f77522k.maybeThrowError();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        return C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        this.f77535x.reevaluateBuffer(j3);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j3) {
        for (ChunkSampleStream chunkSampleStream : this.f77533v) {
            chunkSampleStream.m71200B(j3);
        }
        for (EventSampleStream eventSampleStream : this.f77534w) {
            eventSampleStream.m71361c(j3);
        }
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo67543e(ChunkSampleStream chunkSampleStream) {
        this.f77532u.mo67543e(this);
    }

    /* JADX INFO: renamed from: x */
    public void m71268x() {
        this.f77527p.m71378o();
        for (ChunkSampleStream chunkSampleStream : this.f77533v) {
            chunkSampleStream.m71209z(this);
        }
        this.f77532u = null;
    }
}
