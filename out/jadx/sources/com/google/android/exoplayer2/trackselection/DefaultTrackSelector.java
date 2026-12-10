package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.Spatializer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.audio.ExecutorC2760x0;
import com.google.android.exoplayer2.AbstractC10020r1;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Predicate;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.google.common.primitives.Ints;
import com.json.C14244x8;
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
@Deprecated
public class DefaultTrackSelector extends MappingTrackSelector implements RendererCapabilities.Listener {

    /* JADX INFO: renamed from: k */
    private static final Ordering f79240k = Ordering.m80902b(new Comparator() { // from class: com.google.android.exoplayer2.trackselection.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return DefaultTrackSelector.m72623O((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: l */
    private static final Ordering f79241l = Ordering.m80902b(new Comparator() { // from class: com.google.android.exoplayer2.trackselection.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return DefaultTrackSelector.m72624P((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d */
    private final Object f79242d;

    /* JADX INFO: renamed from: e */
    public final Context f79243e;

    /* JADX INFO: renamed from: f */
    private final ExoTrackSelection.Factory f79244f;

    /* JADX INFO: renamed from: g */
    private final boolean f79245g;

    /* JADX INFO: renamed from: h */
    private Parameters f79246h;

    /* JADX INFO: renamed from: i */
    private SpatializerWrapperV32 f79247i;

    /* JADX INFO: renamed from: j */
    private AudioAttributes f79248j;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    static final class AudioTrackInfo extends TrackInfo<AudioTrackInfo> implements Comparable<AudioTrackInfo> {

        /* JADX INFO: renamed from: g */
        private final int f79249g;

        /* JADX INFO: renamed from: h */
        private final boolean f79250h;

        /* JADX INFO: renamed from: i */
        private final String f79251i;

        /* JADX INFO: renamed from: j */
        private final Parameters f79252j;

        /* JADX INFO: renamed from: k */
        private final boolean f79253k;

        /* JADX INFO: renamed from: l */
        private final int f79254l;

        /* JADX INFO: renamed from: m */
        private final int f79255m;

        /* JADX INFO: renamed from: n */
        private final int f79256n;

        /* JADX INFO: renamed from: o */
        private final boolean f79257o;

        /* JADX INFO: renamed from: p */
        private final int f79258p;

        /* JADX INFO: renamed from: q */
        private final int f79259q;

        /* JADX INFO: renamed from: r */
        private final boolean f79260r;

        /* JADX INFO: renamed from: s */
        private final int f79261s;

        /* JADX INFO: renamed from: t */
        private final int f79262t;

        /* JADX INFO: renamed from: u */
        private final int f79263u;

        /* JADX INFO: renamed from: v */
        private final int f79264v;

        /* JADX INFO: renamed from: w */
        private final boolean f79265w;

        /* JADX INFO: renamed from: x */
        private final boolean f79266x;

        /* JADX WARN: Multi-variable type inference failed */
        public AudioTrackInfo(int i3, TrackGroup trackGroup, int i4, Parameters parameters, int i5, boolean z2, Predicate predicate) {
            int i6;
            int iM72612C;
            int iM72612C2;
            super(i3, trackGroup, i4);
            this.f79252j = parameters;
            this.f79251i = DefaultTrackSelector.m72628T(this.f79349f.f73588d);
            this.f79253k = DefaultTrackSelector.m72619K(i5, false);
            int i7 = 0;
            while (true) {
                i6 = Integer.MAX_VALUE;
                if (i7 >= parameters.f79431p.size()) {
                    i7 = Integer.MAX_VALUE;
                    iM72612C = 0;
                    break;
                } else {
                    iM72612C = DefaultTrackSelector.m72612C(this.f79349f, (String) parameters.f79431p.get(i7), false);
                    if (iM72612C > 0) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.f79255m = i7;
            this.f79254l = iM72612C;
            this.f79256n = DefaultTrackSelector.m72615G(this.f79349f.f73590g, parameters.f79432q);
            Format format = this.f79349f;
            int i8 = format.f73590g;
            this.f79257o = i8 == 0 || (i8 & 1) != 0;
            this.f79260r = (format.f73589f & 1) != 0;
            int i9 = format.f73576A;
            this.f79261s = i9;
            this.f79262t = format.f73577B;
            int i10 = format.f73593j;
            this.f79263u = i10;
            this.f79250h = (i10 == -1 || i10 <= parameters.f79434s) && (i9 == -1 || i9 <= parameters.f79433r) && predicate.apply(format);
            String[] strArrM74022e0 = Util.m74022e0();
            int i11 = 0;
            while (true) {
                if (i11 >= strArrM74022e0.length) {
                    i11 = Integer.MAX_VALUE;
                    iM72612C2 = 0;
                    break;
                } else {
                    iM72612C2 = DefaultTrackSelector.m72612C(this.f79349f, strArrM74022e0[i11], false);
                    if (iM72612C2 > 0) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f79258p = i11;
            this.f79259q = iM72612C2;
            for (int i12 = 0; i12 < parameters.f79435t.size(); i12++) {
                String str = this.f79349f.f73597n;
                if (str != null && str.equals(parameters.f79435t.get(i12))) {
                    i6 = i12;
                    break;
                }
            }
            this.f79264v = i6;
            this.f79265w = AbstractC10020r1.m70607f(i5) == 128;
            this.f79266x = AbstractC10020r1.m70609h(i5) == 64;
            this.f79249g = m72657g(i5, z2);
        }

        /* JADX INFO: renamed from: c */
        public static int m72655c(List list, List list2) {
            return ((AudioTrackInfo) Collections.max(list)).compareTo((AudioTrackInfo) Collections.max(list2));
        }

        /* JADX INFO: renamed from: e */
        public static ImmutableList m72656e(int i3, TrackGroup trackGroup, Parameters parameters, int[] iArr, boolean z2, Predicate predicate) {
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            for (int i4 = 0; i4 < trackGroup.f77296b; i4++) {
                builderM80202o.mo80186a(new AudioTrackInfo(i3, trackGroup, i4, parameters, iArr[i4], z2, predicate));
            }
            return builderM80202o.m80218m();
        }

        /* JADX INFO: renamed from: g */
        private int m72657g(int i3, boolean z2) {
            if (!DefaultTrackSelector.m72619K(i3, this.f79252j.f79300p0)) {
                return 0;
            }
            if (!this.f79250h && !this.f79252j.f79294j0) {
                return 0;
            }
            if (DefaultTrackSelector.m72619K(i3, false) && this.f79250h && this.f79349f.f73593j != -1) {
                Parameters parameters = this.f79252j;
                if (!parameters.f79441z && !parameters.f79440y && (parameters.f79302r0 || !z2)) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: a */
        public int mo72658a() {
            return this.f79249g;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(AudioTrackInfo audioTrackInfo) {
            Ordering orderingMo79730m = (this.f79250h && this.f79253k) ? DefaultTrackSelector.f79240k : DefaultTrackSelector.f79240k.mo79730m();
            ComparisonChain comparisonChainMo79908g = ComparisonChain.m79904k().mo79909h(this.f79253k, audioTrackInfo.f79253k).mo79908g(Integer.valueOf(this.f79255m), Integer.valueOf(audioTrackInfo.f79255m), Ordering.m80903f().mo79730m()).mo79905d(this.f79254l, audioTrackInfo.f79254l).mo79905d(this.f79256n, audioTrackInfo.f79256n).mo79909h(this.f79260r, audioTrackInfo.f79260r).mo79909h(this.f79257o, audioTrackInfo.f79257o).mo79908g(Integer.valueOf(this.f79258p), Integer.valueOf(audioTrackInfo.f79258p), Ordering.m80903f().mo79730m()).mo79905d(this.f79259q, audioTrackInfo.f79259q).mo79909h(this.f79250h, audioTrackInfo.f79250h).mo79908g(Integer.valueOf(this.f79264v), Integer.valueOf(audioTrackInfo.f79264v), Ordering.m80903f().mo79730m()).mo79908g(Integer.valueOf(this.f79263u), Integer.valueOf(audioTrackInfo.f79263u), this.f79252j.f79440y ? DefaultTrackSelector.f79240k.mo79730m() : DefaultTrackSelector.f79241l).mo79909h(this.f79265w, audioTrackInfo.f79265w).mo79909h(this.f79266x, audioTrackInfo.f79266x).mo79908g(Integer.valueOf(this.f79261s), Integer.valueOf(audioTrackInfo.f79261s), orderingMo79730m).mo79908g(Integer.valueOf(this.f79262t), Integer.valueOf(audioTrackInfo.f79262t), orderingMo79730m);
            Integer numValueOf = Integer.valueOf(this.f79263u);
            Integer numValueOf2 = Integer.valueOf(audioTrackInfo.f79263u);
            if (!Util.m74015c(this.f79251i, audioTrackInfo.f79251i)) {
                orderingMo79730m = DefaultTrackSelector.f79241l;
            }
            return comparisonChainMo79908g.mo79908g(numValueOf, numValueOf2, orderingMo79730m).mo79911j();
        }

        @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public boolean mo72659b(AudioTrackInfo audioTrackInfo) {
            int i3;
            String str;
            int i4;
            Parameters parameters = this.f79252j;
            if ((parameters.f79297m0 || ((i4 = this.f79349f.f73576A) != -1 && i4 == audioTrackInfo.f79349f.f73576A)) && (parameters.f79295k0 || ((str = this.f79349f.f73597n) != null && TextUtils.equals(str, audioTrackInfo.f79349f.f73597n)))) {
                Parameters parameters2 = this.f79252j;
                if ((parameters2.f79296l0 || ((i3 = this.f79349f.f73577B) != -1 && i3 == audioTrackInfo.f79349f.f73577B)) && (parameters2.f79298n0 || (this.f79265w == audioTrackInfo.f79265w && this.f79266x == audioTrackInfo.f79266x))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class OtherTrackScore implements Comparable<OtherTrackScore> {

        /* JADX INFO: renamed from: b */
        private final boolean f79267b;

        /* JADX INFO: renamed from: c */
        private final boolean f79268c;

        public OtherTrackScore(Format format, int i3) {
            this.f79267b = (format.f73589f & 1) != 0;
            this.f79268c = DefaultTrackSelector.m72619K(i3, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(OtherTrackScore otherTrackScore) {
            return ComparisonChain.m79904k().mo79909h(this.f79268c, otherTrackScore.f79268c).mo79909h(this.f79267b, otherTrackScore.f79267b).mo79911j();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Parameters extends TrackSelectionParameters implements Bundleable {

        /* JADX INFO: renamed from: A0 */
        private static final String f79269A0;

        /* JADX INFO: renamed from: B0 */
        private static final String f79270B0;

        /* JADX INFO: renamed from: C0 */
        private static final String f79271C0;

        /* JADX INFO: renamed from: D0 */
        private static final String f79272D0;

        /* JADX INFO: renamed from: E0 */
        private static final String f79273E0;

        /* JADX INFO: renamed from: F0 */
        private static final String f79274F0;

        /* JADX INFO: renamed from: G0 */
        private static final String f79275G0;

        /* JADX INFO: renamed from: H0 */
        private static final String f79276H0;

        /* JADX INFO: renamed from: I0 */
        private static final String f79277I0;

        /* JADX INFO: renamed from: J0 */
        private static final String f79278J0;

        /* JADX INFO: renamed from: K0 */
        private static final String f79279K0;

        /* JADX INFO: renamed from: L0 */
        private static final String f79280L0;

        /* JADX INFO: renamed from: M0 */
        private static final String f79281M0;

        /* JADX INFO: renamed from: N0 */
        private static final String f79282N0;

        /* JADX INFO: renamed from: O0 */
        private static final String f79283O0;

        /* JADX INFO: renamed from: P0 */
        public static final Bundleable.Creator f79284P0;

        /* JADX INFO: renamed from: v0 */
        public static final Parameters f79285v0;

        /* JADX INFO: renamed from: w0 */
        public static final Parameters f79286w0;

        /* JADX INFO: renamed from: x0 */
        private static final String f79287x0;

        /* JADX INFO: renamed from: y0 */
        private static final String f79288y0;

        /* JADX INFO: renamed from: z0 */
        private static final String f79289z0;

        /* JADX INFO: renamed from: f0 */
        public final boolean f79290f0;

        /* JADX INFO: renamed from: g0 */
        public final boolean f79291g0;

        /* JADX INFO: renamed from: h0 */
        public final boolean f79292h0;

        /* JADX INFO: renamed from: i0 */
        public final boolean f79293i0;

        /* JADX INFO: renamed from: j0 */
        public final boolean f79294j0;

        /* JADX INFO: renamed from: k0 */
        public final boolean f79295k0;

        /* JADX INFO: renamed from: l0 */
        public final boolean f79296l0;

        /* JADX INFO: renamed from: m0 */
        public final boolean f79297m0;

        /* JADX INFO: renamed from: n0 */
        public final boolean f79298n0;

        /* JADX INFO: renamed from: o0 */
        public final boolean f79299o0;

        /* JADX INFO: renamed from: p0 */
        public final boolean f79300p0;

        /* JADX INFO: renamed from: q0 */
        public final boolean f79301q0;

        /* JADX INFO: renamed from: r0 */
        public final boolean f79302r0;

        /* JADX INFO: renamed from: s0 */
        public final boolean f79303s0;

        /* JADX INFO: renamed from: t0 */
        private final SparseArray f79304t0;

        /* JADX INFO: renamed from: u0 */
        private final SparseBooleanArray f79305u0;

        /* JADX INFO: loaded from: classes14.dex */
        public static final class Builder extends TrackSelectionParameters.Builder {

            /* JADX INFO: renamed from: A */
            private boolean f79306A;

            /* JADX INFO: renamed from: B */
            private boolean f79307B;

            /* JADX INFO: renamed from: C */
            private boolean f79308C;

            /* JADX INFO: renamed from: D */
            private boolean f79309D;

            /* JADX INFO: renamed from: E */
            private boolean f79310E;

            /* JADX INFO: renamed from: F */
            private boolean f79311F;

            /* JADX INFO: renamed from: G */
            private boolean f79312G;

            /* JADX INFO: renamed from: H */
            private boolean f79313H;

            /* JADX INFO: renamed from: I */
            private boolean f79314I;

            /* JADX INFO: renamed from: J */
            private boolean f79315J;

            /* JADX INFO: renamed from: K */
            private boolean f79316K;

            /* JADX INFO: renamed from: L */
            private boolean f79317L;

            /* JADX INFO: renamed from: M */
            private boolean f79318M;

            /* JADX INFO: renamed from: N */
            private boolean f79319N;

            /* JADX INFO: renamed from: O */
            private final SparseArray f79320O;

            /* JADX INFO: renamed from: P */
            private final SparseBooleanArray f79321P;

            public Builder() {
                this.f79320O = new SparseArray();
                this.f79321P = new SparseBooleanArray();
                m72712c0();
            }

            private Builder(Bundle bundle) {
                super(bundle);
                m72712c0();
                Parameters parameters = Parameters.f79285v0;
                m72735r0(bundle.getBoolean(Parameters.f79287x0, parameters.f79290f0));
                m72730m0(bundle.getBoolean(Parameters.f79288y0, parameters.f79291g0));
                m72731n0(bundle.getBoolean(Parameters.f79289z0, parameters.f79292h0));
                m72729l0(bundle.getBoolean(Parameters.f79280L0, parameters.f79293i0));
                m72733p0(bundle.getBoolean(Parameters.f79269A0, parameters.f79294j0));
                m72725h0(bundle.getBoolean(Parameters.f79270B0, parameters.f79295k0));
                m72726i0(bundle.getBoolean(Parameters.f79271C0, parameters.f79296l0));
                m72723f0(bundle.getBoolean(Parameters.f79272D0, parameters.f79297m0));
                m72724g0(bundle.getBoolean(Parameters.f79281M0, parameters.f79298n0));
                m72732o0(bundle.getBoolean(Parameters.f79282N0, parameters.f79299o0));
                m72734q0(bundle.getBoolean(Parameters.f79273E0, parameters.f79300p0));
                m72741y0(bundle.getBoolean(Parameters.f79274F0, parameters.f79301q0));
                m72728k0(bundle.getBoolean(Parameters.f79275G0, parameters.f79302r0));
                m72727j0(bundle.getBoolean(Parameters.f79283O0, parameters.f79303s0));
                this.f79320O = new SparseArray();
                m72714w0(bundle);
                this.f79321P = m72713d0(bundle.getIntArray(Parameters.f79279K0));
            }

            private Builder(Parameters parameters) {
                super(parameters);
                this.f79306A = parameters.f79290f0;
                this.f79307B = parameters.f79291g0;
                this.f79308C = parameters.f79292h0;
                this.f79309D = parameters.f79293i0;
                this.f79310E = parameters.f79294j0;
                this.f79311F = parameters.f79295k0;
                this.f79312G = parameters.f79296l0;
                this.f79313H = parameters.f79297m0;
                this.f79314I = parameters.f79298n0;
                this.f79315J = parameters.f79299o0;
                this.f79316K = parameters.f79300p0;
                this.f79317L = parameters.f79301q0;
                this.f79318M = parameters.f79302r0;
                this.f79319N = parameters.f79303s0;
                this.f79320O = m72711b0(parameters.f79304t0);
                this.f79321P = parameters.f79305u0.clone();
            }

            /* JADX INFO: renamed from: b0 */
            private static SparseArray m72711b0(SparseArray sparseArray) {
                SparseArray sparseArray2 = new SparseArray();
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    sparseArray2.put(sparseArray.keyAt(i3), new HashMap((Map) sparseArray.valueAt(i3)));
                }
                return sparseArray2;
            }

            /* JADX INFO: renamed from: c0 */
            private void m72712c0() {
                this.f79306A = true;
                this.f79307B = false;
                this.f79308C = true;
                this.f79309D = false;
                this.f79310E = true;
                this.f79311F = false;
                this.f79312G = false;
                this.f79313H = false;
                this.f79314I = false;
                this.f79315J = true;
                this.f79316K = true;
                this.f79317L = false;
                this.f79318M = true;
                this.f79319N = false;
            }

            /* JADX INFO: renamed from: d0 */
            private SparseBooleanArray m72713d0(int[] iArr) {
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
            /* JADX INFO: renamed from: w0 */
            private void m72714w0(Bundle bundle) {
                int[] intArray = bundle.getIntArray(Parameters.f79276H0);
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(Parameters.f79277I0);
                ImmutableList immutableListM80208z = parcelableArrayList == null ? ImmutableList.m80208z() : BundleableUtil.m73605d(TrackGroupArray.f77303h, parcelableArrayList);
                SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(Parameters.f79278J0);
                SparseArray sparseArray = sparseParcelableArray == null ? new SparseArray() : BundleableUtil.m73606e(SelectionOverride.f79326j, sparseParcelableArray);
                if (intArray == null || intArray.length != immutableListM80208z.size()) {
                    return;
                }
                for (int i3 = 0; i3 < intArray.length; i3++) {
                    m72739v0(intArray[i3], (TrackGroupArray) immutableListM80208z.get(i3), (SelectionOverride) sparseArray.get(i3));
                }
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public Parameters mo72715A() {
                return new Parameters(this);
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
            /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
            public Builder mo72716B(int i3) {
                super.mo72716B(i3);
                return this;
            }

            /* JADX INFO: renamed from: e0 */
            protected Builder m72722e0(TrackSelectionParameters trackSelectionParameters) {
                super.m72840E(trackSelectionParameters);
                return this;
            }

            /* JADX INFO: renamed from: f0 */
            public Builder m72723f0(boolean z2) {
                this.f79313H = z2;
                return this;
            }

            /* JADX INFO: renamed from: g0 */
            public Builder m72724g0(boolean z2) {
                this.f79314I = z2;
                return this;
            }

            /* JADX INFO: renamed from: h0 */
            public Builder m72725h0(boolean z2) {
                this.f79311F = z2;
                return this;
            }

            /* JADX INFO: renamed from: i0 */
            public Builder m72726i0(boolean z2) {
                this.f79312G = z2;
                return this;
            }

            /* JADX INFO: renamed from: j0 */
            public Builder m72727j0(boolean z2) {
                this.f79319N = z2;
                return this;
            }

            /* JADX INFO: renamed from: k0 */
            public Builder m72728k0(boolean z2) {
                this.f79318M = z2;
                return this;
            }

            /* JADX INFO: renamed from: l0 */
            public Builder m72729l0(boolean z2) {
                this.f79309D = z2;
                return this;
            }

            /* JADX INFO: renamed from: m0 */
            public Builder m72730m0(boolean z2) {
                this.f79307B = z2;
                return this;
            }

            /* JADX INFO: renamed from: n0 */
            public Builder m72731n0(boolean z2) {
                this.f79308C = z2;
                return this;
            }

            /* JADX INFO: renamed from: o0 */
            public Builder m72732o0(boolean z2) {
                this.f79315J = z2;
                return this;
            }

            /* JADX INFO: renamed from: p0 */
            public Builder m72733p0(boolean z2) {
                this.f79310E = z2;
                return this;
            }

            /* JADX INFO: renamed from: q0 */
            public Builder m72734q0(boolean z2) {
                this.f79316K = z2;
                return this;
            }

            /* JADX INFO: renamed from: r0 */
            public Builder m72735r0(boolean z2) {
                this.f79306A = z2;
                return this;
            }

            /* JADX INFO: renamed from: s0 */
            public Builder m72736s0(boolean z2) {
                super.m72841F(z2);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public Builder mo72717G(int i3) {
                super.mo72717G(i3);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
            /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
            public Builder mo72718H(TrackSelectionOverride trackSelectionOverride) {
                super.mo72718H(trackSelectionOverride);
                return this;
            }

            /* JADX INFO: renamed from: v0 */
            public Builder m72739v0(int i3, TrackGroupArray trackGroupArray, SelectionOverride selectionOverride) {
                Map map = (Map) this.f79320O.get(i3);
                if (map == null) {
                    map = new HashMap();
                    this.f79320O.put(i3, map);
                }
                if (map.containsKey(trackGroupArray) && Util.m74015c(map.get(trackGroupArray), selectionOverride)) {
                    return this;
                }
                map.put(trackGroupArray, selectionOverride);
                return this;
            }

            @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
            /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
            public Builder mo72719I(int i3, boolean z2) {
                super.mo72719I(i3, z2);
                return this;
            }

            /* JADX INFO: renamed from: y0 */
            public Builder m72741y0(boolean z2) {
                this.f79317L = z2;
                return this;
            }
        }

        static {
            Parameters parametersMo72715A = new Builder().mo72715A();
            f79285v0 = parametersMo72715A;
            f79286w0 = parametersMo72715A;
            f79287x0 = Util.m74051q0(1000);
            f79288y0 = Util.m74051q0(1001);
            f79289z0 = Util.m74051q0(1002);
            f79269A0 = Util.m74051q0(1003);
            f79270B0 = Util.m74051q0(1004);
            f79271C0 = Util.m74051q0(1005);
            f79272D0 = Util.m74051q0(1006);
            f79273E0 = Util.m74051q0(1007);
            f79274F0 = Util.m74051q0(1008);
            f79275G0 = Util.m74051q0(1009);
            f79276H0 = Util.m74051q0(1010);
            f79277I0 = Util.m74051q0(1011);
            f79278J0 = Util.m74051q0(1012);
            f79279K0 = Util.m74051q0(C14244x8.f104564i);
            f79280L0 = Util.m74051q0(C14244x8.f104565j);
            f79281M0 = Util.m74051q0(1015);
            f79282N0 = Util.m74051q0(C14244x8.f104567l);
            f79283O0 = Util.m74051q0(1017);
            f79284P0 = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.trackselection.k
                @Override // com.google.android.exoplayer2.Bundleable.Creator
                public final Bundleable fromBundle(Bundle bundle) {
                    return DefaultTrackSelector.Parameters.m72670N(bundle);
                }
            };
        }

        private Parameters(Builder builder) {
            super(builder);
            this.f79290f0 = builder.f79306A;
            this.f79291g0 = builder.f79307B;
            this.f79292h0 = builder.f79308C;
            this.f79293i0 = builder.f79309D;
            this.f79294j0 = builder.f79310E;
            this.f79295k0 = builder.f79311F;
            this.f79296l0 = builder.f79312G;
            this.f79297m0 = builder.f79313H;
            this.f79298n0 = builder.f79314I;
            this.f79299o0 = builder.f79315J;
            this.f79300p0 = builder.f79316K;
            this.f79301q0 = builder.f79317L;
            this.f79302r0 = builder.f79318M;
            this.f79303s0 = builder.f79319N;
            this.f79304t0 = builder.f79320O;
            this.f79305u0 = builder.f79321P;
        }

        /* JADX INFO: renamed from: F */
        private static boolean m72666F(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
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

        /* JADX INFO: renamed from: G */
        private static boolean m72667G(SparseArray sparseArray, SparseArray sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i3));
                if (iIndexOfKey < 0 || !m72668H((Map) sparseArray.valueAt(i3), (Map) sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: H */
        private static boolean m72668H(Map map, Map map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                TrackGroupArray trackGroupArray = (TrackGroupArray) entry.getKey();
                if (!map2.containsKey(trackGroupArray) || !Util.m74015c(entry.getValue(), map2.get(trackGroupArray))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: J */
        private static int[] m72669J(SparseBooleanArray sparseBooleanArray) {
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i3 = 0; i3 < sparseBooleanArray.size(); i3++) {
                iArr[i3] = sparseBooleanArray.keyAt(i3);
            }
            return iArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: N */
        public static /* synthetic */ Parameters m72670N(Bundle bundle) {
            return new Builder(bundle).mo72715A();
        }

        /* JADX INFO: renamed from: O */
        private static void m72671O(Bundle bundle, SparseArray sparseArray) {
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
                bundle.putIntArray(f79276H0, Ints.m81720n(arrayList));
                bundle.putParcelableArrayList(f79277I0, BundleableUtil.m73610i(arrayList2));
                bundle.putSparseParcelableArray(f79278J0, BundleableUtil.m73611j(sparseArray2));
            }
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public Builder mo72690A() {
            return new Builder();
        }

        /* JADX INFO: renamed from: K */
        public boolean m72692K(int i3) {
            return this.f79305u0.get(i3);
        }

        /* JADX INFO: renamed from: L */
        public SelectionOverride m72693L(int i3, TrackGroupArray trackGroupArray) {
            Map map = (Map) this.f79304t0.get(i3);
            if (map != null) {
                return (SelectionOverride) map.get(trackGroupArray);
            }
            return null;
        }

        /* JADX INFO: renamed from: M */
        public boolean m72694M(int i3, TrackGroupArray trackGroupArray) {
            Map map = (Map) this.f79304t0.get(i3);
            return map != null && map.containsKey(trackGroupArray);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Parameters.class != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            return super.equals(parameters) && this.f79290f0 == parameters.f79290f0 && this.f79291g0 == parameters.f79291g0 && this.f79292h0 == parameters.f79292h0 && this.f79293i0 == parameters.f79293i0 && this.f79294j0 == parameters.f79294j0 && this.f79295k0 == parameters.f79295k0 && this.f79296l0 == parameters.f79296l0 && this.f79297m0 == parameters.f79297m0 && this.f79298n0 == parameters.f79298n0 && this.f79299o0 == parameters.f79299o0 && this.f79300p0 == parameters.f79300p0 && this.f79301q0 == parameters.f79301q0 && this.f79302r0 == parameters.f79302r0 && this.f79303s0 == parameters.f79303s0 && m72666F(this.f79305u0, parameters.f79305u0) && m72667G(this.f79304t0, parameters.f79304t0);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public int hashCode() {
            return ((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f79290f0 ? 1 : 0)) * 31) + (this.f79291g0 ? 1 : 0)) * 31) + (this.f79292h0 ? 1 : 0)) * 31) + (this.f79293i0 ? 1 : 0)) * 31) + (this.f79294j0 ? 1 : 0)) * 31) + (this.f79295k0 ? 1 : 0)) * 31) + (this.f79296l0 ? 1 : 0)) * 31) + (this.f79297m0 ? 1 : 0)) * 31) + (this.f79298n0 ? 1 : 0)) * 31) + (this.f79299o0 ? 1 : 0)) * 31) + (this.f79300p0 ? 1 : 0)) * 31) + (this.f79301q0 ? 1 : 0)) * 31) + (this.f79302r0 ? 1 : 0)) * 31) + (this.f79303s0 ? 1 : 0);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters, com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = super.toBundle();
            bundle.putBoolean(f79287x0, this.f79290f0);
            bundle.putBoolean(f79288y0, this.f79291g0);
            bundle.putBoolean(f79289z0, this.f79292h0);
            bundle.putBoolean(f79280L0, this.f79293i0);
            bundle.putBoolean(f79269A0, this.f79294j0);
            bundle.putBoolean(f79270B0, this.f79295k0);
            bundle.putBoolean(f79271C0, this.f79296l0);
            bundle.putBoolean(f79272D0, this.f79297m0);
            bundle.putBoolean(f79281M0, this.f79298n0);
            bundle.putBoolean(f79282N0, this.f79299o0);
            bundle.putBoolean(f79273E0, this.f79300p0);
            bundle.putBoolean(f79274F0, this.f79301q0);
            bundle.putBoolean(f79275G0, this.f79302r0);
            bundle.putBoolean(f79283O0, this.f79303s0);
            m72671O(bundle, this.f79304t0);
            bundle.putIntArray(f79279K0, m72669J(this.f79305u0));
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Deprecated
    public static final class ParametersBuilder extends TrackSelectionParameters.Builder {

        /* JADX INFO: renamed from: A */
        private final Parameters.Builder f79322A;

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Parameters mo72715A() {
            return this.f79322A.mo72715A();
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public ParametersBuilder mo72716B(int i3) {
            this.f79322A.mo72716B(i3);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public ParametersBuilder mo72717G(int i3) {
            this.f79322A.mo72717G(i3);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public ParametersBuilder mo72718H(TrackSelectionOverride trackSelectionOverride) {
            this.f79322A.mo72718H(trackSelectionOverride);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public ParametersBuilder mo72719I(int i3, boolean z2) {
            this.f79322A.mo72719I(i3, z2);
            return this;
        }
    }

    public static final class SelectionOverride implements Bundleable {

        /* JADX INFO: renamed from: g */
        private static final String f79323g = Util.m74051q0(0);

        /* JADX INFO: renamed from: h */
        private static final String f79324h = Util.m74051q0(1);

        /* JADX INFO: renamed from: i */
        private static final String f79325i = Util.m74051q0(2);

        /* JADX INFO: renamed from: j */
        public static final Bundleable.Creator f79326j = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.trackselection.l
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return DefaultTrackSelector.SelectionOverride.m72748b(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final int f79327b;

        /* JADX INFO: renamed from: c */
        public final int[] f79328c;

        /* JADX INFO: renamed from: d */
        public final int f79329d;

        /* JADX INFO: renamed from: f */
        public final int f79330f;

        public SelectionOverride(int i3, int[] iArr, int i4) {
            this.f79327b = i3;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f79328c = iArrCopyOf;
            this.f79329d = iArr.length;
            this.f79330f = i4;
            Arrays.sort(iArrCopyOf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ SelectionOverride m72748b(Bundle bundle) {
            int i3 = bundle.getInt(f79323g, -1);
            int[] intArray = bundle.getIntArray(f79324h);
            int i4 = bundle.getInt(f79325i, -1);
            Assertions.m73582a(i3 >= 0 && i4 >= 0);
            Assertions.m73586e(intArray);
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
            return this.f79327b == selectionOverride.f79327b && Arrays.equals(this.f79328c, selectionOverride.f79328c) && this.f79330f == selectionOverride.f79330f;
        }

        public int hashCode() {
            return (((this.f79327b * 31) + Arrays.hashCode(this.f79328c)) * 31) + this.f79330f;
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(f79323g, this.f79327b);
            bundle.putIntArray(f79324h, this.f79328c);
            bundle.putInt(f79325i, this.f79330f);
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    private static class SpatializerWrapperV32 {

        /* JADX INFO: renamed from: a */
        private final Spatializer f79331a;

        /* JADX INFO: renamed from: b */
        private final boolean f79332b;

        /* JADX INFO: renamed from: c */
        private Handler f79333c;

        /* JADX INFO: renamed from: d */
        private Spatializer.OnSpatializerStateChangedListener f79334d;

        /* JADX INFO: renamed from: a */
        public boolean m72749a(AudioAttributes audioAttributes, Format format) {
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(Util.m73969G((MimeTypes.AUDIO_E_AC3_JOC.equals(format.f73597n) && format.f73576A == 16) ? 12 : format.f73576A));
            int i3 = format.f73577B;
            if (i3 != -1) {
                channelMask.setSampleRate(i3);
            }
            return this.f79331a.canBeSpatialized(audioAttributes.m68667b().f74614a, channelMask.build());
        }

        /* JADX INFO: renamed from: b */
        public void m72750b(final DefaultTrackSelector defaultTrackSelector, Looper looper) {
            if (this.f79334d == null && this.f79333c == null) {
                this.f79334d = new Spatializer.OnSpatializerStateChangedListener() { // from class: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SpatializerWrapperV32.1
                    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
                    public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z2) {
                        defaultTrackSelector.m72626R();
                    }

                    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
                    public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z2) {
                        defaultTrackSelector.m72626R();
                    }
                };
                Handler handler = new Handler(looper);
                this.f79333c = handler;
                Spatializer spatializer = this.f79331a;
                Objects.requireNonNull(handler);
                spatializer.addOnSpatializerStateChangedListener(new ExecutorC2760x0(handler), this.f79334d);
            }
        }

        /* JADX INFO: renamed from: c */
        public boolean m72751c() {
            return this.f79331a.isAvailable();
        }

        /* JADX INFO: renamed from: d */
        public boolean m72752d() {
            return this.f79331a.isEnabled();
        }

        /* JADX INFO: renamed from: e */
        public boolean m72753e() {
            return this.f79332b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    static final class TextTrackInfo extends TrackInfo<TextTrackInfo> implements Comparable<TextTrackInfo> {

        /* JADX INFO: renamed from: g */
        private final int f79337g;

        /* JADX INFO: renamed from: h */
        private final boolean f79338h;

        /* JADX INFO: renamed from: i */
        private final boolean f79339i;

        /* JADX INFO: renamed from: j */
        private final boolean f79340j;

        /* JADX INFO: renamed from: k */
        private final int f79341k;

        /* JADX INFO: renamed from: l */
        private final int f79342l;

        /* JADX INFO: renamed from: m */
        private final int f79343m;

        /* JADX INFO: renamed from: n */
        private final int f79344n;

        /* JADX INFO: renamed from: o */
        private final boolean f79345o;

        /* JADX WARN: Multi-variable type inference failed */
        public TextTrackInfo(int i3, TrackGroup trackGroup, int i4, Parameters parameters, int i5, String str) {
            int iM72612C;
            super(i3, trackGroup, i4);
            int i6 = 0;
            this.f79338h = DefaultTrackSelector.m72619K(i5, false);
            int i7 = this.f79349f.f73589f & (~parameters.f79438w);
            this.f79339i = (i7 & 1) != 0;
            this.f79340j = (i7 & 2) != 0;
            ImmutableList immutableListM80194A = parameters.f79436u.isEmpty() ? ImmutableList.m80194A("") : parameters.f79436u;
            int i8 = 0;
            while (true) {
                if (i8 >= immutableListM80194A.size()) {
                    i8 = Integer.MAX_VALUE;
                    iM72612C = 0;
                    break;
                } else {
                    iM72612C = DefaultTrackSelector.m72612C(this.f79349f, (String) immutableListM80194A.get(i8), parameters.f79439x);
                    if (iM72612C > 0) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            this.f79341k = i8;
            this.f79342l = iM72612C;
            int iM72615G = DefaultTrackSelector.m72615G(this.f79349f.f73590g, parameters.f79437v);
            this.f79343m = iM72615G;
            this.f79345o = (this.f79349f.f73590g & 1088) != 0;
            int iM72612C2 = DefaultTrackSelector.m72612C(this.f79349f, str, DefaultTrackSelector.m72628T(str) == null);
            this.f79344n = iM72612C2;
            boolean z2 = iM72612C > 0 || (parameters.f79436u.isEmpty() && iM72615G > 0) || this.f79339i || (this.f79340j && iM72612C2 > 0);
            if (DefaultTrackSelector.m72619K(i5, parameters.f79300p0) && z2) {
                i6 = 1;
            }
            this.f79337g = i6;
        }

        /* JADX INFO: renamed from: c */
        public static int m72754c(List list, List list2) {
            return ((TextTrackInfo) list.get(0)).compareTo((TextTrackInfo) list2.get(0));
        }

        /* JADX INFO: renamed from: e */
        public static ImmutableList m72755e(int i3, TrackGroup trackGroup, Parameters parameters, int[] iArr, String str) {
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            for (int i4 = 0; i4 < trackGroup.f77296b; i4++) {
                builderM80202o.mo80186a(new TextTrackInfo(i3, trackGroup, i4, parameters, iArr[i4], str));
            }
            return builderM80202o.m80218m();
        }

        @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: a */
        public int mo72658a() {
            return this.f79337g;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(TextTrackInfo textTrackInfo) {
            ComparisonChain comparisonChainMo79905d = ComparisonChain.m79904k().mo79909h(this.f79338h, textTrackInfo.f79338h).mo79908g(Integer.valueOf(this.f79341k), Integer.valueOf(textTrackInfo.f79341k), Ordering.m80903f().mo79730m()).mo79905d(this.f79342l, textTrackInfo.f79342l).mo79905d(this.f79343m, textTrackInfo.f79343m).mo79909h(this.f79339i, textTrackInfo.f79339i).mo79908g(Boolean.valueOf(this.f79340j), Boolean.valueOf(textTrackInfo.f79340j), this.f79342l == 0 ? Ordering.m80903f() : Ordering.m80903f().mo79730m()).mo79905d(this.f79344n, textTrackInfo.f79344n);
            if (this.f79343m == 0) {
                comparisonChainMo79905d = comparisonChainMo79905d.mo79910i(this.f79345o, textTrackInfo.f79345o);
            }
            return comparisonChainMo79905d.mo79911j();
        }

        @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean mo72659b(TextTrackInfo textTrackInfo) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes14.dex */
    static abstract class TrackInfo<T extends TrackInfo<T>> {

        /* JADX INFO: renamed from: b */
        public final int f79346b;

        /* JADX INFO: renamed from: c */
        public final TrackGroup f79347c;

        /* JADX INFO: renamed from: d */
        public final int f79348d;

        /* JADX INFO: renamed from: f */
        public final Format f79349f;

        /* JADX INFO: loaded from: classes.dex */
        public interface Factory<T extends TrackInfo<T>> {
            /* JADX INFO: renamed from: a */
            List mo72758a(int i3, TrackGroup trackGroup, int[] iArr);
        }

        public TrackInfo(int i3, TrackGroup trackGroup, int i4) {
            this.f79346b = i3;
            this.f79347c = trackGroup;
            this.f79348d = i4;
            this.f79349f = trackGroup.m71032c(i4);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo72658a();

        /* JADX INFO: renamed from: b */
        public abstract boolean mo72659b(TrackInfo trackInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    static final class VideoTrackInfo extends TrackInfo<VideoTrackInfo> {

        /* JADX INFO: renamed from: g */
        private final boolean f79350g;

        /* JADX INFO: renamed from: h */
        private final Parameters f79351h;

        /* JADX INFO: renamed from: i */
        private final boolean f79352i;

        /* JADX INFO: renamed from: j */
        private final boolean f79353j;

        /* JADX INFO: renamed from: k */
        private final int f79354k;

        /* JADX INFO: renamed from: l */
        private final int f79355l;

        /* JADX INFO: renamed from: m */
        private final int f79356m;

        /* JADX INFO: renamed from: n */
        private final int f79357n;

        /* JADX INFO: renamed from: o */
        private final boolean f79358o;

        /* JADX INFO: renamed from: p */
        private final boolean f79359p;

        /* JADX INFO: renamed from: q */
        private final int f79360q;

        /* JADX INFO: renamed from: r */
        private final boolean f79361r;

        /* JADX INFO: renamed from: s */
        private final boolean f79362s;

        /* JADX INFO: renamed from: t */
        private final int f79363t;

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
            this.f79351h = parameters;
            int i13 = parameters.f79292h0 ? 24 : 16;
            this.f79359p = parameters.f79291g0 && (i6 & i13) != 0;
            if (!z2 || (((i10 = (format2 = this.f79349f).f73602s) != -1 && i10 > parameters.f79418b) || ((i11 = format2.f73603t) != -1 && i11 > parameters.f79419c))) {
                z3 = false;
            } else {
                float f3 = format2.f73604u;
                if ((f3 == -1.0f || f3 <= parameters.f79420d) && ((i12 = format2.f73593j) == -1 || i12 <= parameters.f79421f)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            this.f79350g = z3;
            if (!z2 || (((i7 = (format = this.f79349f).f73602s) != -1 && i7 < parameters.f79422g) || ((i8 = format.f73603t) != -1 && i8 < parameters.f79423h))) {
                z4 = false;
            } else {
                float f4 = format.f73604u;
                if ((f4 == -1.0f || f4 >= parameters.f79424i) && ((i9 = format.f73593j) == -1 || i9 >= parameters.f79425j)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            this.f79352i = z4;
            this.f79353j = DefaultTrackSelector.m72619K(i5, false);
            Format format3 = this.f79349f;
            this.f79354k = format3.f73593j;
            this.f79355l = format3.m67572f();
            this.f79357n = DefaultTrackSelector.m72615G(this.f79349f.f73590g, parameters.f79430o);
            int i14 = this.f79349f.f73590g;
            this.f79358o = i14 == 0 || (i14 & 1) != 0;
            int i15 = 0;
            while (true) {
                if (i15 >= parameters.f79429n.size()) {
                    i15 = Integer.MAX_VALUE;
                    break;
                }
                String str = this.f79349f.f73597n;
                if (str != null && str.equals(parameters.f79429n.get(i15))) {
                    break;
                } else {
                    i15++;
                }
            }
            this.f79356m = i15;
            this.f79361r = AbstractC10020r1.m70607f(i5) == 128;
            this.f79362s = AbstractC10020r1.m70609h(i5) == 64;
            this.f79363t = DefaultTrackSelector.m72616H(this.f79349f.f73597n);
            this.f79360q = m72765j(i5, i13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static int m72761e(VideoTrackInfo videoTrackInfo, VideoTrackInfo videoTrackInfo2) {
            ComparisonChain comparisonChainMo79909h = ComparisonChain.m79904k().mo79909h(videoTrackInfo.f79353j, videoTrackInfo2.f79353j).mo79905d(videoTrackInfo.f79357n, videoTrackInfo2.f79357n).mo79909h(videoTrackInfo.f79358o, videoTrackInfo2.f79358o).mo79909h(videoTrackInfo.f79350g, videoTrackInfo2.f79350g).mo79909h(videoTrackInfo.f79352i, videoTrackInfo2.f79352i).mo79908g(Integer.valueOf(videoTrackInfo.f79356m), Integer.valueOf(videoTrackInfo2.f79356m), Ordering.m80903f().mo79730m()).mo79909h(videoTrackInfo.f79361r, videoTrackInfo2.f79361r).mo79909h(videoTrackInfo.f79362s, videoTrackInfo2.f79362s);
            if (videoTrackInfo.f79361r && videoTrackInfo.f79362s) {
                comparisonChainMo79909h = comparisonChainMo79909h.mo79905d(videoTrackInfo.f79363t, videoTrackInfo2.f79363t);
            }
            return comparisonChainMo79909h.mo79911j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static int m72762g(VideoTrackInfo videoTrackInfo, VideoTrackInfo videoTrackInfo2) {
            Ordering orderingMo79730m = (videoTrackInfo.f79350g && videoTrackInfo.f79353j) ? DefaultTrackSelector.f79240k : DefaultTrackSelector.f79240k.mo79730m();
            return ComparisonChain.m79904k().mo79908g(Integer.valueOf(videoTrackInfo.f79354k), Integer.valueOf(videoTrackInfo2.f79354k), videoTrackInfo.f79351h.f79440y ? DefaultTrackSelector.f79240k.mo79730m() : DefaultTrackSelector.f79241l).mo79908g(Integer.valueOf(videoTrackInfo.f79355l), Integer.valueOf(videoTrackInfo2.f79355l), orderingMo79730m).mo79908g(Integer.valueOf(videoTrackInfo.f79354k), Integer.valueOf(videoTrackInfo2.f79354k), orderingMo79730m).mo79911j();
        }

        /* JADX INFO: renamed from: h */
        public static int m72763h(List list, List list2) {
            return ComparisonChain.m79904k().mo79908g((VideoTrackInfo) Collections.max(list, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.m
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m72761e((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), (VideoTrackInfo) Collections.max(list2, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.m
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m72761e((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), new Comparator() { // from class: com.google.android.exoplayer2.trackselection.m
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m72761e((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }).mo79905d(list.size(), list2.size()).mo79908g((VideoTrackInfo) Collections.max(list, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.n
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m72762g((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), (VideoTrackInfo) Collections.max(list2, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.n
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m72762g((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), new Comparator() { // from class: com.google.android.exoplayer2.trackselection.n
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.m72762g((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }).mo79911j();
        }

        /* JADX INFO: renamed from: i */
        public static ImmutableList m72764i(int i3, TrackGroup trackGroup, Parameters parameters, int[] iArr, int i4) {
            int iM72613D = DefaultTrackSelector.m72613D(trackGroup, parameters.f79426k, parameters.f79427l, parameters.f79428m);
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            for (int i5 = 0; i5 < trackGroup.f77296b; i5++) {
                int iM67572f = trackGroup.m71032c(i5).m67572f();
                builderM80202o.mo80186a(new VideoTrackInfo(i3, trackGroup, i5, parameters, iArr[i5], i4, iM72613D == Integer.MAX_VALUE || (iM67572f != -1 && iM67572f <= iM72613D)));
            }
            return builderM80202o.m80218m();
        }

        /* JADX INFO: renamed from: j */
        private int m72765j(int i3, int i4) {
            if ((this.f79349f.f73590g & Http2.INITIAL_MAX_FRAME_SIZE) != 0 || !DefaultTrackSelector.m72619K(i3, this.f79351h.f79300p0)) {
                return 0;
            }
            if (!this.f79350g && !this.f79351h.f79290f0) {
                return 0;
            }
            if (DefaultTrackSelector.m72619K(i3, false) && this.f79352i && this.f79350g && this.f79349f.f73593j != -1) {
                Parameters parameters = this.f79351h;
                if (!parameters.f79441z && !parameters.f79440y && (i3 & i4) != 0) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: a */
        public int mo72658a() {
            return this.f79360q;
        }

        @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TrackInfo
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean mo72659b(VideoTrackInfo videoTrackInfo) {
            return (this.f79359p || Util.m74015c(this.f79349f.f73597n, videoTrackInfo.f79349f.f73597n)) && (this.f79351h.f79293i0 || (this.f79361r == videoTrackInfo.f79361r && this.f79362s == videoTrackInfo.f79362s));
        }
    }

    /* JADX INFO: renamed from: A */
    private static void m72610A(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, TrackSelectionParameters trackSelectionParameters, ExoTrackSelection.Definition[] definitionArr) {
        int iM72775d = mappedTrackInfo.m72775d();
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < iM72775d; i3++) {
            m72611B(mappedTrackInfo.m72777f(i3), trackSelectionParameters, map);
        }
        m72611B(mappedTrackInfo.m72779h(), trackSelectionParameters, map);
        for (int i4 = 0; i4 < iM72775d; i4++) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) map.get(Integer.valueOf(mappedTrackInfo.m72776e(i4)));
            if (trackSelectionOverride != null) {
                definitionArr[i4] = (trackSelectionOverride.f79386c.isEmpty() || mappedTrackInfo.m72777f(i4).m71038c(trackSelectionOverride.f79385b) == -1) ? null : new ExoTrackSelection.Definition(trackSelectionOverride.f79385b, Ints.m81720n(trackSelectionOverride.f79386c));
            }
        }
    }

    /* JADX INFO: renamed from: B */
    private static void m72611B(TrackGroupArray trackGroupArray, TrackSelectionParameters trackSelectionParameters, Map map) {
        TrackSelectionOverride trackSelectionOverride;
        for (int i3 = 0; i3 < trackGroupArray.f77304b; i3++) {
            TrackSelectionOverride trackSelectionOverride2 = (TrackSelectionOverride) trackSelectionParameters.f79416A.get(trackGroupArray.m71037b(i3));
            if (trackSelectionOverride2 != null && ((trackSelectionOverride = (TrackSelectionOverride) map.get(Integer.valueOf(trackSelectionOverride2.m72784b()))) == null || (trackSelectionOverride.f79386c.isEmpty() && !trackSelectionOverride2.f79386c.isEmpty()))) {
                map.put(Integer.valueOf(trackSelectionOverride2.m72784b()), trackSelectionOverride2);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    protected static int m72612C(Format format, String str, boolean z2) {
        if (!TextUtils.isEmpty(str) && str.equals(format.f73588d)) {
            return 4;
        }
        String strM72628T = m72628T(str);
        String strM72628T2 = m72628T(format.f73588d);
        if (strM72628T2 == null || strM72628T == null) {
            return (z2 && strM72628T2 == null) ? 1 : 0;
        }
        if (strM72628T2.startsWith(strM72628T) || strM72628T.startsWith(strM72628T2)) {
            return 3;
        }
        return Util.m74000V0(strM72628T2, "-")[0].equals(Util.m74000V0(strM72628T, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static int m72613D(TrackGroup trackGroup, int i3, int i4, boolean z2) {
        int i5;
        int i6 = Integer.MAX_VALUE;
        if (i3 != Integer.MAX_VALUE && i4 != Integer.MAX_VALUE) {
            for (int i7 = 0; i7 < trackGroup.f77296b; i7++) {
                Format formatM71032c = trackGroup.m71032c(i7);
                int i8 = formatM71032c.f73602s;
                if (i8 > 0 && (i5 = formatM71032c.f73603t) > 0) {
                    Point pointM72614E = m72614E(z2, i3, i4, i8, i5);
                    int i9 = formatM71032c.f73602s;
                    int i10 = formatM71032c.f73603t;
                    int i11 = i9 * i10;
                    if (i9 >= ((int) (pointM72614E.x * 0.98f)) && i10 >= ((int) (pointM72614E.y * 0.98f)) && i11 < i6) {
                        i6 = i11;
                    }
                }
            }
        }
        return i6;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    /* JADX INFO: renamed from: E */
    private static Point m72614E(boolean z2, int i3, int i4, int i5, int i6) {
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
        return i7 >= i8 ? new Point(i4, Util.m74040l(i8, i5)) : new Point(Util.m74040l(i7, i6), i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static int m72615G(int i3, int i4) {
        if (i3 == 0 || i3 != i4) {
            return Integer.bitCount(i3 & i4);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static int m72616H(String str) {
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
    /* JADX INFO: renamed from: I */
    public boolean m72617I(Format format) {
        boolean z2;
        SpatializerWrapperV32 spatializerWrapperV32;
        SpatializerWrapperV32 spatializerWrapperV33;
        synchronized (this.f79242d) {
            try {
                if (this.f79246h.f79299o0 && !this.f79245g && format.f73576A > 2 && (!m72618J(format) || (Util.f80617a >= 32 && (spatializerWrapperV33 = this.f79247i) != null && spatializerWrapperV33.m72753e()))) {
                    z2 = Util.f80617a >= 32 && (spatializerWrapperV32 = this.f79247i) != null && spatializerWrapperV32.m72753e() && this.f79247i.m72751c() && this.f79247i.m72752d() && this.f79247i.m72749a(this.f79248j, format);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: J */
    private static boolean m72618J(Format format) {
        String str = format.f73597n;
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

    /* JADX INFO: renamed from: K */
    protected static boolean m72619K(int i3, boolean z2) {
        int iM70608g = AbstractC10020r1.m70608g(i3);
        return iM70608g == 4 || (z2 && iM70608g == 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public /* synthetic */ List m72620L(Parameters parameters, boolean z2, int i3, TrackGroup trackGroup, int[] iArr) {
        return AudioTrackInfo.m72656e(i3, trackGroup, parameters, iArr, z2, new Predicate() { // from class: com.google.android.exoplayer2.trackselection.j
            @Override // com.google.common.base.Predicate
            public final boolean apply(Object obj) {
                return this.f79482b.m72617I((Format) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static /* synthetic */ List m72621M(Parameters parameters, String str, int i3, TrackGroup trackGroup, int[] iArr) {
        return TextTrackInfo.m72755e(i3, trackGroup, parameters, iArr, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static /* synthetic */ List m72622N(Parameters parameters, int[] iArr, int i3, TrackGroup trackGroup, int[] iArr2) {
        return VideoTrackInfo.m72764i(i3, trackGroup, parameters, iArr2, iArr[i3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static /* synthetic */ int m72623O(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static /* synthetic */ int m72624P(Integer num, Integer num2) {
        return 0;
    }

    /* JADX INFO: renamed from: Q */
    private static void m72625Q(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, RendererConfiguration[] rendererConfigurationArr, ExoTrackSelection[] exoTrackSelectionArr) {
        boolean z2;
        boolean z3 = false;
        int i3 = 0;
        int i4 = -1;
        int i5 = -1;
        while (true) {
            if (i3 >= mappedTrackInfo.m72775d()) {
                z2 = true;
                break;
            }
            int iM72776e = mappedTrackInfo.m72776e(i3);
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
            if ((iM72776e == 1 || iM72776e == 2) && exoTrackSelection != null && m72629U(iArr[i3], mappedTrackInfo.m72777f(i3), exoTrackSelection)) {
                if (iM72776e == 1) {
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
        if (i5 != -1 && i4 != -1) {
            z3 = true;
        }
        if (z2 && z3) {
            RendererConfiguration rendererConfiguration = new RendererConfiguration(true);
            rendererConfigurationArr[i5] = rendererConfiguration;
            rendererConfigurationArr[i4] = rendererConfiguration;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m72626R() {
        boolean z2;
        SpatializerWrapperV32 spatializerWrapperV32;
        synchronized (this.f79242d) {
            try {
                z2 = this.f79246h.f79299o0 && !this.f79245g && Util.f80617a >= 32 && (spatializerWrapperV32 = this.f79247i) != null && spatializerWrapperV32.m72753e();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            m72848d();
        }
    }

    /* JADX INFO: renamed from: S */
    private void m72627S(Renderer renderer) {
        boolean z2;
        synchronized (this.f79242d) {
            z2 = this.f79246h.f79303s0;
        }
        if (z2) {
            m72849e(renderer);
        }
    }

    /* JADX INFO: renamed from: T */
    protected static String m72628T(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C16907C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: U */
    private static boolean m72629U(int[][] iArr, TrackGroupArray trackGroupArray, ExoTrackSelection exoTrackSelection) {
        if (exoTrackSelection == null) {
            return false;
        }
        int iM71038c = trackGroupArray.m71038c(exoTrackSelection.getTrackGroup());
        for (int i3 = 0; i3 < exoTrackSelection.length(); i3++) {
            if (AbstractC10020r1.m70610i(iArr[iM71038c][exoTrackSelection.getIndexInTrackGroup(i3)]) != 32) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Z */
    private Pair m72630Z(int i3, MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, TrackInfo.Factory factory, Comparator comparator) {
        int i4;
        RandomAccess randomAccessM80194A;
        ArrayList arrayList = new ArrayList();
        int iM72775d = mappedTrackInfo.m72775d();
        int i5 = 0;
        while (i5 < iM72775d) {
            if (i3 == mappedTrackInfo.m72776e(i5)) {
                TrackGroupArray trackGroupArrayM72777f = mappedTrackInfo.m72777f(i5);
                for (int i6 = 0; i6 < trackGroupArrayM72777f.f77304b; i6++) {
                    TrackGroup trackGroupM71037b = trackGroupArrayM72777f.m71037b(i6);
                    List listMo72758a = factory.mo72758a(i5, trackGroupM71037b, iArr[i5][i6]);
                    boolean[] zArr = new boolean[trackGroupM71037b.f77296b];
                    int i7 = 0;
                    while (i7 < trackGroupM71037b.f77296b) {
                        TrackInfo trackInfo = (TrackInfo) listMo72758a.get(i7);
                        int iMo72658a = trackInfo.mo72658a();
                        if (zArr[i7] || iMo72658a == 0) {
                            i4 = iM72775d;
                        } else {
                            if (iMo72658a == 1) {
                                randomAccessM80194A = ImmutableList.m80194A(trackInfo);
                                i4 = iM72775d;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(trackInfo);
                                int i8 = i7 + 1;
                                while (i8 < trackGroupM71037b.f77296b) {
                                    TrackInfo trackInfo2 = (TrackInfo) listMo72758a.get(i8);
                                    int i9 = iM72775d;
                                    if (trackInfo2.mo72658a() == 2 && trackInfo.mo72659b(trackInfo2)) {
                                        arrayList2.add(trackInfo2);
                                        zArr[i8] = true;
                                    }
                                    i8++;
                                    iM72775d = i9;
                                }
                                i4 = iM72775d;
                                randomAccessM80194A = arrayList2;
                            }
                            arrayList.add(randomAccessM80194A);
                        }
                        i7++;
                        iM72775d = i4;
                    }
                }
            }
            i5++;
            iM72775d = iM72775d;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((TrackInfo) list.get(i10)).f79348d;
        }
        TrackInfo trackInfo3 = (TrackInfo) list.get(0);
        return Pair.create(new ExoTrackSelection.Definition(trackInfo3.f79347c, iArr2), Integer.valueOf(trackInfo3.f79346b));
    }

    /* JADX INFO: renamed from: b0 */
    private void m72631b0(Parameters parameters) {
        boolean zEquals;
        Assertions.m73586e(parameters);
        synchronized (this.f79242d) {
            zEquals = this.f79246h.equals(parameters);
            this.f79246h = parameters;
        }
        if (zEquals) {
            return;
        }
        if (parameters.f79299o0 && this.f79243e == null) {
            Log.m73742i("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        m72848d();
    }

    /* JADX INFO: renamed from: z */
    private static void m72644z(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, Parameters parameters, ExoTrackSelection.Definition[] definitionArr) {
        int iM72775d = mappedTrackInfo.m72775d();
        for (int i3 = 0; i3 < iM72775d; i3++) {
            TrackGroupArray trackGroupArrayM72777f = mappedTrackInfo.m72777f(i3);
            if (parameters.m72694M(i3, trackGroupArrayM72777f)) {
                SelectionOverride selectionOverrideM72693L = parameters.m72693L(i3, trackGroupArrayM72777f);
                definitionArr[i3] = (selectionOverrideM72693L == null || selectionOverrideM72693L.f79328c.length == 0) ? null : new ExoTrackSelection.Definition(trackGroupArrayM72777f.m71037b(selectionOverrideM72693L.f79327b), selectionOverrideM72693L.f79328c, selectionOverrideM72693L.f79330f);
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public Parameters mo72651c() {
        Parameters parameters;
        synchronized (this.f79242d) {
            parameters = this.f79246h;
        }
        return parameters;
    }

    /* JADX INFO: renamed from: V */
    protected ExoTrackSelection.Definition[] m72646V(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2, Parameters parameters) {
        String str;
        int iM72775d = mappedTrackInfo.m72775d();
        ExoTrackSelection.Definition[] definitionArr = new ExoTrackSelection.Definition[iM72775d];
        Pair pairM72650a0 = m72650a0(mappedTrackInfo, iArr, iArr2, parameters);
        if (pairM72650a0 != null) {
            definitionArr[((Integer) pairM72650a0.second).intValue()] = (ExoTrackSelection.Definition) pairM72650a0.first;
        }
        Pair pairM72647W = m72647W(mappedTrackInfo, iArr, iArr2, parameters);
        if (pairM72647W != null) {
            definitionArr[((Integer) pairM72647W.second).intValue()] = (ExoTrackSelection.Definition) pairM72647W.first;
        }
        if (pairM72647W == null) {
            str = null;
        } else {
            Object obj = pairM72647W.first;
            str = ((ExoTrackSelection.Definition) obj).f79364a.m71032c(((ExoTrackSelection.Definition) obj).f79365b[0]).f73588d;
        }
        Pair pairM72649Y = m72649Y(mappedTrackInfo, iArr, parameters, str);
        if (pairM72649Y != null) {
            definitionArr[((Integer) pairM72649Y.second).intValue()] = (ExoTrackSelection.Definition) pairM72649Y.first;
        }
        for (int i3 = 0; i3 < iM72775d; i3++) {
            int iM72776e = mappedTrackInfo.m72776e(i3);
            if (iM72776e != 2 && iM72776e != 1 && iM72776e != 3) {
                definitionArr[i3] = m72648X(iM72776e, mappedTrackInfo.m72777f(i3), iArr[i3], parameters);
            }
        }
        return definitionArr;
    }

    /* JADX INFO: renamed from: W */
    protected Pair m72647W(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2, final Parameters parameters) {
        final boolean z2 = false;
        for (int i3 = 0; i3 < mappedTrackInfo.m72775d(); i3++) {
            if (2 == mappedTrackInfo.m72776e(i3) && mappedTrackInfo.m72777f(i3).f77304b > 0) {
                z2 = true;
                break;
            }
        }
        return m72630Z(1, mappedTrackInfo, iArr, new TrackInfo.Factory() { // from class: com.google.android.exoplayer2.trackselection.f
            @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TrackInfo.Factory
            /* JADX INFO: renamed from: a */
            public final List mo72758a(int i4, TrackGroup trackGroup, int[] iArr3) {
                return this.f79477a.m72620L(parameters, z2, i4, trackGroup, iArr3);
            }
        }, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.AudioTrackInfo.m72655c((List) obj, (List) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: X */
    protected ExoTrackSelection.Definition m72648X(int i3, TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) {
        TrackGroup trackGroup = null;
        OtherTrackScore otherTrackScore = null;
        int i4 = 0;
        for (int i5 = 0; i5 < trackGroupArray.f77304b; i5++) {
            TrackGroup trackGroupM71037b = trackGroupArray.m71037b(i5);
            int[] iArr2 = iArr[i5];
            for (int i6 = 0; i6 < trackGroupM71037b.f77296b; i6++) {
                if (m72619K(iArr2[i6], parameters.f79300p0)) {
                    OtherTrackScore otherTrackScore2 = new OtherTrackScore(trackGroupM71037b.m71032c(i6), iArr2[i6]);
                    if (otherTrackScore == null || otherTrackScore2.compareTo(otherTrackScore) > 0) {
                        trackGroup = trackGroupM71037b;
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

    /* JADX INFO: renamed from: Y */
    protected Pair m72649Y(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, final Parameters parameters, final String str) {
        return m72630Z(3, mappedTrackInfo, iArr, new TrackInfo.Factory() { // from class: com.google.android.exoplayer2.trackselection.h
            @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TrackInfo.Factory
            /* JADX INFO: renamed from: a */
            public final List mo72758a(int i3, TrackGroup trackGroup, int[] iArr2) {
                return DefaultTrackSelector.m72621M(parameters, str, i3, trackGroup, iArr2);
            }
        }, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.TextTrackInfo.m72754c((List) obj, (List) obj2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities.Listener
    /* JADX INFO: renamed from: a */
    public void mo68036a(Renderer renderer) {
        m72627S(renderer);
    }

    /* JADX INFO: renamed from: a0 */
    protected Pair m72650a0(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, final int[] iArr2, final Parameters parameters) {
        return m72630Z(2, mappedTrackInfo, iArr, new TrackInfo.Factory() { // from class: com.google.android.exoplayer2.trackselection.d
            @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TrackInfo.Factory
            /* JADX INFO: renamed from: a */
            public final List mo72758a(int i3, TrackGroup trackGroup, int[] iArr3) {
                return DefaultTrackSelector.m72622N(parameters, iArr2, i3, trackGroup, iArr3);
            }
        }, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DefaultTrackSelector.VideoTrackInfo.m72763h((List) obj, (List) obj2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector
    /* JADX INFO: renamed from: f */
    public boolean mo72652f() {
        return true;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector
    /* JADX INFO: renamed from: i */
    public void mo72653i(TrackSelectionParameters trackSelectionParameters) {
        if (trackSelectionParameters instanceof Parameters) {
            m72631b0((Parameters) trackSelectionParameters);
        }
        m72631b0(new Parameters.Builder().m72722e0(trackSelectionParameters).mo72715A());
    }

    @Override // com.google.android.exoplayer2.trackselection.MappingTrackSelector
    /* JADX INFO: renamed from: m */
    protected final Pair mo72654m(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
        Parameters parameters;
        SpatializerWrapperV32 spatializerWrapperV32;
        synchronized (this.f79242d) {
            try {
                parameters = this.f79246h;
                if (parameters.f79299o0 && Util.f80617a >= 32 && (spatializerWrapperV32 = this.f79247i) != null) {
                    spatializerWrapperV32.m72750b(this, (Looper) Assertions.m73590i(Looper.myLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int iM72775d = mappedTrackInfo.m72775d();
        ExoTrackSelection.Definition[] definitionArrM72646V = m72646V(mappedTrackInfo, iArr, iArr2, parameters);
        m72610A(mappedTrackInfo, parameters, definitionArrM72646V);
        m72644z(mappedTrackInfo, parameters, definitionArrM72646V);
        for (int i3 = 0; i3 < iM72775d; i3++) {
            int iM72776e = mappedTrackInfo.m72776e(i3);
            if (parameters.m72692K(i3) || parameters.f79417B.contains(Integer.valueOf(iM72776e))) {
                definitionArrM72646V[i3] = null;
            }
        }
        ExoTrackSelection[] exoTrackSelectionArrMo70471a = this.f79244f.mo70471a(definitionArrM72646V, m72847b(), mediaPeriodId, timeline);
        RendererConfiguration[] rendererConfigurationArr = new RendererConfiguration[iM72775d];
        for (int i4 = 0; i4 < iM72775d; i4++) {
            rendererConfigurationArr[i4] = (parameters.m72692K(i4) || parameters.f79417B.contains(Integer.valueOf(mappedTrackInfo.m72776e(i4))) || (mappedTrackInfo.m72776e(i4) != -2 && exoTrackSelectionArrMo70471a[i4] == null)) ? null : RendererConfiguration.f74081b;
        }
        if (parameters.f79301q0) {
            m72625Q(mappedTrackInfo, iArr, rendererConfigurationArr, exoTrackSelectionArrMo70471a);
        }
        return Pair.create(rendererConfigurationArr, exoTrackSelectionArrMo70471a);
    }
}
