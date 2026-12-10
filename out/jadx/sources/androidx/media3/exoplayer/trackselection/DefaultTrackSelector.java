package androidx.media3.exoplayer.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.RequiresApi;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Bundleable;
import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.AbstractC2909r1;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.RendererConfiguration;
import androidx.media3.exoplayer.audio.ExecutorC2760x0;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import com.google.common.base.Predicate;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.google.common.primitives.Ints;
import com.json.C14244x8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public class DefaultTrackSelector extends MappingTrackSelector implements RendererCapabilities.Listener {

    /* JADX INFO: renamed from: k */
    private static final Ordering f43196k = Ordering.m80902b(new Comparator() { // from class: androidx.media3.exoplayer.trackselection.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return DefaultTrackSelector.m36482Q((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: l */
    private static final Ordering f43197l = Ordering.m80902b(new Comparator() { // from class: androidx.media3.exoplayer.trackselection.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return DefaultTrackSelector.m36483R((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d */
    private final Object f43198d;

    /* JADX INFO: renamed from: e */
    public final Context f43199e;

    /* JADX INFO: renamed from: f */
    private final ExoTrackSelection.Factory f43200f;

    /* JADX INFO: renamed from: g */
    private final boolean f43201g;

    /* JADX INFO: renamed from: h */
    private Parameters f43202h;

    /* JADX INFO: renamed from: i */
    private SpatializerWrapperV32 f43203i;

    /* JADX INFO: renamed from: j */
    private AudioAttributes f43204j;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    static final class AudioTrackInfo extends TrackInfo<AudioTrackInfo> implements Comparable<AudioTrackInfo> {

        /* JADX INFO: renamed from: g */
        private final int f43205g;

        /* JADX INFO: renamed from: h */
        private final boolean f43206h;

        /* JADX INFO: renamed from: i */
        private final String f43207i;

        /* JADX INFO: renamed from: j */
        private final Parameters f43208j;

        /* JADX INFO: renamed from: k */
        private final boolean f43209k;

        /* JADX INFO: renamed from: l */
        private final int f43210l;

        /* JADX INFO: renamed from: m */
        private final int f43211m;

        /* JADX INFO: renamed from: n */
        private final int f43212n;

        /* JADX INFO: renamed from: o */
        private final boolean f43213o;

        /* JADX INFO: renamed from: p */
        private final boolean f43214p;

        /* JADX INFO: renamed from: q */
        private final int f43215q;

        /* JADX INFO: renamed from: r */
        private final int f43216r;

        /* JADX INFO: renamed from: s */
        private final boolean f43217s;

        /* JADX INFO: renamed from: t */
        private final int f43218t;

        /* JADX INFO: renamed from: u */
        private final int f43219u;

        /* JADX INFO: renamed from: v */
        private final int f43220v;

        /* JADX INFO: renamed from: w */
        private final int f43221w;

        /* JADX INFO: renamed from: x */
        private final boolean f43222x;

        /* JADX INFO: renamed from: y */
        private final boolean f43223y;

        /* JADX WARN: Multi-variable type inference failed */
        public AudioTrackInfo(int i3, TrackGroup trackGroup, int i4, Parameters parameters, int i5, boolean z2, Predicate predicate, int i6) {
            int i7;
            int iM36471F;
            int iM36471F2;
            super(i3, trackGroup, i4);
            this.f43208j = parameters;
            int i8 = parameters.f43258t0 ? 24 : 16;
            this.f43213o = parameters.f43254p0 && (i6 & i8) != 0;
            this.f43207i = DefaultTrackSelector.m36488W(this.f43309f.f38938d);
            this.f43209k = DefaultTrackSelector.m36478M(i5, false);
            int i9 = 0;
            while (true) {
                i7 = Integer.MAX_VALUE;
                if (i9 >= parameters.f39582p.size()) {
                    i9 = Integer.MAX_VALUE;
                    iM36471F = 0;
                    break;
                } else {
                    iM36471F = DefaultTrackSelector.m36471F(this.f43309f, (String) parameters.f39582p.get(i9), false);
                    if (iM36471F > 0) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            this.f43211m = i9;
            this.f43210l = iM36471F;
            this.f43212n = DefaultTrackSelector.m36474I(this.f43309f.f38940g, parameters.f39583q);
            Format format = this.f43309f;
            int i10 = format.f38940g;
            this.f43214p = i10 == 0 || (i10 & 1) != 0;
            this.f43217s = (format.f38939f & 1) != 0;
            int i11 = format.f38925A;
            this.f43218t = i11;
            this.f43219u = format.f38926B;
            int i12 = format.f38943j;
            this.f43220v = i12;
            this.f43206h = (i12 == -1 || i12 <= parameters.f39585s) && (i11 == -1 || i11 <= parameters.f39584r) && predicate.apply(format);
            String[] strArrM33000i0 = Util.m33000i0();
            int i13 = 0;
            while (true) {
                if (i13 >= strArrM33000i0.length) {
                    i13 = Integer.MAX_VALUE;
                    iM36471F2 = 0;
                    break;
                } else {
                    iM36471F2 = DefaultTrackSelector.m36471F(this.f43309f, strArrM33000i0[i13], false);
                    if (iM36471F2 > 0) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            this.f43215q = i13;
            this.f43216r = iM36471F2;
            for (int i14 = 0; i14 < parameters.f39586t.size(); i14++) {
                String str = this.f43309f.f38947n;
                if (str != null && str.equals(parameters.f39586t.get(i14))) {
                    i7 = i14;
                    break;
                }
            }
            this.f43221w = i7;
            this.f43222x = AbstractC2909r1.m35809j(i5) == 128;
            this.f43223y = AbstractC2909r1.m35811l(i5) == 64;
            this.f43205g = m36515g(i5, z2, i8);
        }

        /* JADX INFO: renamed from: c */
        public static int m36513c(List list, List list2) {
            return ((AudioTrackInfo) Collections.max(list)).compareTo((AudioTrackInfo) Collections.max(list2));
        }

        /* JADX INFO: renamed from: e */
        public static ImmutableList m36514e(int i3, TrackGroup trackGroup, Parameters parameters, int[] iArr, boolean z2, Predicate predicate, int i4) {
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            for (int i5 = 0; i5 < trackGroup.f39523b; i5++) {
                builderM80202o.mo80186a(new AudioTrackInfo(i3, trackGroup, i5, parameters, iArr[i5], z2, predicate, i4));
            }
            return builderM80202o.m80218m();
        }

        /* JADX INFO: renamed from: g */
        private int m36515g(int i3, boolean z2, int i4) {
            if (!DefaultTrackSelector.m36478M(i3, this.f43208j.f43260v0)) {
                return 0;
            }
            if (!this.f43206h && !this.f43208j.f43253o0) {
                return 0;
            }
            Parameters parameters = this.f43208j;
            if (parameters.f39587u.f39597b == 2 && !DefaultTrackSelector.m36489X(parameters, i3, this.f43309f)) {
                return 0;
            }
            if (DefaultTrackSelector.m36478M(i3, false) && this.f43206h && this.f43309f.f38943j != -1) {
                Parameters parameters2 = this.f43208j;
                if (!parameters2.f39566A && !parameters2.f39592z && ((parameters2.f43262x0 || !z2) && parameters2.f39587u.f39597b != 2 && (i3 & i4) != 0)) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: a */
        public int mo36516a() {
            return this.f43205g;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(AudioTrackInfo audioTrackInfo) {
            Ordering orderingMo79730m = (this.f43206h && this.f43209k) ? DefaultTrackSelector.f43196k : DefaultTrackSelector.f43196k.mo79730m();
            ComparisonChain comparisonChainMo79908g = ComparisonChain.m79904k().mo79909h(this.f43209k, audioTrackInfo.f43209k).mo79908g(Integer.valueOf(this.f43211m), Integer.valueOf(audioTrackInfo.f43211m), Ordering.m80903f().mo79730m()).mo79905d(this.f43210l, audioTrackInfo.f43210l).mo79905d(this.f43212n, audioTrackInfo.f43212n).mo79909h(this.f43217s, audioTrackInfo.f43217s).mo79909h(this.f43214p, audioTrackInfo.f43214p).mo79908g(Integer.valueOf(this.f43215q), Integer.valueOf(audioTrackInfo.f43215q), Ordering.m80903f().mo79730m()).mo79905d(this.f43216r, audioTrackInfo.f43216r).mo79909h(this.f43206h, audioTrackInfo.f43206h).mo79908g(Integer.valueOf(this.f43221w), Integer.valueOf(audioTrackInfo.f43221w), Ordering.m80903f().mo79730m()).mo79908g(Integer.valueOf(this.f43220v), Integer.valueOf(audioTrackInfo.f43220v), this.f43208j.f39592z ? DefaultTrackSelector.f43196k.mo79730m() : DefaultTrackSelector.f43197l).mo79909h(this.f43222x, audioTrackInfo.f43222x).mo79909h(this.f43223y, audioTrackInfo.f43223y).mo79908g(Integer.valueOf(this.f43218t), Integer.valueOf(audioTrackInfo.f43218t), orderingMo79730m).mo79908g(Integer.valueOf(this.f43219u), Integer.valueOf(audioTrackInfo.f43219u), orderingMo79730m);
            Integer numValueOf = Integer.valueOf(this.f43220v);
            Integer numValueOf2 = Integer.valueOf(audioTrackInfo.f43220v);
            if (!Util.m32981c(this.f43207i, audioTrackInfo.f43207i)) {
                orderingMo79730m = DefaultTrackSelector.f43197l;
            }
            return comparisonChainMo79908g.mo79908g(numValueOf, numValueOf2, orderingMo79730m).mo79911j();
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public boolean mo36517b(AudioTrackInfo audioTrackInfo) {
            int i3;
            String str;
            int i4;
            if ((this.f43208j.f43256r0 || ((i4 = this.f43309f.f38925A) != -1 && i4 == audioTrackInfo.f43309f.f38925A)) && (this.f43213o || ((str = this.f43309f.f38947n) != null && TextUtils.equals(str, audioTrackInfo.f43309f.f38947n)))) {
                Parameters parameters = this.f43208j;
                if ((parameters.f43255q0 || ((i3 = this.f43309f.f38926B) != -1 && i3 == audioTrackInfo.f43309f.f38926B)) && (parameters.f43257s0 || (this.f43222x == audioTrackInfo.f43222x && this.f43223y == audioTrackInfo.f43223y))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class OtherTrackScore implements Comparable<OtherTrackScore> {

        /* JADX INFO: renamed from: b */
        private final boolean f43224b;

        /* JADX INFO: renamed from: c */
        private final boolean f43225c;

        public OtherTrackScore(Format format, int i3) {
            this.f43224b = (format.f38939f & 1) != 0;
            this.f43225c = DefaultTrackSelector.m36478M(i3, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(OtherTrackScore otherTrackScore) {
            return ComparisonChain.m79904k().mo79909h(this.f43225c, otherTrackScore.f43225c).mo79909h(this.f43224b, otherTrackScore.f43224b).mo79911j();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Parameters extends TrackSelectionParameters implements Bundleable {

        /* JADX INFO: renamed from: B0 */
        public static final Parameters f43226B0;

        /* JADX INFO: renamed from: C0 */
        public static final Parameters f43227C0;

        /* JADX INFO: renamed from: D0 */
        private static final String f43228D0;

        /* JADX INFO: renamed from: E0 */
        private static final String f43229E0;

        /* JADX INFO: renamed from: F0 */
        private static final String f43230F0;

        /* JADX INFO: renamed from: G0 */
        private static final String f43231G0;

        /* JADX INFO: renamed from: H0 */
        private static final String f43232H0;

        /* JADX INFO: renamed from: I0 */
        private static final String f43233I0;

        /* JADX INFO: renamed from: J0 */
        private static final String f43234J0;

        /* JADX INFO: renamed from: K0 */
        private static final String f43235K0;

        /* JADX INFO: renamed from: L0 */
        private static final String f43236L0;

        /* JADX INFO: renamed from: M0 */
        private static final String f43237M0;

        /* JADX INFO: renamed from: N0 */
        private static final String f43238N0;

        /* JADX INFO: renamed from: O0 */
        private static final String f43239O0;

        /* JADX INFO: renamed from: P0 */
        private static final String f43240P0;

        /* JADX INFO: renamed from: Q0 */
        private static final String f43241Q0;

        /* JADX INFO: renamed from: R0 */
        private static final String f43242R0;

        /* JADX INFO: renamed from: S0 */
        private static final String f43243S0;

        /* JADX INFO: renamed from: T0 */
        private static final String f43244T0;

        /* JADX INFO: renamed from: U0 */
        private static final String f43245U0;

        /* JADX INFO: renamed from: V0 */
        private static final String f43246V0;

        /* JADX INFO: renamed from: W0 */
        public static final Bundleable.Creator f43247W0;

        /* JADX INFO: renamed from: A0 */
        private final SparseBooleanArray f43248A0;

        /* JADX INFO: renamed from: k0 */
        public final boolean f43249k0;

        /* JADX INFO: renamed from: l0 */
        public final boolean f43250l0;

        /* JADX INFO: renamed from: m0 */
        public final boolean f43251m0;

        /* JADX INFO: renamed from: n0 */
        public final boolean f43252n0;

        /* JADX INFO: renamed from: o0 */
        public final boolean f43253o0;

        /* JADX INFO: renamed from: p0 */
        public final boolean f43254p0;

        /* JADX INFO: renamed from: q0 */
        public final boolean f43255q0;

        /* JADX INFO: renamed from: r0 */
        public final boolean f43256r0;

        /* JADX INFO: renamed from: s0 */
        public final boolean f43257s0;

        /* JADX INFO: renamed from: t0 */
        public final boolean f43258t0;

        /* JADX INFO: renamed from: u0 */
        public final boolean f43259u0;

        /* JADX INFO: renamed from: v0 */
        public final boolean f43260v0;

        /* JADX INFO: renamed from: w0 */
        public final boolean f43261w0;

        /* JADX INFO: renamed from: x0 */
        public final boolean f43262x0;

        /* JADX INFO: renamed from: y0 */
        public final boolean f43263y0;

        /* JADX INFO: renamed from: z0 */
        private final SparseArray f43264z0;

        /* JADX INFO: loaded from: classes3.dex */
        public static final class Builder extends TrackSelectionParameters.Builder {

            /* JADX INFO: renamed from: B */
            private boolean f43265B;

            /* JADX INFO: renamed from: C */
            private boolean f43266C;

            /* JADX INFO: renamed from: D */
            private boolean f43267D;

            /* JADX INFO: renamed from: E */
            private boolean f43268E;

            /* JADX INFO: renamed from: F */
            private boolean f43269F;

            /* JADX INFO: renamed from: G */
            private boolean f43270G;

            /* JADX INFO: renamed from: H */
            private boolean f43271H;

            /* JADX INFO: renamed from: I */
            private boolean f43272I;

            /* JADX INFO: renamed from: J */
            private boolean f43273J;

            /* JADX INFO: renamed from: K */
            private boolean f43274K;

            /* JADX INFO: renamed from: L */
            private boolean f43275L;

            /* JADX INFO: renamed from: M */
            private boolean f43276M;

            /* JADX INFO: renamed from: N */
            private boolean f43277N;

            /* JADX INFO: renamed from: O */
            private boolean f43278O;

            /* JADX INFO: renamed from: P */
            private boolean f43279P;

            /* JADX INFO: renamed from: Q */
            private final SparseArray f43280Q;

            /* JADX INFO: renamed from: R */
            private final SparseBooleanArray f43281R;

            public Builder() {
                this.f43280Q = new SparseArray();
                this.f43281R = new SparseBooleanArray();
                m36572e0();
            }

            public Builder(Context context) {
                super(context);
                this.f43280Q = new SparseArray();
                this.f43281R = new SparseBooleanArray();
                m36572e0();
            }

            private Builder(Bundle bundle) {
                super(bundle);
                m36572e0();
                Parameters parameters = Parameters.f43226B0;
                m36592u0(bundle.getBoolean(Parameters.f43228D0, parameters.f43249k0));
                m36587p0(bundle.getBoolean(Parameters.f43229E0, parameters.f43250l0));
                m36588q0(bundle.getBoolean(Parameters.f43230F0, parameters.f43251m0));
                m36586o0(bundle.getBoolean(Parameters.f43242R0, parameters.f43252n0));
                m36590s0(bundle.getBoolean(Parameters.f43231G0, parameters.f43253o0));
                m36581j0(bundle.getBoolean(Parameters.f43232H0, parameters.f43254p0));
                m36582k0(bundle.getBoolean(Parameters.f43233I0, parameters.f43255q0));
                m36579h0(bundle.getBoolean(Parameters.f43234J0, parameters.f43256r0));
                m36580i0(bundle.getBoolean(Parameters.f43243S0, parameters.f43257s0));
                m36583l0(bundle.getBoolean(Parameters.f43246V0, parameters.f43258t0));
                m36589r0(bundle.getBoolean(Parameters.f43244T0, parameters.f43259u0));
                m36591t0(bundle.getBoolean(Parameters.f43235K0, parameters.f43260v0));
                m36596z0(bundle.getBoolean(Parameters.f43236L0, parameters.f43261w0));
                m36585n0(bundle.getBoolean(Parameters.f43237M0, parameters.f43262x0));
                m36584m0(bundle.getBoolean(Parameters.f43245U0, parameters.f43263y0));
                this.f43280Q = new SparseArray();
                m36574y0(bundle);
                this.f43281R = m36573f0(bundle.getIntArray(Parameters.f43241Q0));
            }

            private Builder(Parameters parameters) {
                super(parameters);
                this.f43265B = parameters.f43249k0;
                this.f43266C = parameters.f43250l0;
                this.f43267D = parameters.f43251m0;
                this.f43268E = parameters.f43252n0;
                this.f43269F = parameters.f43253o0;
                this.f43270G = parameters.f43254p0;
                this.f43271H = parameters.f43255q0;
                this.f43272I = parameters.f43256r0;
                this.f43273J = parameters.f43257s0;
                this.f43274K = parameters.f43258t0;
                this.f43275L = parameters.f43259u0;
                this.f43276M = parameters.f43260v0;
                this.f43277N = parameters.f43261w0;
                this.f43278O = parameters.f43262x0;
                this.f43279P = parameters.f43263y0;
                this.f43280Q = m36571d0(parameters.f43264z0);
                this.f43281R = parameters.f43248A0.clone();
            }

            /* JADX INFO: renamed from: d0 */
            private static SparseArray m36571d0(SparseArray sparseArray) {
                SparseArray sparseArray2 = new SparseArray();
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    sparseArray2.put(sparseArray.keyAt(i3), new HashMap((Map) sparseArray.valueAt(i3)));
                }
                return sparseArray2;
            }

            /* JADX INFO: renamed from: e0 */
            private void m36572e0() {
                this.f43265B = true;
                this.f43266C = false;
                this.f43267D = true;
                this.f43268E = false;
                this.f43269F = true;
                this.f43270G = false;
                this.f43271H = false;
                this.f43272I = false;
                this.f43273J = false;
                this.f43274K = true;
                this.f43275L = true;
                this.f43276M = true;
                this.f43277N = false;
                this.f43278O = true;
                this.f43279P = false;
            }

            /* JADX INFO: renamed from: f0 */
            private SparseBooleanArray m36573f0(int[] iArr) {
                if (iArr == null) {
                    return new SparseBooleanArray();
                }
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(iArr.length);
                for (int i3 : iArr) {
                    sparseBooleanArray.append(i3, true);
                }
                return sparseBooleanArray;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: y0 */
            private void m36574y0(Bundle bundle) {
                int[] intArray = bundle.getIntArray(Parameters.f43238N0);
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(Parameters.f43239O0);
                ImmutableList immutableListM80208z = parcelableArrayList == null ? ImmutableList.m80208z() : BundleableUtil.m32663d(TrackGroupArray.f42896h, parcelableArrayList);
                SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(Parameters.f43240P0);
                SparseArray sparseArray = sparseParcelableArray == null ? new SparseArray() : BundleableUtil.m32664e(SelectionOverride.f43286j, sparseParcelableArray);
                if (intArray == null || intArray.length != immutableListM80208z.size()) {
                    return;
                }
                for (int i3 = 0; i3 < intArray.length; i3++) {
                    m36595x0(intArray[i3], (TrackGroupArray) immutableListM80208z.get(i3), (SelectionOverride) sparseArray.get(i3));
                }
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
            public Builder mo32483J(int i3, int i4, boolean z2) {
                super.mo32483J(i3, i4, z2);
                return this;
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
            public Builder mo32484K(Context context, boolean z2) {
                super.mo32484K(context, z2);
                return this;
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public Parameters mo32479B() {
                return new Parameters(this);
            }

            /* JADX INFO: renamed from: g0 */
            protected Builder m36578g0(TrackSelectionParameters trackSelectionParameters) {
                super.m32480F(trackSelectionParameters);
                return this;
            }

            /* JADX INFO: renamed from: h0 */
            public Builder m36579h0(boolean z2) {
                this.f43272I = z2;
                return this;
            }

            /* JADX INFO: renamed from: i0 */
            public Builder m36580i0(boolean z2) {
                this.f43273J = z2;
                return this;
            }

            /* JADX INFO: renamed from: j0 */
            public Builder m36581j0(boolean z2) {
                this.f43270G = z2;
                return this;
            }

            /* JADX INFO: renamed from: k0 */
            public Builder m36582k0(boolean z2) {
                this.f43271H = z2;
                return this;
            }

            /* JADX INFO: renamed from: l0 */
            public Builder m36583l0(boolean z2) {
                this.f43274K = z2;
                return this;
            }

            /* JADX INFO: renamed from: m0 */
            public Builder m36584m0(boolean z2) {
                this.f43279P = z2;
                return this;
            }

            /* JADX INFO: renamed from: n0 */
            public Builder m36585n0(boolean z2) {
                this.f43278O = z2;
                return this;
            }

            /* JADX INFO: renamed from: o0 */
            public Builder m36586o0(boolean z2) {
                this.f43268E = z2;
                return this;
            }

            /* JADX INFO: renamed from: p0 */
            public Builder m36587p0(boolean z2) {
                this.f43266C = z2;
                return this;
            }

            /* JADX INFO: renamed from: q0 */
            public Builder m36588q0(boolean z2) {
                this.f43267D = z2;
                return this;
            }

            /* JADX INFO: renamed from: r0 */
            public Builder m36589r0(boolean z2) {
                this.f43275L = z2;
                return this;
            }

            /* JADX INFO: renamed from: s0 */
            public Builder m36590s0(boolean z2) {
                this.f43269F = z2;
                return this;
            }

            /* JADX INFO: renamed from: t0 */
            public Builder m36591t0(boolean z2) {
                this.f43276M = z2;
                return this;
            }

            /* JADX INFO: renamed from: u0 */
            public Builder m36592u0(boolean z2) {
                this.f43265B = z2;
                return this;
            }

            /* JADX INFO: renamed from: v0 */
            public Builder m36593v0(boolean z2) {
                super.m32481G(z2);
                return this;
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
            public Builder mo32482H(Context context) {
                super.mo32482H(context);
                return this;
            }

            /* JADX INFO: renamed from: x0 */
            public Builder m36595x0(int i3, TrackGroupArray trackGroupArray, SelectionOverride selectionOverride) {
                Map map = (Map) this.f43280Q.get(i3);
                if (map == null) {
                    map = new HashMap();
                    this.f43280Q.put(i3, map);
                }
                if (map.containsKey(trackGroupArray) && Util.m32981c(map.get(trackGroupArray), selectionOverride)) {
                    return this;
                }
                map.put(trackGroupArray, selectionOverride);
                return this;
            }

            /* JADX INFO: renamed from: z0 */
            public Builder m36596z0(boolean z2) {
                this.f43277N = z2;
                return this;
            }
        }

        static {
            Parameters parametersMo32479B = new Builder().mo32479B();
            f43226B0 = parametersMo32479B;
            f43227C0 = parametersMo32479B;
            f43228D0 = Util.m33029t0(1000);
            f43229E0 = Util.m33029t0(1001);
            f43230F0 = Util.m33029t0(1002);
            f43231G0 = Util.m33029t0(1003);
            f43232H0 = Util.m33029t0(1004);
            f43233I0 = Util.m33029t0(1005);
            f43234J0 = Util.m33029t0(1006);
            f43235K0 = Util.m33029t0(1007);
            f43236L0 = Util.m33029t0(1008);
            f43237M0 = Util.m33029t0(1009);
            f43238N0 = Util.m33029t0(1010);
            f43239O0 = Util.m33029t0(1011);
            f43240P0 = Util.m33029t0(1012);
            f43241Q0 = Util.m33029t0(C14244x8.f104564i);
            f43242R0 = Util.m33029t0(C14244x8.f104565j);
            f43243S0 = Util.m33029t0(1015);
            f43244T0 = Util.m33029t0(C14244x8.f104567l);
            f43245U0 = Util.m33029t0(1017);
            f43246V0 = Util.m33029t0(1018);
            f43247W0 = new Bundleable.Creator() { // from class: androidx.media3.exoplayer.trackselection.k
                @Override // androidx.media3.common.Bundleable.Creator
                public final Bundleable fromBundle(Bundle bundle) {
                    return DefaultTrackSelector.Parameters.m36533R(bundle);
                }
            };
        }

        private Parameters(Builder builder) {
            super(builder);
            this.f43249k0 = builder.f43265B;
            this.f43250l0 = builder.f43266C;
            this.f43251m0 = builder.f43267D;
            this.f43252n0 = builder.f43268E;
            this.f43253o0 = builder.f43269F;
            this.f43254p0 = builder.f43270G;
            this.f43255q0 = builder.f43271H;
            this.f43256r0 = builder.f43272I;
            this.f43257s0 = builder.f43273J;
            this.f43258t0 = builder.f43274K;
            this.f43259u0 = builder.f43275L;
            this.f43260v0 = builder.f43276M;
            this.f43261w0 = builder.f43277N;
            this.f43262x0 = builder.f43278O;
            this.f43263y0 = builder.f43279P;
            this.f43264z0 = builder.f43280Q;
            this.f43248A0 = builder.f43281R;
        }

        /* JADX INFO: renamed from: I */
        private static boolean m36528I(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i3)) < 0) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: J */
        private static boolean m36529J(SparseArray sparseArray, SparseArray sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i3));
                if (iIndexOfKey < 0 || !m36530K((Map) sparseArray.valueAt(i3), (Map) sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: K */
        private static boolean m36530K(Map map, Map map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                TrackGroupArray trackGroupArray = (TrackGroupArray) entry.getKey();
                if (!map2.containsKey(trackGroupArray) || !Util.m32981c(entry.getValue(), map2.get(trackGroupArray))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: M */
        public static Parameters m36531M(Context context) {
            return new Builder(context).mo32479B();
        }

        /* JADX INFO: renamed from: N */
        private static int[] m36532N(SparseBooleanArray sparseBooleanArray) {
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i3 = 0; i3 < sparseBooleanArray.size(); i3++) {
                iArr[i3] = sparseBooleanArray.keyAt(i3);
            }
            return iArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: R */
        public static /* synthetic */ Parameters m36533R(Bundle bundle) {
            return new Builder(bundle).mo32479B();
        }

        /* JADX INFO: renamed from: S */
        private static void m36534S(Bundle bundle, SparseArray sparseArray) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray2 = new SparseArray();
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                int iKeyAt = sparseArray.keyAt(i3);
                for (Map.Entry entry : ((Map) sparseArray.valueAt(i3)).entrySet()) {
                    SelectionOverride selectionOverride = (SelectionOverride) entry.getValue();
                    if (selectionOverride != null) {
                        sparseArray2.put(arrayList2.size(), selectionOverride);
                    }
                    arrayList2.add((TrackGroupArray) entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundle.putIntArray(f43238N0, Ints.m81720n(arrayList));
                bundle.putParcelableArrayList(f43239O0, BundleableUtil.m32668i(arrayList2));
                bundle.putSparseParcelableArray(f43240P0, BundleableUtil.m32669j(sparseArray2));
            }
        }

        /* JADX INFO: renamed from: L */
        public Builder m36550L() {
            return new Builder();
        }

        /* JADX INFO: renamed from: O */
        public boolean m36551O(int i3) {
            return this.f43248A0.get(i3);
        }

        /* JADX INFO: renamed from: P */
        public SelectionOverride m36552P(int i3, TrackGroupArray trackGroupArray) {
            Map map = (Map) this.f43264z0.get(i3);
            if (map != null) {
                return (SelectionOverride) map.get(trackGroupArray);
            }
            return null;
        }

        /* JADX INFO: renamed from: Q */
        public boolean m36553Q(int i3, TrackGroupArray trackGroupArray) {
            Map map = (Map) this.f43264z0.get(i3);
            return map != null && map.containsKey(trackGroupArray);
        }

        @Override // androidx.media3.common.TrackSelectionParameters
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Parameters.class != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            return super.equals(parameters) && this.f43249k0 == parameters.f43249k0 && this.f43250l0 == parameters.f43250l0 && this.f43251m0 == parameters.f43251m0 && this.f43252n0 == parameters.f43252n0 && this.f43253o0 == parameters.f43253o0 && this.f43254p0 == parameters.f43254p0 && this.f43255q0 == parameters.f43255q0 && this.f43256r0 == parameters.f43256r0 && this.f43257s0 == parameters.f43257s0 && this.f43258t0 == parameters.f43258t0 && this.f43259u0 == parameters.f43259u0 && this.f43260v0 == parameters.f43260v0 && this.f43261w0 == parameters.f43261w0 && this.f43262x0 == parameters.f43262x0 && this.f43263y0 == parameters.f43263y0 && m36528I(this.f43248A0, parameters.f43248A0) && m36529J(this.f43264z0, parameters.f43264z0);
        }

        @Override // androidx.media3.common.TrackSelectionParameters
        public int hashCode() {
            return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f43249k0 ? 1 : 0)) * 31) + (this.f43250l0 ? 1 : 0)) * 31) + (this.f43251m0 ? 1 : 0)) * 31) + (this.f43252n0 ? 1 : 0)) * 31) + (this.f43253o0 ? 1 : 0)) * 31) + (this.f43254p0 ? 1 : 0)) * 31) + (this.f43255q0 ? 1 : 0)) * 31) + (this.f43256r0 ? 1 : 0)) * 31) + (this.f43257s0 ? 1 : 0)) * 31) + (this.f43258t0 ? 1 : 0)) * 31) + (this.f43259u0 ? 1 : 0)) * 31) + (this.f43260v0 ? 1 : 0)) * 31) + (this.f43261w0 ? 1 : 0)) * 31) + (this.f43262x0 ? 1 : 0)) * 31) + (this.f43263y0 ? 1 : 0);
        }

        @Override // androidx.media3.common.TrackSelectionParameters, androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = super.toBundle();
            bundle.putBoolean(f43228D0, this.f43249k0);
            bundle.putBoolean(f43229E0, this.f43250l0);
            bundle.putBoolean(f43230F0, this.f43251m0);
            bundle.putBoolean(f43242R0, this.f43252n0);
            bundle.putBoolean(f43231G0, this.f43253o0);
            bundle.putBoolean(f43232H0, this.f43254p0);
            bundle.putBoolean(f43233I0, this.f43255q0);
            bundle.putBoolean(f43234J0, this.f43256r0);
            bundle.putBoolean(f43243S0, this.f43257s0);
            bundle.putBoolean(f43246V0, this.f43258t0);
            bundle.putBoolean(f43244T0, this.f43259u0);
            bundle.putBoolean(f43235K0, this.f43260v0);
            bundle.putBoolean(f43236L0, this.f43261w0);
            bundle.putBoolean(f43237M0, this.f43262x0);
            bundle.putBoolean(f43245U0, this.f43263y0);
            m36534S(bundle, this.f43264z0);
            bundle.putIntArray(f43241Q0, m36532N(this.f43248A0));
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Deprecated
    public static final class ParametersBuilder extends TrackSelectionParameters.Builder {

        /* JADX INFO: renamed from: B */
        private final Parameters.Builder f43282B;

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Parameters mo32479B() {
            return this.f43282B.mo32479B();
        }

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public ParametersBuilder mo32482H(Context context) {
            this.f43282B.mo32482H(context);
            return this;
        }

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public ParametersBuilder mo32483J(int i3, int i4, boolean z2) {
            this.f43282B.mo32483J(i3, i4, z2);
            return this;
        }

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public ParametersBuilder mo32484K(Context context, boolean z2) {
            this.f43282B.mo32484K(context, z2);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class SelectionOverride implements Bundleable {

        /* JADX INFO: renamed from: g */
        private static final String f43283g = Util.m33029t0(0);

        /* JADX INFO: renamed from: h */
        private static final String f43284h = Util.m33029t0(1);

        /* JADX INFO: renamed from: i */
        private static final String f43285i = Util.m33029t0(2);

        /* JADX INFO: renamed from: j */
        public static final Bundleable.Creator f43286j = new Bundleable.Creator() { // from class: androidx.media3.exoplayer.trackselection.l
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return DefaultTrackSelector.SelectionOverride.m36602b(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final int f43287b;

        /* JADX INFO: renamed from: c */
        public final int[] f43288c;

        /* JADX INFO: renamed from: d */
        public final int f43289d;

        /* JADX INFO: renamed from: f */
        public final int f43290f;

        public SelectionOverride(int i3, int[] iArr, int i4) {
            this.f43287b = i3;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f43288c = iArrCopyOf;
            this.f43289d = iArr.length;
            this.f43290f = i4;
            Arrays.sort(iArrCopyOf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ SelectionOverride m36602b(Bundle bundle) {
            int i3 = bundle.getInt(f43283g, -1);
            int[] intArray = bundle.getIntArray(f43284h);
            int i4 = bundle.getInt(f43285i, -1);
            Assertions.m32640a(i3 >= 0 && i4 >= 0);
            Assertions.m32644e(intArray);
            return new SelectionOverride(i3, intArray, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SelectionOverride.class != obj.getClass()) {
                return false;
            }
            SelectionOverride selectionOverride = (SelectionOverride) obj;
            return this.f43287b == selectionOverride.f43287b && Arrays.equals(this.f43288c, selectionOverride.f43288c) && this.f43290f == selectionOverride.f43290f;
        }

        public int hashCode() {
            return (((this.f43287b * 31) + Arrays.hashCode(this.f43288c)) * 31) + this.f43290f;
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(f43283g, this.f43287b);
            bundle.putIntArray(f43284h, this.f43288c);
            bundle.putInt(f43285i, this.f43290f);
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    private static class SpatializerWrapperV32 {

        /* JADX INFO: renamed from: a */
        private final Spatializer f43291a;

        /* JADX INFO: renamed from: b */
        private final boolean f43292b;

        /* JADX INFO: renamed from: c */
        private Handler f43293c;

        /* JADX INFO: renamed from: d */
        private Spatializer.OnSpatializerStateChangedListener f43294d;

        private SpatializerWrapperV32(Spatializer spatializer) {
            this.f43291a = spatializer;
            this.f43292b = spatializer.getImmersiveAudioLevel() != 0;
        }

        /* JADX INFO: renamed from: g */
        public static SpatializerWrapperV32 m36603g(Context context) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return null;
            }
            return new SpatializerWrapperV32(audioManager.getSpatializer());
        }

        /* JADX INFO: renamed from: a */
        public boolean m36604a(AudioAttributes audioAttributes, Format format) {
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(Util.m32939I((MimeTypes.AUDIO_E_AC3_JOC.equals(format.f38947n) && format.f38925A == 16) ? 12 : format.f38925A));
            int i3 = format.f38926B;
            if (i3 != -1) {
                channelMask.setSampleRate(i3);
            }
            return this.f43291a.canBeSpatialized(audioAttributes.m31764b().f38826a, channelMask.build());
        }

        /* JADX INFO: renamed from: b */
        public void m36605b(final DefaultTrackSelector defaultTrackSelector, Looper looper) {
            if (this.f43294d == null && this.f43293c == null) {
                this.f43294d = new Spatializer.OnSpatializerStateChangedListener() { // from class: androidx.media3.exoplayer.trackselection.DefaultTrackSelector.SpatializerWrapperV32.1
                    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
                    public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z2) {
                        defaultTrackSelector.m36486U();
                    }

                    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
                    public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z2) {
                        defaultTrackSelector.m36486U();
                    }
                };
                Handler handler = new Handler(looper);
                this.f43293c = handler;
                Spatializer spatializer = this.f43291a;
                Objects.requireNonNull(handler);
                spatializer.addOnSpatializerStateChangedListener(new ExecutorC2760x0(handler), this.f43294d);
            }
        }

        /* JADX INFO: renamed from: c */
        public boolean m36606c() {
            return this.f43291a.isAvailable();
        }

        /* JADX INFO: renamed from: d */
        public boolean m36607d() {
            return this.f43291a.isEnabled();
        }

        /* JADX INFO: renamed from: e */
        public boolean m36608e() {
            return this.f43292b;
        }

        /* JADX INFO: renamed from: f */
        public void m36609f() {
            Spatializer.OnSpatializerStateChangedListener onSpatializerStateChangedListener = this.f43294d;
            if (onSpatializerStateChangedListener == null || this.f43293c == null) {
                return;
            }
            this.f43291a.removeOnSpatializerStateChangedListener(onSpatializerStateChangedListener);
            ((Handler) Util.m32999i(this.f43293c)).removeCallbacksAndMessages(null);
            this.f43293c = null;
            this.f43294d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes8.dex */
    static final class TextTrackInfo extends TrackInfo<TextTrackInfo> implements Comparable<TextTrackInfo> {

        /* JADX INFO: renamed from: g */
        private final int f43297g;

        /* JADX INFO: renamed from: h */
        private final boolean f43298h;

        /* JADX INFO: renamed from: i */
        private final boolean f43299i;

        /* JADX INFO: renamed from: j */
        private final boolean f43300j;

        /* JADX INFO: renamed from: k */
        private final int f43301k;

        /* JADX INFO: renamed from: l */
        private final int f43302l;

        /* JADX INFO: renamed from: m */
        private final int f43303m;

        /* JADX INFO: renamed from: n */
        private final int f43304n;

        /* JADX INFO: renamed from: o */
        private final boolean f43305o;

        /* JADX WARN: Multi-variable type inference failed */
        public TextTrackInfo(int i3, TrackGroup trackGroup, int i4, Parameters parameters, int i5, String str) {
            int iM36471F;
            super(i3, trackGroup, i4);
            int i6 = 0;
            this.f43298h = DefaultTrackSelector.m36478M(i5, false);
            int i7 = this.f43309f.f38939f & (~parameters.f39590x);
            this.f43299i = (i7 & 1) != 0;
            this.f43300j = (i7 & 2) != 0;
            ImmutableList immutableListM80194A = parameters.f39588v.isEmpty() ? ImmutableList.m80194A("") : parameters.f39588v;
            int i8 = 0;
            while (true) {
                if (i8 >= immutableListM80194A.size()) {
                    i8 = Integer.MAX_VALUE;
                    iM36471F = 0;
                    break;
                } else {
                    iM36471F = DefaultTrackSelector.m36471F(this.f43309f, (String) immutableListM80194A.get(i8), parameters.f39591y);
                    if (iM36471F > 0) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            this.f43301k = i8;
            this.f43302l = iM36471F;
            int iM36474I = DefaultTrackSelector.m36474I(this.f43309f.f38940g, parameters.f39589w);
            this.f43303m = iM36474I;
            this.f43305o = (this.f43309f.f38940g & 1088) != 0;
            int iM36471F2 = DefaultTrackSelector.m36471F(this.f43309f, str, DefaultTrackSelector.m36488W(str) == null);
            this.f43304n = iM36471F2;
            boolean z2 = iM36471F > 0 || (parameters.f39588v.isEmpty() && iM36474I > 0) || this.f43299i || (this.f43300j && iM36471F2 > 0);
            if (DefaultTrackSelector.m36478M(i5, parameters.f43260v0) && z2) {
                i6 = 1;
            }
            this.f43297g = i6;
        }

        /* JADX INFO: renamed from: c */
        public static int m36610c(List list, List list2) {
            return ((TextTrackInfo) list.get(0)).compareTo((TextTrackInfo) list2.get(0));
        }

        /* JADX INFO: renamed from: e */
        public static ImmutableList m36611e(int i3, TrackGroup trackGroup, Parameters parameters, int[] iArr, String str) {
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            for (int i4 = 0; i4 < trackGroup.f39523b; i4++) {
                builderM80202o.mo80186a(new TextTrackInfo(i3, trackGroup, i4, parameters, iArr[i4], str));
            }
            return builderM80202o.m80218m();
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: a */
        public int mo36516a() {
            return this.f43297g;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(TextTrackInfo textTrackInfo) {
            ComparisonChain comparisonChainMo79905d = ComparisonChain.m79904k().mo79909h(this.f43298h, textTrackInfo.f43298h).mo79908g(Integer.valueOf(this.f43301k), Integer.valueOf(textTrackInfo.f43301k), Ordering.m80903f().mo79730m()).mo79905d(this.f43302l, textTrackInfo.f43302l).mo79905d(this.f43303m, textTrackInfo.f43303m).mo79909h(this.f43299i, textTrackInfo.f43299i).mo79908g(Boolean.valueOf(this.f43300j), Boolean.valueOf(textTrackInfo.f43300j), this.f43302l == 0 ? Ordering.m80903f() : Ordering.m80903f().mo79730m()).mo79905d(this.f43304n, textTrackInfo.f43304n);
            if (this.f43303m == 0) {
                comparisonChainMo79905d = comparisonChainMo79905d.mo79910i(this.f43305o, textTrackInfo.f43305o);
            }
            return comparisonChainMo79905d.mo79911j();
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean mo36517b(TextTrackInfo textTrackInfo) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    static abstract class TrackInfo<T extends TrackInfo<T>> {

        /* JADX INFO: renamed from: b */
        public final int f43306b;

        /* JADX INFO: renamed from: c */
        public final TrackGroup f43307c;

        /* JADX INFO: renamed from: d */
        public final int f43308d;

        /* JADX INFO: renamed from: f */
        public final Format f43309f;

        /* JADX INFO: loaded from: classes12.dex */
        public interface Factory<T extends TrackInfo<T>> {
            /* JADX INFO: renamed from: a */
            List mo36614a(int i3, TrackGroup trackGroup, int[] iArr);
        }

        public TrackInfo(int i3, TrackGroup trackGroup, int i4) {
            this.f43306b = i3;
            this.f43307c = trackGroup;
            this.f43308d = i4;
            this.f43309f = trackGroup.m32404c(i4);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo36516a();

        /* JADX INFO: renamed from: b */
        public abstract boolean mo36517b(TrackInfo trackInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    static final class VideoTrackInfo extends TrackInfo<VideoTrackInfo> {

        /* JADX INFO: renamed from: g */
        private final boolean f43310g;

        /* JADX INFO: renamed from: h */
        private final Parameters f43311h;

        /* JADX INFO: renamed from: i */
        private final boolean f43312i;

        /* JADX INFO: renamed from: j */
        private final boolean f43313j;

        /* JADX INFO: renamed from: k */
        private final int f43314k;

        /* JADX INFO: renamed from: l */
        private final int f43315l;

        /* JADX INFO: renamed from: m */
        private final int f43316m;

        /* JADX INFO: renamed from: n */
        private final int f43317n;

        /* JADX INFO: renamed from: o */
        private final boolean f43318o;

        /* JADX INFO: renamed from: p */
        private final boolean f43319p;

        /* JADX INFO: renamed from: q */
        private final int f43320q;

        /* JADX INFO: renamed from: r */
        private final boolean f43321r;

        /* JADX INFO: renamed from: s */
        private final boolean f43322s;

        /* JADX INFO: renamed from: t */
        private final int f43323t;

        /* JADX WARN: Code duplicated, block: B:31:0x004b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0079  */
        public VideoTrackInfo(int i3, TrackGroup trackGroup, int i4, Parameters parameters, int i5, int i6, boolean z2) {
            boolean z3;
            boolean z4;
            Format format;
            int i7;
            int i8;
            int i9;
            Format format2;
            int i10;
            int i11;
            int i12;
            super(i3, trackGroup, i4);
            this.f43311h = parameters;
            int i13 = parameters.f43251m0 ? 24 : 16;
            this.f43319p = parameters.f43250l0 && (i6 & i13) != 0;
            if (!z2 || (((i10 = (format2 = this.f43309f).f38952s) != -1 && i10 > parameters.f39569b) || ((i11 = format2.f38953t) != -1 && i11 > parameters.f39570c))) {
                z3 = false;
            } else {
                float f3 = format2.f38954u;
                if ((f3 == -1.0f || f3 <= parameters.f39571d) && ((i12 = format2.f38943j) == -1 || i12 <= parameters.f39572f)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            this.f43310g = z3;
            if (!z2 || (((i7 = (format = this.f43309f).f38952s) != -1 && i7 < parameters.f39573g) || ((i8 = format.f38953t) != -1 && i8 < parameters.f39574h))) {
                z4 = false;
            } else {
                float f4 = format.f38954u;
                if ((f4 == -1.0f || f4 >= parameters.f39575i) && ((i9 = format.f38943j) == -1 || i9 >= parameters.f39576j)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            this.f43312i = z4;
            this.f43313j = DefaultTrackSelector.m36478M(i5, false);
            Format format3 = this.f43309f;
            this.f43314k = format3.f38943j;
            this.f43315l = format3.m31845f();
            this.f43317n = DefaultTrackSelector.m36474I(this.f43309f.f38940g, parameters.f39581o);
            int i14 = this.f43309f.f38940g;
            this.f43318o = i14 == 0 || (i14 & 1) != 0;
            int i15 = 0;
            while (true) {
                if (i15 >= parameters.f39580n.size()) {
                    i15 = Integer.MAX_VALUE;
                    break;
                }
                String str = this.f43309f.f38947n;
                if (str != null && str.equals(parameters.f39580n.get(i15))) {
                    break;
                } else {
                    i15++;
                }
            }
            this.f43316m = i15;
            this.f43321r = AbstractC2909r1.m35809j(i5) == 128;
            this.f43322s = AbstractC2909r1.m35811l(i5) == 64;
            this.f43323t = DefaultTrackSelector.m36475J(this.f43309f.f38947n);
            this.f43320q = m36621j(i5, i13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static int m36617e(VideoTrackInfo videoTrackInfo, VideoTrackInfo videoTrackInfo2) {
            ComparisonChain comparisonChainMo79909h = ComparisonChain.m79904k().mo79909h(videoTrackInfo.f43313j, videoTrackInfo2.f43313j).mo79905d(videoTrackInfo.f43317n, videoTrackInfo2.f43317n).mo79909h(videoTrackInfo.f43318o, videoTrackInfo2.f43318o).mo79909h(videoTrackInfo.f43310g, videoTrackInfo2.f43310g).mo79909h(videoTrackInfo.f43312i, videoTrackInfo2.f43312i).mo79908g(Integer.valueOf(videoTrackInfo.f43316m), Integer.valueOf(videoTrackInfo2.f43316m), Ordering.m80903f().mo79730m()).mo79909h(videoTrackInfo.f43321r, videoTrackInfo2.f43321r).mo79909h(videoTrackInfo.f43322s, videoTrackInfo2.f43322s);
            if (videoTrackInfo.f43321r && videoTrackInfo.f43322s) {
                comparisonChainMo79909h = comparisonChainMo79909h.mo79905d(videoTrackInfo.f43323t, videoTrackInfo2.f43323t);
            }
            return comparisonChainMo79909h.mo79911j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static int m36618g(VideoTrackInfo videoTrackInfo, VideoTrackInfo videoTrackInfo2) {
            Ordering orderingMo79730m = (videoTrackInfo.f43310g && videoTrackInfo.f43313j) ? DefaultTrackSelector.f43196k : DefaultTrackSelector.f43196k.mo79730m();
            return ComparisonChain.m79904k().mo79908g(Integer.valueOf(videoTrackInfo.f43314k), Integer.valueOf(videoTrackInfo2.f43314k), videoTrackInfo.f43311h.f39592z ? DefaultTrackSelector.f43196k.mo79730m() : DefaultTrackSelector.f43197l).mo79908g(Integer.valueOf(videoTrackInfo.f43315l), Integer.valueOf(videoTrackInfo2.f43315l), orderingMo79730m).mo79908g(Integer.valueOf(videoTrackInfo.f43314k), Integer.valueOf(videoTrackInfo2.f43314k), orderingMo79730m).mo79911j();
        }

        /* JADX INFO: renamed from: h */
        public static int m36619h(List list, List list2) {
            return ComparisonChain.m79904k().mo79908g((VideoTrackInfo) Collections.max(list, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.t
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m36617e((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), (VideoTrackInfo) Collections.max(list2, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.t
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m36617e((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), new Comparator() { // from class: androidx.media3.exoplayer.trackselection.t
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m36617e((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }).mo79905d(list.size(), list2.size()).mo79908g((VideoTrackInfo) Collections.max(list, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.u
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m36618g((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), (VideoTrackInfo) Collections.max(list2, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.u
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m36618g((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), new Comparator() { // from class: androidx.media3.exoplayer.trackselection.u
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m36618g((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }).mo79911j();
        }

        /* JADX INFO: renamed from: i */
        public static ImmutableList m36620i(int i3, TrackGroup trackGroup, Parameters parameters, int[] iArr, int i4) {
            int iM36472G = DefaultTrackSelector.m36472G(trackGroup, parameters.f39577k, parameters.f39578l, parameters.f39579m);
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            for (int i5 = 0; i5 < trackGroup.f39523b; i5++) {
                int iM31845f = trackGroup.m32404c(i5).m31845f();
                builderM80202o.mo80186a(new VideoTrackInfo(i3, trackGroup, i5, parameters, iArr[i5], i4, iM36472G == Integer.MAX_VALUE || (iM31845f != -1 && iM31845f <= iM36472G)));
            }
            return builderM80202o.m80218m();
        }

        /* JADX INFO: renamed from: j */
        private int m36621j(int i3, int i4) {
            if ((this.f43309f.f38940g & Http2.INITIAL_MAX_FRAME_SIZE) != 0 || !DefaultTrackSelector.m36478M(i3, this.f43311h.f43260v0)) {
                return 0;
            }
            if (!this.f43310g && !this.f43311h.f43249k0) {
                return 0;
            }
            if (DefaultTrackSelector.m36478M(i3, false) && this.f43312i && this.f43310g && this.f43309f.f38943j != -1) {
                Parameters parameters = this.f43311h;
                if (!parameters.f39566A && !parameters.f39592z && (i3 & i4) != 0) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: a */
        public int mo36516a() {
            return this.f43320q;
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean mo36517b(VideoTrackInfo videoTrackInfo) {
            return (this.f43319p || Util.m32981c(this.f43309f.f38947n, videoTrackInfo.f43309f.f38947n)) && (this.f43311h.f43252n0 || (this.f43321r == videoTrackInfo.f43321r && this.f43322s == videoTrackInfo.f43322s));
        }
    }

    public DefaultTrackSelector(Context context) {
        this(context, new AdaptiveTrackSelection.Factory());
    }

    public DefaultTrackSelector(Context context, TrackSelectionParameters trackSelectionParameters, ExoTrackSelection.Factory factory) {
        this(trackSelectionParameters, factory, context);
    }

    public DefaultTrackSelector(Context context, ExoTrackSelection.Factory factory) {
        this(context, Parameters.m36531M(context), factory);
    }

    private DefaultTrackSelector(TrackSelectionParameters trackSelectionParameters, ExoTrackSelection.Factory factory, Context context) {
        this.f43198d = new Object();
        this.f43199e = context != null ? context.getApplicationContext() : null;
        this.f43200f = factory;
        if (trackSelectionParameters instanceof Parameters) {
            this.f43202h = (Parameters) trackSelectionParameters;
        } else {
            this.f43202h = (context == null ? Parameters.f43226B0 : Parameters.m36531M(context)).m36550L().m36578g0(trackSelectionParameters).mo32479B();
        }
        this.f43204j = AudioAttributes.f38813i;
        boolean z2 = context != null && Util.m32924A0(context);
        this.f43201g = z2;
        if (!z2 && context != null && Util.f39943a >= 32) {
            this.f43203i = SpatializerWrapperV32.m36603g(context);
        }
        if (this.f43202h.f43259u0 && context == null) {
            Log.m32767i("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    /* JADX INFO: renamed from: C */
    private static void m36468C(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, Parameters parameters, ExoTrackSelection.Definition[] definitionArr) {
        int iM36631d = mappedTrackInfo.m36631d();
        for (int i3 = 0; i3 < iM36631d; i3++) {
            TrackGroupArray trackGroupArrayM36633f = mappedTrackInfo.m36633f(i3);
            if (parameters.m36553Q(i3, trackGroupArrayM36633f)) {
                SelectionOverride selectionOverrideM36552P = parameters.m36552P(i3, trackGroupArrayM36633f);
                definitionArr[i3] = (selectionOverrideM36552P == null || selectionOverrideM36552P.f43288c.length == 0) ? null : new ExoTrackSelection.Definition(trackGroupArrayM36633f.m36219b(selectionOverrideM36552P.f43287b), selectionOverrideM36552P.f43288c, selectionOverrideM36552P.f43290f);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    private static void m36469D(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, TrackSelectionParameters trackSelectionParameters, ExoTrackSelection.Definition[] definitionArr) {
        int iM36631d = mappedTrackInfo.m36631d();
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < iM36631d; i3++) {
            m36470E(mappedTrackInfo.m36633f(i3), trackSelectionParameters, map);
        }
        m36470E(mappedTrackInfo.m36635h(), trackSelectionParameters, map);
        for (int i4 = 0; i4 < iM36631d; i4++) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) map.get(Integer.valueOf(mappedTrackInfo.m36632e(i4)));
            if (trackSelectionOverride != null) {
                definitionArr[i4] = (trackSelectionOverride.f39532c.isEmpty() || mappedTrackInfo.m36633f(i4).m36220c(trackSelectionOverride.f39531b) == -1) ? null : new ExoTrackSelection.Definition(trackSelectionOverride.f39531b, Ints.m81720n(trackSelectionOverride.f39532c));
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private static void m36470E(TrackGroupArray trackGroupArray, TrackSelectionParameters trackSelectionParameters, Map map) {
        TrackSelectionOverride trackSelectionOverride;
        for (int i3 = 0; i3 < trackGroupArray.f42897b; i3++) {
            TrackSelectionOverride trackSelectionOverride2 = (TrackSelectionOverride) trackSelectionParameters.f39567B.get(trackGroupArray.m36219b(i3));
            if (trackSelectionOverride2 != null && ((trackSelectionOverride = (TrackSelectionOverride) map.get(Integer.valueOf(trackSelectionOverride2.m32408b()))) == null || (trackSelectionOverride.f39532c.isEmpty() && !trackSelectionOverride2.f39532c.isEmpty()))) {
                map.put(Integer.valueOf(trackSelectionOverride2.m32408b()), trackSelectionOverride2);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    protected static int m36471F(Format format, String str, boolean z2) {
        if (!TextUtils.isEmpty(str) && str.equals(format.f38938d)) {
            return 4;
        }
        String strM36488W = m36488W(str);
        String strM36488W2 = m36488W(format.f38938d);
        if (strM36488W2 == null || strM36488W == null) {
            return (z2 && strM36488W2 == null) ? 1 : 0;
        }
        if (strM36488W2.startsWith(strM36488W) || strM36488W.startsWith(strM36488W2)) {
            return 3;
        }
        return Util.m32980b1(strM36488W2, "-")[0].equals(Util.m32980b1(strM36488W, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static int m36472G(TrackGroup trackGroup, int i3, int i4, boolean z2) {
        int i5;
        int i6 = Integer.MAX_VALUE;
        if (i3 != Integer.MAX_VALUE && i4 != Integer.MAX_VALUE) {
            for (int i7 = 0; i7 < trackGroup.f39523b; i7++) {
                Format formatM32404c = trackGroup.m32404c(i7);
                int i8 = formatM32404c.f38952s;
                if (i8 > 0 && (i5 = formatM32404c.f38953t) > 0) {
                    Point pointM36473H = m36473H(z2, i3, i4, i8, i5);
                    int i9 = formatM32404c.f38952s;
                    int i10 = formatM32404c.f38953t;
                    int i11 = i9 * i10;
                    if (i9 >= ((int) (pointM36473H.x * 0.98f)) && i10 >= ((int) (pointM36473H.y * 0.98f)) && i11 < i6) {
                        i6 = i11;
                    }
                }
            }
        }
        return i6;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    /* JADX INFO: renamed from: H */
    private static Point m36473H(boolean z2, int i3, int i4, int i5, int i6) {
        if (z2) {
            if ((i5 > i6) == (i3 > i4)) {
                i4 = i3;
                i3 = i4;
            }
        } else {
            i4 = i3;
            i3 = i4;
        }
        int i7 = i5 * i3;
        int i8 = i6 * i4;
        return i7 >= i8 ? new Point(i4, Util.m33005k(i8, i5)) : new Point(Util.m33005k(i7, i6), i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static int m36474I(int i3, int i4) {
        if (i3 == 0 || i3 != i4) {
            return Integer.bitCount(i3 & i4);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static int m36475J(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "video/dolby-vision":
                return 5;
            case "video/av01":
                return 4;
            case "video/hevc":
                return 3;
            case "video/avc":
                return 1;
            case "video/x-vnd.on2.vp9":
                return 2;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public boolean m36476K(Format format) {
        boolean z2;
        SpatializerWrapperV32 spatializerWrapperV32;
        SpatializerWrapperV32 spatializerWrapperV33;
        synchronized (this.f43198d) {
            try {
                if (this.f43202h.f43259u0 && !this.f43201g && format.f38925A > 2 && (!m36477L(format) || (Util.f39943a >= 32 && (spatializerWrapperV33 = this.f43203i) != null && spatializerWrapperV33.m36608e()))) {
                    z2 = Util.f39943a >= 32 && (spatializerWrapperV32 = this.f43203i) != null && spatializerWrapperV32.m36608e() && this.f43203i.m36606c() && this.f43203i.m36607d() && this.f43203i.m36604a(this.f43204j, format);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: L */
    private static boolean m36477L(Format format) {
        String str = format.f38947n;
        if (str == null) {
            return false;
        }
        str.hashCode();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/ac4":
            case "audio/eac3":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: M */
    protected static boolean m36478M(int i3, boolean z2) {
        int iM35810k = AbstractC2909r1.m35810k(i3);
        return iM35810k == 4 || (z2 && iM35810k == 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public /* synthetic */ List m36479N(Parameters parameters, boolean z2, int[] iArr, int i3, TrackGroup trackGroup, int[] iArr2) {
        return AudioTrackInfo.m36514e(i3, trackGroup, parameters, iArr2, z2, new Predicate() { // from class: androidx.media3.exoplayer.trackselection.j
            @Override // com.google.common.base.Predicate
            public final boolean apply(Object obj) {
                return this.f43357b.m36476K((Format) obj);
            }
        }, iArr[i3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static /* synthetic */ List m36480O(Parameters parameters, String str, int i3, TrackGroup trackGroup, int[] iArr) {
        return TextTrackInfo.m36611e(i3, trackGroup, parameters, iArr, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static /* synthetic */ List m36481P(Parameters parameters, int[] iArr, int i3, TrackGroup trackGroup, int[] iArr2) {
        return VideoTrackInfo.m36620i(i3, trackGroup, parameters, iArr2, iArr[i3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ int m36482Q(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static /* synthetic */ int m36483R(Integer num, Integer num2) {
        return 0;
    }

    /* JADX INFO: renamed from: S */
    private static void m36484S(Parameters parameters, MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, RendererConfiguration[] rendererConfigurationArr, ExoTrackSelection[] exoTrackSelectionArr) {
        int i3 = -1;
        boolean z2 = false;
        int i4 = 0;
        for (int i5 = 0; i5 < mappedTrackInfo.m36631d(); i5++) {
            int iM36632e = mappedTrackInfo.m36632e(i5);
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i5];
            if (iM36632e != 1 && exoTrackSelection != null) {
                return;
            }
            if (iM36632e == 1 && exoTrackSelection != null && exoTrackSelection.length() == 1) {
                if (m36489X(parameters, iArr[i5][mappedTrackInfo.m36633f(i5).m36220c(exoTrackSelection.getTrackGroup())][exoTrackSelection.getIndexInTrackGroup(0)], exoTrackSelection.getSelectedFormat())) {
                    i4++;
                    i3 = i5;
                }
            }
        }
        if (i4 == 1) {
            int i6 = parameters.f39587u.f39598c ? 1 : 2;
            RendererConfiguration rendererConfiguration = rendererConfigurationArr[i3];
            if (rendererConfiguration != null && rendererConfiguration.f40804b) {
                z2 = true;
            }
            rendererConfigurationArr[i3] = new RendererConfiguration(i6, z2);
        }
    }

    /* JADX INFO: renamed from: T */
    private static void m36485T(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, RendererConfiguration[] rendererConfigurationArr, ExoTrackSelection[] exoTrackSelectionArr) {
        boolean z2;
        int i3 = 0;
        int i4 = -1;
        int i5 = -1;
        while (true) {
            if (i3 >= mappedTrackInfo.m36631d()) {
                z2 = true;
                break;
            }
            int iM36632e = mappedTrackInfo.m36632e(i3);
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
            if ((iM36632e == 1 || iM36632e == 2) && exoTrackSelection != null && m36490Y(iArr[i3], mappedTrackInfo.m36633f(i3), exoTrackSelection)) {
                if (iM36632e == 1) {
                    if (i5 != -1) {
                        z2 = false;
                        break;
                    }
                    i5 = i3;
                } else {
                    if (i4 != -1) {
                        z2 = false;
                        break;
                    }
                    i4 = i3;
                }
            }
            i3++;
        }
        if (z2 && ((i5 == -1 || i4 == -1) ? false : true)) {
            RendererConfiguration rendererConfiguration = new RendererConfiguration(0, true);
            rendererConfigurationArr[i5] = rendererConfiguration;
            rendererConfigurationArr[i4] = rendererConfiguration;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m36486U() {
        boolean z2;
        SpatializerWrapperV32 spatializerWrapperV32;
        synchronized (this.f43198d) {
            try {
                z2 = this.f43202h.f43259u0 && !this.f43201g && Util.f39943a >= 32 && (spatializerWrapperV32 = this.f43203i) != null && spatializerWrapperV32.m36608e();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            m36645e();
        }
    }

    /* JADX INFO: renamed from: V */
    private void m36487V(Renderer renderer) {
        boolean z2;
        synchronized (this.f43198d) {
            z2 = this.f43202h.f43263y0;
        }
        if (z2) {
            m36646f(renderer);
        }
    }

    /* JADX INFO: renamed from: W */
    protected static String m36488W(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C16907C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static boolean m36489X(Parameters parameters, int i3, Format format) {
        if (AbstractC2909r1.m35808i(i3) == 0) {
            return false;
        }
        if (parameters.f39587u.f39599d && (AbstractC2909r1.m35808i(i3) & C13781a.f101803n) == 0) {
            return false;
        }
        if (parameters.f39587u.f39598c) {
            return !(format.f38928D != 0 || format.f38929E != 0) || ((AbstractC2909r1.m35808i(i3) & 1024) != 0);
        }
        return true;
    }

    /* JADX INFO: renamed from: Y */
    private static boolean m36490Y(int[][] iArr, TrackGroupArray trackGroupArray, ExoTrackSelection exoTrackSelection) {
        if (exoTrackSelection == null) {
            return false;
        }
        int iM36220c = trackGroupArray.m36220c(exoTrackSelection.getTrackGroup());
        for (int i3 = 0; i3 < exoTrackSelection.length(); i3++) {
            if (AbstractC2909r1.m35812m(iArr[iM36220c][exoTrackSelection.getIndexInTrackGroup(i3)]) != 32) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d0 */
    private Pair m36491d0(int i3, MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, TrackInfo.Factory factory, Comparator comparator) {
        int i4;
        RandomAccess randomAccessM80194A;
        ArrayList arrayList = new ArrayList();
        int iM36631d = mappedTrackInfo.m36631d();
        int i5 = 0;
        while (i5 < iM36631d) {
            if (i3 == mappedTrackInfo.m36632e(i5)) {
                TrackGroupArray trackGroupArrayM36633f = mappedTrackInfo.m36633f(i5);
                for (int i6 = 0; i6 < trackGroupArrayM36633f.f42897b; i6++) {
                    TrackGroup trackGroupM36219b = trackGroupArrayM36633f.m36219b(i6);
                    List listMo36614a = factory.mo36614a(i5, trackGroupM36219b, iArr[i5][i6]);
                    boolean[] zArr = new boolean[trackGroupM36219b.f39523b];
                    int i7 = 0;
                    while (i7 < trackGroupM36219b.f39523b) {
                        TrackInfo trackInfo = (TrackInfo) listMo36614a.get(i7);
                        int iMo36516a = trackInfo.mo36516a();
                        if (zArr[i7] || iMo36516a == 0) {
                            i4 = iM36631d;
                        } else {
                            if (iMo36516a == 1) {
                                randomAccessM80194A = ImmutableList.m80194A(trackInfo);
                                i4 = iM36631d;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(trackInfo);
                                int i8 = i7 + 1;
                                while (i8 < trackGroupM36219b.f39523b) {
                                    TrackInfo trackInfo2 = (TrackInfo) listMo36614a.get(i8);
                                    int i9 = iM36631d;
                                    if (trackInfo2.mo36516a() == 2 && trackInfo.mo36517b(trackInfo2)) {
                                        arrayList2.add(trackInfo2);
                                        zArr[i8] = true;
                                    }
                                    i8++;
                                    iM36631d = i9;
                                }
                                i4 = iM36631d;
                                randomAccessM80194A = arrayList2;
                            }
                            arrayList.add(randomAccessM80194A);
                        }
                        i7++;
                        iM36631d = i4;
                    }
                }
            }
            i5++;
            iM36631d = iM36631d;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((TrackInfo) list.get(i10)).f43308d;
        }
        TrackInfo trackInfo3 = (TrackInfo) list.get(0);
        return Pair.create(new ExoTrackSelection.Definition(trackInfo3.f43307c, iArr2), Integer.valueOf(trackInfo3.f43306b));
    }

    /* JADX INFO: renamed from: Z */
    protected ExoTrackSelection.Definition[] m36503Z(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2, Parameters parameters) {
        String str;
        int iM36631d = mappedTrackInfo.m36631d();
        ExoTrackSelection.Definition[] definitionArr = new ExoTrackSelection.Definition[iM36631d];
        Pair pairM36508e0 = m36508e0(mappedTrackInfo, iArr, iArr2, parameters);
        if (pairM36508e0 != null) {
            definitionArr[((Integer) pairM36508e0.second).intValue()] = (ExoTrackSelection.Definition) pairM36508e0.first;
        }
        Pair pairM36504a0 = m36504a0(mappedTrackInfo, iArr, iArr2, parameters);
        if (pairM36504a0 != null) {
            definitionArr[((Integer) pairM36504a0.second).intValue()] = (ExoTrackSelection.Definition) pairM36504a0.first;
        }
        if (pairM36504a0 == null) {
            str = null;
        } else {
            Object obj = pairM36504a0.first;
            str = ((ExoTrackSelection.Definition) obj).f43324a.m32404c(((ExoTrackSelection.Definition) obj).f43325b[0]).f38938d;
        }
        Pair pairM36507c0 = m36507c0(mappedTrackInfo, iArr, parameters, str);
        if (pairM36507c0 != null) {
            definitionArr[((Integer) pairM36507c0.second).intValue()] = (ExoTrackSelection.Definition) pairM36507c0.first;
        }
        for (int i3 = 0; i3 < iM36631d; i3++) {
            int iM36632e = mappedTrackInfo.m36632e(i3);
            if (iM36632e != 2 && iM36632e != 1 && iM36632e != 3) {
                definitionArr[i3] = m36505b0(iM36632e, mappedTrackInfo.m36633f(i3), iArr[i3], parameters);
            }
        }
        return definitionArr;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities.Listener
    /* JADX INFO: renamed from: a */
    public void mo34028a(Renderer renderer) {
        m36487V(renderer);
    }

    /* JADX INFO: renamed from: a0 */
    protected Pair m36504a0(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, final int[] iArr2, final Parameters parameters) {
        final boolean z2 = false;
        for (int i3 = 0; i3 < mappedTrackInfo.m36631d(); i3++) {
            if (2 == mappedTrackInfo.m36632e(i3) && mappedTrackInfo.m36633f(i3).f42897b > 0) {
                z2 = true;
                break;
            }
        }
        return m36491d0(1, mappedTrackInfo, iArr, new TrackInfo.Factory() { // from class: androidx.media3.exoplayer.trackselection.d
            @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
            /* JADX INFO: renamed from: a */
            public final List mo36614a(int i4, TrackGroup trackGroup, int[] iArr3) {
                return this.f43349a.m36479N(parameters, z2, iArr2, i4, trackGroup, iArr3);
            }
        }, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.AudioTrackInfo.m36513c((List) obj, (List) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: b0 */
    protected ExoTrackSelection.Definition m36505b0(int i3, TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) {
        if (parameters.f39587u.f39597b == 2) {
            return null;
        }
        TrackGroup trackGroup = null;
        OtherTrackScore otherTrackScore = null;
        int i4 = 0;
        for (int i5 = 0; i5 < trackGroupArray.f42897b; i5++) {
            TrackGroup trackGroupM36219b = trackGroupArray.m36219b(i5);
            int[] iArr2 = iArr[i5];
            for (int i6 = 0; i6 < trackGroupM36219b.f39523b; i6++) {
                if (m36478M(iArr2[i6], parameters.f43260v0)) {
                    OtherTrackScore otherTrackScore2 = new OtherTrackScore(trackGroupM36219b.m32404c(i6), iArr2[i6]);
                    if (otherTrackScore == null || otherTrackScore2.compareTo(otherTrackScore) > 0) {
                        trackGroup = trackGroupM36219b;
                        i4 = i6;
                        otherTrackScore = otherTrackScore2;
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new ExoTrackSelection.Definition(trackGroup, i4);
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    /* JADX INFO: renamed from: c */
    public RendererCapabilities.Listener mo36506c() {
        return this;
    }

    /* JADX INFO: renamed from: c0 */
    protected Pair m36507c0(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, final Parameters parameters, final String str) {
        if (parameters.f39587u.f39597b == 2) {
            return null;
        }
        return m36491d0(3, mappedTrackInfo, iArr, new TrackInfo.Factory() { // from class: androidx.media3.exoplayer.trackselection.h
            @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
            /* JADX INFO: renamed from: a */
            public final List mo36614a(int i3, TrackGroup trackGroup, int[] iArr2) {
                return DefaultTrackSelector.m36480O(parameters, str, i3, trackGroup, iArr2);
            }
        }, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.TextTrackInfo.m36610c((List) obj, (List) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: e0 */
    protected Pair m36508e0(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, final int[] iArr2, final Parameters parameters) {
        if (parameters.f39587u.f39597b == 2) {
            return null;
        }
        return m36491d0(2, mappedTrackInfo, iArr, new TrackInfo.Factory() { // from class: androidx.media3.exoplayer.trackselection.f
            @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
            /* JADX INFO: renamed from: a */
            public final List mo36614a(int i3, TrackGroup trackGroup, int[] iArr3) {
                return DefaultTrackSelector.m36481P(parameters, iArr2, i3, trackGroup, iArr3);
            }
        }, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.VideoTrackInfo.m36619h((List) obj, (List) obj2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    /* JADX INFO: renamed from: g */
    public boolean mo36509g() {
        return true;
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    /* JADX INFO: renamed from: i */
    public void mo36510i() {
        SpatializerWrapperV32 spatializerWrapperV32;
        synchronized (this.f43198d) {
            try {
                if (Util.f39943a >= 32 && (spatializerWrapperV32 = this.f43203i) != null) {
                    spatializerWrapperV32.m36609f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        super.mo36510i();
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    /* JADX INFO: renamed from: k */
    public void mo36511k(AudioAttributes audioAttributes) {
        boolean zEquals;
        synchronized (this.f43198d) {
            zEquals = this.f43204j.equals(audioAttributes);
            this.f43204j = audioAttributes;
        }
        if (zEquals) {
            return;
        }
        m36486U();
    }

    @Override // androidx.media3.exoplayer.trackselection.MappingTrackSelector
    /* JADX INFO: renamed from: o */
    protected final Pair mo36512o(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
        Parameters parameters;
        SpatializerWrapperV32 spatializerWrapperV32;
        synchronized (this.f43198d) {
            try {
                parameters = this.f43202h;
                if (parameters.f43259u0 && Util.f39943a >= 32 && (spatializerWrapperV32 = this.f43203i) != null) {
                    spatializerWrapperV32.m36605b(this, (Looper) Assertions.m32648i(Looper.myLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int iM36631d = mappedTrackInfo.m36631d();
        ExoTrackSelection.Definition[] definitionArrM36503Z = m36503Z(mappedTrackInfo, iArr, iArr2, parameters);
        m36469D(mappedTrackInfo, parameters, definitionArrM36503Z);
        m36468C(mappedTrackInfo, parameters, definitionArrM36503Z);
        for (int i3 = 0; i3 < iM36631d; i3++) {
            int iM36632e = mappedTrackInfo.m36632e(i3);
            if (parameters.m36551O(i3) || parameters.f39568C.contains(Integer.valueOf(iM36632e))) {
                definitionArrM36503Z[i3] = null;
            }
        }
        ExoTrackSelection[] exoTrackSelectionArrMo35670a = this.f43200f.mo35670a(definitionArrM36503Z, m36643b(), mediaPeriodId, timeline);
        RendererConfiguration[] rendererConfigurationArr = new RendererConfiguration[iM36631d];
        for (int i4 = 0; i4 < iM36631d; i4++) {
            rendererConfigurationArr[i4] = (parameters.m36551O(i4) || parameters.f39568C.contains(Integer.valueOf(mappedTrackInfo.m36632e(i4))) || (mappedTrackInfo.m36632e(i4) != -2 && exoTrackSelectionArrMo35670a[i4] == null)) ? null : RendererConfiguration.f40802c;
        }
        if (parameters.f43261w0) {
            m36485T(mappedTrackInfo, iArr, rendererConfigurationArr, exoTrackSelectionArrMo35670a);
        }
        if (parameters.f39587u.f39597b != 0) {
            m36484S(parameters, mappedTrackInfo, iArr, rendererConfigurationArr, exoTrackSelectionArrMo35670a);
        }
        return Pair.create(rendererConfigurationArr, exoTrackSelectionArrMo35670a);
    }
}
