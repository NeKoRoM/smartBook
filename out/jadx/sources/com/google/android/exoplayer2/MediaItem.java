package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class MediaItem implements Bundleable {

    /* JADX INFO: renamed from: k */
    public static final MediaItem f73652k = new Builder().m67655a();

    /* JADX INFO: renamed from: l */
    private static final String f73653l = Util.m74051q0(0);

    /* JADX INFO: renamed from: m */
    private static final String f73654m = Util.m74051q0(1);

    /* JADX INFO: renamed from: n */
    private static final String f73655n = Util.m74051q0(2);

    /* JADX INFO: renamed from: o */
    private static final String f73656o = Util.m74051q0(3);

    /* JADX INFO: renamed from: p */
    private static final String f73657p = Util.m74051q0(4);

    /* JADX INFO: renamed from: q */
    private static final String f73658q = Util.m74051q0(5);

    /* JADX INFO: renamed from: r */
    public static final Bundleable.Creator f73659r = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.l0
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return MediaItem.m67646c(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final String f73660b;

    /* JADX INFO: renamed from: c */
    public final LocalConfiguration f73661c;

    /* JADX INFO: renamed from: d */
    public final LocalConfiguration f73662d;

    /* JADX INFO: renamed from: f */
    public final LiveConfiguration f73663f;

    /* JADX INFO: renamed from: g */
    public final MediaMetadata f73664g;

    /* JADX INFO: renamed from: h */
    public final ClippingConfiguration f73665h;

    /* JADX INFO: renamed from: i */
    public final ClippingProperties f73666i;

    /* JADX INFO: renamed from: j */
    public final RequestMetadata f73667j;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class AdsConfiguration implements Bundleable {

        /* JADX INFO: renamed from: d */
        private static final String f73668d = Util.m74051q0(0);

        /* JADX INFO: renamed from: f */
        public static final Bundleable.Creator f73669f = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.m0
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.AdsConfiguration.m67651b(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final Uri f73670b;

        /* JADX INFO: renamed from: c */
        public final Object f73671c;

        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private Uri f73672a;

            /* JADX INFO: renamed from: b */
            private Object f73673b;

            public Builder(Uri uri) {
                this.f73672a = uri;
            }

            /* JADX INFO: renamed from: c */
            public AdsConfiguration m67654c() {
                return new AdsConfiguration(this);
            }
        }

        private AdsConfiguration(Builder builder) {
            this.f73670b = builder.f73672a;
            this.f73671c = builder.f73673b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static AdsConfiguration m67651b(Bundle bundle) {
            Uri uri = (Uri) bundle.getParcelable(f73668d);
            Assertions.m73586e(uri);
            return new Builder(uri).m67654c();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdsConfiguration)) {
                return false;
            }
            AdsConfiguration adsConfiguration = (AdsConfiguration) obj;
            return this.f73670b.equals(adsConfiguration.f73670b) && Util.m74015c(this.f73671c, adsConfiguration.f73671c);
        }

        public int hashCode() {
            int iHashCode = this.f73670b.hashCode() * 31;
            Object obj = this.f73671c;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f73668d, this.f73670b);
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private String f73674a;

        /* JADX INFO: renamed from: b */
        private Uri f73675b;

        /* JADX INFO: renamed from: c */
        private String f73676c;

        /* JADX INFO: renamed from: d */
        private ClippingConfiguration.Builder f73677d;

        /* JADX INFO: renamed from: e */
        private DrmConfiguration.Builder f73678e;

        /* JADX INFO: renamed from: f */
        private List f73679f;

        /* JADX INFO: renamed from: g */
        private String f73680g;

        /* JADX INFO: renamed from: h */
        private ImmutableList f73681h;

        /* JADX INFO: renamed from: i */
        private AdsConfiguration f73682i;

        /* JADX INFO: renamed from: j */
        private Object f73683j;

        /* JADX INFO: renamed from: k */
        private MediaMetadata f73684k;

        /* JADX INFO: renamed from: l */
        private LiveConfiguration.Builder f73685l;

        /* JADX INFO: renamed from: m */
        private RequestMetadata f73686m;

        public Builder() {
            this.f73677d = new ClippingConfiguration.Builder();
            this.f73678e = new DrmConfiguration.Builder();
            this.f73679f = Collections.emptyList();
            this.f73681h = ImmutableList.m80208z();
            this.f73685l = new LiveConfiguration.Builder();
            this.f73686m = RequestMetadata.f73767f;
        }

        private Builder(MediaItem mediaItem) {
            this();
            this.f73677d = mediaItem.f73665h.m67668b();
            this.f73674a = mediaItem.f73660b;
            this.f73684k = mediaItem.f73664g;
            this.f73685l = mediaItem.f73663f.m67704b();
            this.f73686m = mediaItem.f73667j;
            LocalConfiguration localConfiguration = mediaItem.f73661c;
            if (localConfiguration != null) {
                this.f73680g = localConfiguration.f73763h;
                this.f73676c = localConfiguration.f73759c;
                this.f73675b = localConfiguration.f73758b;
                this.f73679f = localConfiguration.f73762g;
                this.f73681h = localConfiguration.f73764i;
                this.f73683j = localConfiguration.f73766k;
                DrmConfiguration drmConfiguration = localConfiguration.f73760d;
                this.f73678e = drmConfiguration != null ? drmConfiguration.m67684c() : new DrmConfiguration.Builder();
                this.f73682i = localConfiguration.f73761f;
            }
        }

        /* JADX INFO: renamed from: a */
        public MediaItem m67655a() {
            LocalConfiguration localConfiguration;
            Assertions.m73588g(this.f73678e.f73726b == null || this.f73678e.f73725a != null);
            Uri uri = this.f73675b;
            if (uri != null) {
                localConfiguration = new LocalConfiguration(uri, this.f73676c, this.f73678e.f73725a != null ? this.f73678e.m67694i() : null, this.f73682i, this.f73679f, this.f73680g, this.f73681h, this.f73683j);
            } else {
                localConfiguration = null;
            }
            String str = this.f73674a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            ClippingProperties clippingPropertiesM67675g = this.f73677d.m67675g();
            LiveConfiguration liveConfigurationM67710f = this.f73685l.m67710f();
            MediaMetadata mediaMetadata = this.f73684k;
            if (mediaMetadata == null) {
                mediaMetadata = MediaMetadata.f73800K;
            }
            return new MediaItem(str2, clippingPropertiesM67675g, localConfiguration, liveConfigurationM67710f, mediaMetadata, this.f73686m);
        }

        /* JADX INFO: renamed from: b */
        public Builder m67656b(String str) {
            this.f73680g = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m67657c(DrmConfiguration drmConfiguration) {
            this.f73678e = drmConfiguration != null ? drmConfiguration.m67684c() : new DrmConfiguration.Builder();
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m67658d(LiveConfiguration liveConfiguration) {
            this.f73685l = liveConfiguration.m67704b();
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m67659e(String str) {
            this.f73674a = (String) Assertions.m73586e(str);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m67660f(String str) {
            this.f73676c = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m67661g(List list) {
            this.f73679f = (list == null || list.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m67662h(List list) {
            this.f73681h = ImmutableList.m80205u(list);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m67663i(Object obj) {
            this.f73683j = obj;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public Builder m67664j(Uri uri) {
            this.f73675b = uri;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder m67665k(String str) {
            return m67664j(str == null ? null : Uri.parse(str));
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static class ClippingConfiguration implements Bundleable {

        /* JADX INFO: renamed from: h */
        public static final ClippingConfiguration f73687h = new Builder().m67674f();

        /* JADX INFO: renamed from: i */
        private static final String f73688i = Util.m74051q0(0);

        /* JADX INFO: renamed from: j */
        private static final String f73689j = Util.m74051q0(1);

        /* JADX INFO: renamed from: k */
        private static final String f73690k = Util.m74051q0(2);

        /* JADX INFO: renamed from: l */
        private static final String f73691l = Util.m74051q0(3);

        /* JADX INFO: renamed from: m */
        private static final String f73692m = Util.m74051q0(4);

        /* JADX INFO: renamed from: n */
        public static final Bundleable.Creator f73693n = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.n0
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.ClippingConfiguration.m67667c(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final long f73694b;

        /* JADX INFO: renamed from: c */
        public final long f73695c;

        /* JADX INFO: renamed from: d */
        public final boolean f73696d;

        /* JADX INFO: renamed from: f */
        public final boolean f73697f;

        /* JADX INFO: renamed from: g */
        public final boolean f73698g;

        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private long f73699a;

            /* JADX INFO: renamed from: b */
            private long f73700b;

            /* JADX INFO: renamed from: c */
            private boolean f73701c;

            /* JADX INFO: renamed from: d */
            private boolean f73702d;

            /* JADX INFO: renamed from: e */
            private boolean f73703e;

            public Builder() {
                this.f73700b = Long.MIN_VALUE;
            }

            private Builder(ClippingConfiguration clippingConfiguration) {
                this.f73699a = clippingConfiguration.f73694b;
                this.f73700b = clippingConfiguration.f73695c;
                this.f73701c = clippingConfiguration.f73696d;
                this.f73702d = clippingConfiguration.f73697f;
                this.f73703e = clippingConfiguration.f73698g;
            }

            /* JADX INFO: renamed from: f */
            public ClippingConfiguration m67674f() {
                return m67675g();
            }

            /* JADX INFO: renamed from: g */
            public ClippingProperties m67675g() {
                return new ClippingProperties(this);
            }

            /* JADX INFO: renamed from: h */
            public Builder m67676h(long j3) {
                Assertions.m73582a(j3 == Long.MIN_VALUE || j3 >= 0);
                this.f73700b = j3;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public Builder m67677i(boolean z2) {
                this.f73702d = z2;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public Builder m67678j(boolean z2) {
                this.f73701c = z2;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public Builder m67679k(long j3) {
                Assertions.m73582a(j3 >= 0);
                this.f73699a = j3;
                return this;
            }

            /* JADX INFO: renamed from: l */
            public Builder m67680l(boolean z2) {
                this.f73703e = z2;
                return this;
            }
        }

        private ClippingConfiguration(Builder builder) {
            this.f73694b = builder.f73699a;
            this.f73695c = builder.f73700b;
            this.f73696d = builder.f73701c;
            this.f73697f = builder.f73702d;
            this.f73698g = builder.f73703e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ ClippingProperties m67667c(Bundle bundle) {
            Builder builder = new Builder();
            String str = f73688i;
            ClippingConfiguration clippingConfiguration = f73687h;
            return builder.m67679k(bundle.getLong(str, clippingConfiguration.f73694b)).m67676h(bundle.getLong(f73689j, clippingConfiguration.f73695c)).m67678j(bundle.getBoolean(f73690k, clippingConfiguration.f73696d)).m67677i(bundle.getBoolean(f73691l, clippingConfiguration.f73697f)).m67680l(bundle.getBoolean(f73692m, clippingConfiguration.f73698g)).m67675g();
        }

        /* JADX INFO: renamed from: b */
        public Builder m67668b() {
            return new Builder();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClippingConfiguration)) {
                return false;
            }
            ClippingConfiguration clippingConfiguration = (ClippingConfiguration) obj;
            return this.f73694b == clippingConfiguration.f73694b && this.f73695c == clippingConfiguration.f73695c && this.f73696d == clippingConfiguration.f73696d && this.f73697f == clippingConfiguration.f73697f && this.f73698g == clippingConfiguration.f73698g;
        }

        public int hashCode() {
            long j3 = this.f73694b;
            int i3 = ((int) (j3 ^ (j3 >>> 32))) * 31;
            long j4 = this.f73695c;
            return ((((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f73696d ? 1 : 0)) * 31) + (this.f73697f ? 1 : 0)) * 31) + (this.f73698g ? 1 : 0);
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            long j3 = this.f73694b;
            ClippingConfiguration clippingConfiguration = f73687h;
            if (j3 != clippingConfiguration.f73694b) {
                bundle.putLong(f73688i, j3);
            }
            long j4 = this.f73695c;
            if (j4 != clippingConfiguration.f73695c) {
                bundle.putLong(f73689j, j4);
            }
            boolean z2 = this.f73696d;
            if (z2 != clippingConfiguration.f73696d) {
                bundle.putBoolean(f73690k, z2);
            }
            boolean z3 = this.f73697f;
            if (z3 != clippingConfiguration.f73697f) {
                bundle.putBoolean(f73691l, z3);
            }
            boolean z4 = this.f73698g;
            if (z4 != clippingConfiguration.f73698g) {
                bundle.putBoolean(f73692m, z4);
            }
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Deprecated
    public static final class ClippingProperties extends ClippingConfiguration {

        /* JADX INFO: renamed from: o */
        public static final ClippingProperties f73704o = new ClippingConfiguration.Builder().m67675g();

        private ClippingProperties(ClippingConfiguration.Builder builder) {
            super(builder);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class DrmConfiguration implements Bundleable {

        /* JADX INFO: renamed from: n */
        private static final String f73705n = Util.m74051q0(0);

        /* JADX INFO: renamed from: o */
        private static final String f73706o = Util.m74051q0(1);

        /* JADX INFO: renamed from: p */
        private static final String f73707p = Util.m74051q0(2);

        /* JADX INFO: renamed from: q */
        private static final String f73708q = Util.m74051q0(3);

        /* JADX INFO: renamed from: r */
        private static final String f73709r = Util.m74051q0(4);

        /* JADX INFO: renamed from: s */
        private static final String f73710s = Util.m74051q0(5);

        /* JADX INFO: renamed from: t */
        private static final String f73711t = Util.m74051q0(6);

        /* JADX INFO: renamed from: u */
        private static final String f73712u = Util.m74051q0(7);

        /* JADX INFO: renamed from: v */
        public static final Bundleable.Creator f73713v = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.o0
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.DrmConfiguration.m67683d(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final UUID f73714b;

        /* JADX INFO: renamed from: c */
        public final UUID f73715c;

        /* JADX INFO: renamed from: d */
        public final Uri f73716d;

        /* JADX INFO: renamed from: f */
        public final ImmutableMap f73717f;

        /* JADX INFO: renamed from: g */
        public final ImmutableMap f73718g;

        /* JADX INFO: renamed from: h */
        public final boolean f73719h;

        /* JADX INFO: renamed from: i */
        public final boolean f73720i;

        /* JADX INFO: renamed from: j */
        public final boolean f73721j;

        /* JADX INFO: renamed from: k */
        public final ImmutableList f73722k;

        /* JADX INFO: renamed from: l */
        public final ImmutableList f73723l;

        /* JADX INFO: renamed from: m */
        private final byte[] f73724m;

        /* JADX INFO: loaded from: classes2.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private UUID f73725a;

            /* JADX INFO: renamed from: b */
            private Uri f73726b;

            /* JADX INFO: renamed from: c */
            private ImmutableMap f73727c;

            /* JADX INFO: renamed from: d */
            private boolean f73728d;

            /* JADX INFO: renamed from: e */
            private boolean f73729e;

            /* JADX INFO: renamed from: f */
            private boolean f73730f;

            /* JADX INFO: renamed from: g */
            private ImmutableList f73731g;

            /* JADX INFO: renamed from: h */
            private byte[] f73732h;

            private Builder() {
                this.f73727c = ImmutableMap.m80234p();
                this.f73731g = ImmutableList.m80208z();
            }

            private Builder(DrmConfiguration drmConfiguration) {
                this.f73725a = drmConfiguration.f73714b;
                this.f73726b = drmConfiguration.f73716d;
                this.f73727c = drmConfiguration.f73718g;
                this.f73728d = drmConfiguration.f73719h;
                this.f73729e = drmConfiguration.f73720i;
                this.f73730f = drmConfiguration.f73721j;
                this.f73731g = drmConfiguration.f73723l;
                this.f73732h = drmConfiguration.f73724m;
            }

            public Builder(UUID uuid) {
                this.f73725a = uuid;
                this.f73727c = ImmutableMap.m80234p();
                this.f73731g = ImmutableList.m80208z();
            }

            /* JADX INFO: renamed from: i */
            public DrmConfiguration m67694i() {
                return new DrmConfiguration(this);
            }

            /* JADX INFO: renamed from: j */
            public Builder m67695j(boolean z2) {
                this.f73730f = z2;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public Builder m67696k(List list) {
                this.f73731g = ImmutableList.m80205u(list);
                return this;
            }

            /* JADX INFO: renamed from: l */
            public Builder m67697l(byte[] bArr) {
                this.f73732h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
                return this;
            }

            /* JADX INFO: renamed from: m */
            public Builder m67698m(Map map) {
                this.f73727c = ImmutableMap.m80233c(map);
                return this;
            }

            /* JADX INFO: renamed from: n */
            public Builder m67699n(Uri uri) {
                this.f73726b = uri;
                return this;
            }

            /* JADX INFO: renamed from: o */
            public Builder m67700o(boolean z2) {
                this.f73728d = z2;
                return this;
            }

            /* JADX INFO: renamed from: p */
            public Builder m67701p(boolean z2) {
                this.f73729e = z2;
                return this;
            }
        }

        private DrmConfiguration(Builder builder) {
            Assertions.m73588g((builder.f73730f && builder.f73726b == null) ? false : true);
            UUID uuid = (UUID) Assertions.m73586e(builder.f73725a);
            this.f73714b = uuid;
            this.f73715c = uuid;
            this.f73716d = builder.f73726b;
            this.f73717f = builder.f73727c;
            this.f73718g = builder.f73727c;
            this.f73719h = builder.f73728d;
            this.f73721j = builder.f73730f;
            this.f73720i = builder.f73729e;
            this.f73722k = builder.f73731g;
            this.f73723l = builder.f73731g;
            this.f73724m = builder.f73732h != null ? Arrays.copyOf(builder.f73732h, builder.f73732h.length) : null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static DrmConfiguration m67683d(Bundle bundle) {
            UUID uuidFromString = UUID.fromString((String) Assertions.m73586e(bundle.getString(f73705n)));
            Uri uri = (Uri) bundle.getParcelable(f73706o);
            ImmutableMap immutableMapM73603b = BundleableUtil.m73603b(BundleableUtil.m73607f(bundle, f73707p, Bundle.EMPTY));
            boolean z2 = bundle.getBoolean(f73708q, false);
            boolean z3 = bundle.getBoolean(f73709r, false);
            boolean z4 = bundle.getBoolean(f73710s, false);
            ImmutableList immutableListM80205u = ImmutableList.m80205u(BundleableUtil.m73608g(bundle, f73711t, new ArrayList()));
            return new Builder(uuidFromString).m67699n(uri).m67698m(immutableMapM73603b).m67700o(z2).m67695j(z4).m67701p(z3).m67696k(immutableListM80205u).m67697l(bundle.getByteArray(f73712u)).m67694i();
        }

        /* JADX INFO: renamed from: c */
        public Builder m67684c() {
            return new Builder();
        }

        /* JADX INFO: renamed from: e */
        public byte[] m67685e() {
            byte[] bArr = this.f73724m;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DrmConfiguration)) {
                return false;
            }
            DrmConfiguration drmConfiguration = (DrmConfiguration) obj;
            return this.f73714b.equals(drmConfiguration.f73714b) && Util.m74015c(this.f73716d, drmConfiguration.f73716d) && Util.m74015c(this.f73718g, drmConfiguration.f73718g) && this.f73719h == drmConfiguration.f73719h && this.f73721j == drmConfiguration.f73721j && this.f73720i == drmConfiguration.f73720i && this.f73723l.equals(drmConfiguration.f73723l) && Arrays.equals(this.f73724m, drmConfiguration.f73724m);
        }

        public int hashCode() {
            int iHashCode = this.f73714b.hashCode() * 31;
            Uri uri = this.f73716d;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f73718g.hashCode()) * 31) + (this.f73719h ? 1 : 0)) * 31) + (this.f73721j ? 1 : 0)) * 31) + (this.f73720i ? 1 : 0)) * 31) + this.f73723l.hashCode()) * 31) + Arrays.hashCode(this.f73724m);
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putString(f73705n, this.f73714b.toString());
            Uri uri = this.f73716d;
            if (uri != null) {
                bundle.putParcelable(f73706o, uri);
            }
            if (!this.f73718g.isEmpty()) {
                bundle.putBundle(f73707p, BundleableUtil.m73609h(this.f73718g));
            }
            boolean z2 = this.f73719h;
            if (z2) {
                bundle.putBoolean(f73708q, z2);
            }
            boolean z3 = this.f73720i;
            if (z3) {
                bundle.putBoolean(f73709r, z3);
            }
            boolean z4 = this.f73721j;
            if (z4) {
                bundle.putBoolean(f73710s, z4);
            }
            if (!this.f73723l.isEmpty()) {
                bundle.putIntegerArrayList(f73711t, new ArrayList<>(this.f73723l));
            }
            byte[] bArr = this.f73724m;
            if (bArr != null) {
                bundle.putByteArray(f73712u, bArr);
            }
            return bundle;
        }
    }

    public static final class LiveConfiguration implements Bundleable {

        /* JADX INFO: renamed from: h */
        public static final LiveConfiguration f73733h = new Builder().m67710f();

        /* JADX INFO: renamed from: i */
        private static final String f73734i = Util.m74051q0(0);

        /* JADX INFO: renamed from: j */
        private static final String f73735j = Util.m74051q0(1);

        /* JADX INFO: renamed from: k */
        private static final String f73736k = Util.m74051q0(2);

        /* JADX INFO: renamed from: l */
        private static final String f73737l = Util.m74051q0(3);

        /* JADX INFO: renamed from: m */
        private static final String f73738m = Util.m74051q0(4);

        /* JADX INFO: renamed from: n */
        public static final Bundleable.Creator f73739n = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.p0
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.LiveConfiguration.m67703c(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final long f73740b;

        /* JADX INFO: renamed from: c */
        public final long f73741c;

        /* JADX INFO: renamed from: d */
        public final long f73742d;

        /* JADX INFO: renamed from: f */
        public final float f73743f;

        /* JADX INFO: renamed from: g */
        public final float f73744g;

        /* JADX INFO: loaded from: classes4.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private long f73745a;

            /* JADX INFO: renamed from: b */
            private long f73746b;

            /* JADX INFO: renamed from: c */
            private long f73747c;

            /* JADX INFO: renamed from: d */
            private float f73748d;

            /* JADX INFO: renamed from: e */
            private float f73749e;

            public Builder() {
                this.f73745a = C16907C.TIME_UNSET;
                this.f73746b = C16907C.TIME_UNSET;
                this.f73747c = C16907C.TIME_UNSET;
                this.f73748d = -3.4028235E38f;
                this.f73749e = -3.4028235E38f;
            }

            private Builder(LiveConfiguration liveConfiguration) {
                this.f73745a = liveConfiguration.f73740b;
                this.f73746b = liveConfiguration.f73741c;
                this.f73747c = liveConfiguration.f73742d;
                this.f73748d = liveConfiguration.f73743f;
                this.f73749e = liveConfiguration.f73744g;
            }

            /* JADX INFO: renamed from: f */
            public LiveConfiguration m67710f() {
                return new LiveConfiguration(this);
            }

            /* JADX INFO: renamed from: g */
            public Builder m67711g(long j3) {
                this.f73747c = j3;
                return this;
            }

            /* JADX INFO: renamed from: h */
            public Builder m67712h(float f3) {
                this.f73749e = f3;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public Builder m67713i(long j3) {
                this.f73746b = j3;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public Builder m67714j(float f3) {
                this.f73748d = f3;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public Builder m67715k(long j3) {
                this.f73745a = j3;
                return this;
            }
        }

        public LiveConfiguration(long j3, long j4, long j5, float f3, float f4) {
            this.f73740b = j3;
            this.f73741c = j4;
            this.f73742d = j5;
            this.f73743f = f3;
            this.f73744g = f4;
        }

        private LiveConfiguration(Builder builder) {
            this(builder.f73745a, builder.f73746b, builder.f73747c, builder.f73748d, builder.f73749e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ LiveConfiguration m67703c(Bundle bundle) {
            String str = f73734i;
            LiveConfiguration liveConfiguration = f73733h;
            return new LiveConfiguration(bundle.getLong(str, liveConfiguration.f73740b), bundle.getLong(f73735j, liveConfiguration.f73741c), bundle.getLong(f73736k, liveConfiguration.f73742d), bundle.getFloat(f73737l, liveConfiguration.f73743f), bundle.getFloat(f73738m, liveConfiguration.f73744g));
        }

        /* JADX INFO: renamed from: b */
        public Builder m67704b() {
            return new Builder();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LiveConfiguration)) {
                return false;
            }
            LiveConfiguration liveConfiguration = (LiveConfiguration) obj;
            return this.f73740b == liveConfiguration.f73740b && this.f73741c == liveConfiguration.f73741c && this.f73742d == liveConfiguration.f73742d && this.f73743f == liveConfiguration.f73743f && this.f73744g == liveConfiguration.f73744g;
        }

        public int hashCode() {
            long j3 = this.f73740b;
            long j4 = this.f73741c;
            int i3 = ((((int) (j3 ^ (j3 >>> 32))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f73742d;
            int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            float f3 = this.f73743f;
            int iFloatToIntBits = (i4 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.f73744g;
            return iFloatToIntBits + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0);
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            long j3 = this.f73740b;
            LiveConfiguration liveConfiguration = f73733h;
            if (j3 != liveConfiguration.f73740b) {
                bundle.putLong(f73734i, j3);
            }
            long j4 = this.f73741c;
            if (j4 != liveConfiguration.f73741c) {
                bundle.putLong(f73735j, j4);
            }
            long j5 = this.f73742d;
            if (j5 != liveConfiguration.f73742d) {
                bundle.putLong(f73736k, j5);
            }
            float f3 = this.f73743f;
            if (f3 != liveConfiguration.f73743f) {
                bundle.putFloat(f73737l, f3);
            }
            float f4 = this.f73744g;
            if (f4 != liveConfiguration.f73744g) {
                bundle.putFloat(f73738m, f4);
            }
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class LocalConfiguration implements Bundleable {

        /* JADX INFO: renamed from: l */
        private static final String f73750l = Util.m74051q0(0);

        /* JADX INFO: renamed from: m */
        private static final String f73751m = Util.m74051q0(1);

        /* JADX INFO: renamed from: n */
        private static final String f73752n = Util.m74051q0(2);

        /* JADX INFO: renamed from: o */
        private static final String f73753o = Util.m74051q0(3);

        /* JADX INFO: renamed from: p */
        private static final String f73754p = Util.m74051q0(4);

        /* JADX INFO: renamed from: q */
        private static final String f73755q = Util.m74051q0(5);

        /* JADX INFO: renamed from: r */
        private static final String f73756r = Util.m74051q0(6);

        /* JADX INFO: renamed from: s */
        public static final Bundleable.Creator f73757s = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.q0
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.LocalConfiguration.m67717b(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final Uri f73758b;

        /* JADX INFO: renamed from: c */
        public final String f73759c;

        /* JADX INFO: renamed from: d */
        public final DrmConfiguration f73760d;

        /* JADX INFO: renamed from: f */
        public final AdsConfiguration f73761f;

        /* JADX INFO: renamed from: g */
        public final List f73762g;

        /* JADX INFO: renamed from: h */
        public final String f73763h;

        /* JADX INFO: renamed from: i */
        public final ImmutableList f73764i;

        /* JADX INFO: renamed from: j */
        public final List f73765j;

        /* JADX INFO: renamed from: k */
        public final Object f73766k;

        /* JADX WARN: Multi-variable type inference failed */
        private LocalConfiguration(Uri uri, String str, DrmConfiguration drmConfiguration, AdsConfiguration adsConfiguration, List list, String str2, ImmutableList immutableList, Object obj) {
            this.f73758b = uri;
            this.f73759c = str;
            this.f73760d = drmConfiguration;
            this.f73761f = adsConfiguration;
            this.f73762g = list;
            this.f73763h = str2;
            this.f73764i = immutableList;
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                builderM80202o.mo80186a(((SubtitleConfiguration) immutableList.get(i3)).m67729b().m67738j());
            }
            this.f73765j = builderM80202o.m80218m();
            this.f73766k = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static LocalConfiguration m67717b(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(f73752n);
            DrmConfiguration drmConfiguration = bundle2 == null ? null : (DrmConfiguration) DrmConfiguration.f73713v.fromBundle(bundle2);
            Bundle bundle3 = bundle.getBundle(f73753o);
            AdsConfiguration adsConfiguration = bundle3 != null ? (AdsConfiguration) AdsConfiguration.f73669f.fromBundle(bundle3) : null;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f73754p);
            ImmutableList immutableListM80208z = parcelableArrayList == null ? ImmutableList.m80208z() : BundleableUtil.m73605d(new Bundleable.Creator() { // from class: com.google.android.exoplayer2.r0
                @Override // com.google.android.exoplayer2.Bundleable.Creator
                public final Bundleable fromBundle(Bundle bundle4) {
                    return StreamKey.m70594b(bundle4);
                }
            }, parcelableArrayList);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f73756r);
            return new LocalConfiguration((Uri) Assertions.m73586e((Uri) bundle.getParcelable(f73750l)), bundle.getString(f73751m), drmConfiguration, adsConfiguration, immutableListM80208z, bundle.getString(f73755q), parcelableArrayList2 == null ? ImmutableList.m80208z() : BundleableUtil.m73605d(SubtitleConfiguration.f73785q, parcelableArrayList2), null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LocalConfiguration)) {
                return false;
            }
            LocalConfiguration localConfiguration = (LocalConfiguration) obj;
            return this.f73758b.equals(localConfiguration.f73758b) && Util.m74015c(this.f73759c, localConfiguration.f73759c) && Util.m74015c(this.f73760d, localConfiguration.f73760d) && Util.m74015c(this.f73761f, localConfiguration.f73761f) && this.f73762g.equals(localConfiguration.f73762g) && Util.m74015c(this.f73763h, localConfiguration.f73763h) && this.f73764i.equals(localConfiguration.f73764i) && Util.m74015c(this.f73766k, localConfiguration.f73766k);
        }

        public int hashCode() {
            int iHashCode = this.f73758b.hashCode() * 31;
            String str = this.f73759c;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            DrmConfiguration drmConfiguration = this.f73760d;
            int iHashCode3 = (iHashCode2 + (drmConfiguration == null ? 0 : drmConfiguration.hashCode())) * 31;
            AdsConfiguration adsConfiguration = this.f73761f;
            int iHashCode4 = (((iHashCode3 + (adsConfiguration == null ? 0 : adsConfiguration.hashCode())) * 31) + this.f73762g.hashCode()) * 31;
            String str2 = this.f73763h;
            int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f73764i.hashCode()) * 31;
            Object obj = this.f73766k;
            return iHashCode5 + (obj != null ? obj.hashCode() : 0);
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f73750l, this.f73758b);
            String str = this.f73759c;
            if (str != null) {
                bundle.putString(f73751m, str);
            }
            DrmConfiguration drmConfiguration = this.f73760d;
            if (drmConfiguration != null) {
                bundle.putBundle(f73752n, drmConfiguration.toBundle());
            }
            AdsConfiguration adsConfiguration = this.f73761f;
            if (adsConfiguration != null) {
                bundle.putBundle(f73753o, adsConfiguration.toBundle());
            }
            if (!this.f73762g.isEmpty()) {
                bundle.putParcelableArrayList(f73754p, BundleableUtil.m73610i(this.f73762g));
            }
            String str2 = this.f73763h;
            if (str2 != null) {
                bundle.putString(f73755q, str2);
            }
            if (!this.f73764i.isEmpty()) {
                bundle.putParcelableArrayList(f73756r, BundleableUtil.m73610i(this.f73764i));
            }
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class RequestMetadata implements Bundleable {

        /* JADX INFO: renamed from: f */
        public static final RequestMetadata f73767f = new Builder().m67723d();

        /* JADX INFO: renamed from: g */
        private static final String f73768g = Util.m74051q0(0);

        /* JADX INFO: renamed from: h */
        private static final String f73769h = Util.m74051q0(1);

        /* JADX INFO: renamed from: i */
        private static final String f73770i = Util.m74051q0(2);

        /* JADX INFO: renamed from: j */
        public static final Bundleable.Creator f73771j = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.s0
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.RequestMetadata.m67719b(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final Uri f73772b;

        /* JADX INFO: renamed from: c */
        public final String f73773c;

        /* JADX INFO: renamed from: d */
        public final Bundle f73774d;

        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private Uri f73775a;

            /* JADX INFO: renamed from: b */
            private String f73776b;

            /* JADX INFO: renamed from: c */
            private Bundle f73777c;

            /* JADX INFO: renamed from: d */
            public RequestMetadata m67723d() {
                return new RequestMetadata(this);
            }

            /* JADX INFO: renamed from: e */
            public Builder m67724e(Bundle bundle) {
                this.f73777c = bundle;
                return this;
            }

            /* JADX INFO: renamed from: f */
            public Builder m67725f(Uri uri) {
                this.f73775a = uri;
                return this;
            }

            /* JADX INFO: renamed from: g */
            public Builder m67726g(String str) {
                this.f73776b = str;
                return this;
            }
        }

        private RequestMetadata(Builder builder) {
            this.f73772b = builder.f73775a;
            this.f73773c = builder.f73776b;
            this.f73774d = builder.f73777c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ RequestMetadata m67719b(Bundle bundle) {
            return new Builder().m67725f((Uri) bundle.getParcelable(f73768g)).m67726g(bundle.getString(f73769h)).m67724e(bundle.getBundle(f73770i)).m67723d();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RequestMetadata)) {
                return false;
            }
            RequestMetadata requestMetadata = (RequestMetadata) obj;
            return Util.m74015c(this.f73772b, requestMetadata.f73772b) && Util.m74015c(this.f73773c, requestMetadata.f73773c);
        }

        public int hashCode() {
            Uri uri = this.f73772b;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f73773c;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            Uri uri = this.f73772b;
            if (uri != null) {
                bundle.putParcelable(f73768g, uri);
            }
            String str = this.f73773c;
            if (str != null) {
                bundle.putString(f73769h, str);
            }
            Bundle bundle2 = this.f73774d;
            if (bundle2 != null) {
                bundle.putBundle(f73770i, bundle2);
            }
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Deprecated
    public static final class Subtitle extends SubtitleConfiguration {
        private Subtitle(SubtitleConfiguration.Builder builder) {
            super(builder);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class SubtitleConfiguration implements Bundleable {

        /* JADX INFO: renamed from: j */
        private static final String f73778j = Util.m74051q0(0);

        /* JADX INFO: renamed from: k */
        private static final String f73779k = Util.m74051q0(1);

        /* JADX INFO: renamed from: l */
        private static final String f73780l = Util.m74051q0(2);

        /* JADX INFO: renamed from: m */
        private static final String f73781m = Util.m74051q0(3);

        /* JADX INFO: renamed from: n */
        private static final String f73782n = Util.m74051q0(4);

        /* JADX INFO: renamed from: o */
        private static final String f73783o = Util.m74051q0(5);

        /* JADX INFO: renamed from: p */
        private static final String f73784p = Util.m74051q0(6);

        /* JADX INFO: renamed from: q */
        public static final Bundleable.Creator f73785q = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.t0
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.SubtitleConfiguration.m67728c(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final Uri f73786b;

        /* JADX INFO: renamed from: c */
        public final String f73787c;

        /* JADX INFO: renamed from: d */
        public final String f73788d;

        /* JADX INFO: renamed from: f */
        public final int f73789f;

        /* JADX INFO: renamed from: g */
        public final int f73790g;

        /* JADX INFO: renamed from: h */
        public final String f73791h;

        /* JADX INFO: renamed from: i */
        public final String f73792i;

        /* JADX INFO: loaded from: classes14.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private Uri f73793a;

            /* JADX INFO: renamed from: b */
            private String f73794b;

            /* JADX INFO: renamed from: c */
            private String f73795c;

            /* JADX INFO: renamed from: d */
            private int f73796d;

            /* JADX INFO: renamed from: e */
            private int f73797e;

            /* JADX INFO: renamed from: f */
            private String f73798f;

            /* JADX INFO: renamed from: g */
            private String f73799g;

            public Builder(Uri uri) {
                this.f73793a = uri;
            }

            private Builder(SubtitleConfiguration subtitleConfiguration) {
                this.f73793a = subtitleConfiguration.f73786b;
                this.f73794b = subtitleConfiguration.f73787c;
                this.f73795c = subtitleConfiguration.f73788d;
                this.f73796d = subtitleConfiguration.f73789f;
                this.f73797e = subtitleConfiguration.f73790g;
                this.f73798f = subtitleConfiguration.f73791h;
                this.f73799g = subtitleConfiguration.f73792i;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: j */
            public Subtitle m67738j() {
                return new Subtitle(this);
            }

            /* JADX INFO: renamed from: i */
            public SubtitleConfiguration m67739i() {
                return new SubtitleConfiguration(this);
            }

            /* JADX INFO: renamed from: k */
            public Builder m67740k(String str) {
                this.f73799g = str;
                return this;
            }

            /* JADX INFO: renamed from: l */
            public Builder m67741l(String str) {
                this.f73798f = str;
                return this;
            }

            /* JADX INFO: renamed from: m */
            public Builder m67742m(String str) {
                this.f73795c = str;
                return this;
            }

            /* JADX INFO: renamed from: n */
            public Builder m67743n(String str) {
                this.f73794b = str;
                return this;
            }

            /* JADX INFO: renamed from: o */
            public Builder m67744o(int i3) {
                this.f73797e = i3;
                return this;
            }

            /* JADX INFO: renamed from: p */
            public Builder m67745p(int i3) {
                this.f73796d = i3;
                return this;
            }
        }

        private SubtitleConfiguration(Builder builder) {
            this.f73786b = builder.f73793a;
            this.f73787c = builder.f73794b;
            this.f73788d = builder.f73795c;
            this.f73789f = builder.f73796d;
            this.f73790g = builder.f73797e;
            this.f73791h = builder.f73798f;
            this.f73792i = builder.f73799g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static SubtitleConfiguration m67728c(Bundle bundle) {
            Uri uri = (Uri) Assertions.m73586e((Uri) bundle.getParcelable(f73778j));
            String string = bundle.getString(f73779k);
            String string2 = bundle.getString(f73780l);
            int i3 = bundle.getInt(f73781m, 0);
            int i4 = bundle.getInt(f73782n, 0);
            String string3 = bundle.getString(f73783o);
            return new Builder(uri).m67743n(string).m67742m(string2).m67745p(i3).m67744o(i4).m67741l(string3).m67740k(bundle.getString(f73784p)).m67739i();
        }

        /* JADX INFO: renamed from: b */
        public Builder m67729b() {
            return new Builder();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SubtitleConfiguration)) {
                return false;
            }
            SubtitleConfiguration subtitleConfiguration = (SubtitleConfiguration) obj;
            return this.f73786b.equals(subtitleConfiguration.f73786b) && Util.m74015c(this.f73787c, subtitleConfiguration.f73787c) && Util.m74015c(this.f73788d, subtitleConfiguration.f73788d) && this.f73789f == subtitleConfiguration.f73789f && this.f73790g == subtitleConfiguration.f73790g && Util.m74015c(this.f73791h, subtitleConfiguration.f73791h) && Util.m74015c(this.f73792i, subtitleConfiguration.f73792i);
        }

        public int hashCode() {
            int iHashCode = this.f73786b.hashCode() * 31;
            String str = this.f73787c;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f73788d;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f73789f) * 31) + this.f73790g) * 31;
            String str3 = this.f73791h;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f73792i;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f73778j, this.f73786b);
            String str = this.f73787c;
            if (str != null) {
                bundle.putString(f73779k, str);
            }
            String str2 = this.f73788d;
            if (str2 != null) {
                bundle.putString(f73780l, str2);
            }
            int i3 = this.f73789f;
            if (i3 != 0) {
                bundle.putInt(f73781m, i3);
            }
            int i4 = this.f73790g;
            if (i4 != 0) {
                bundle.putInt(f73782n, i4);
            }
            String str3 = this.f73791h;
            if (str3 != null) {
                bundle.putString(f73783o, str3);
            }
            String str4 = this.f73792i;
            if (str4 != null) {
                bundle.putString(f73784p, str4);
            }
            return bundle;
        }
    }

    private MediaItem(String str, ClippingProperties clippingProperties, LocalConfiguration localConfiguration, LiveConfiguration liveConfiguration, MediaMetadata mediaMetadata, RequestMetadata requestMetadata) {
        this.f73660b = str;
        this.f73661c = localConfiguration;
        this.f73662d = localConfiguration;
        this.f73663f = liveConfiguration;
        this.f73664g = mediaMetadata;
        this.f73665h = clippingProperties;
        this.f73666i = clippingProperties;
        this.f73667j = requestMetadata;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static MediaItem m67646c(Bundle bundle) {
        String str = (String) Assertions.m73586e(bundle.getString(f73653l, ""));
        Bundle bundle2 = bundle.getBundle(f73654m);
        LiveConfiguration liveConfiguration = bundle2 == null ? LiveConfiguration.f73733h : (LiveConfiguration) LiveConfiguration.f73739n.fromBundle(bundle2);
        Bundle bundle3 = bundle.getBundle(f73655n);
        MediaMetadata mediaMetadata = bundle3 == null ? MediaMetadata.f73800K : (MediaMetadata) MediaMetadata.f73834s0.fromBundle(bundle3);
        Bundle bundle4 = bundle.getBundle(f73656o);
        ClippingProperties clippingProperties = bundle4 == null ? ClippingProperties.f73704o : (ClippingProperties) ClippingConfiguration.f73693n.fromBundle(bundle4);
        Bundle bundle5 = bundle.getBundle(f73657p);
        RequestMetadata requestMetadata = bundle5 == null ? RequestMetadata.f73767f : (RequestMetadata) RequestMetadata.f73771j.fromBundle(bundle5);
        Bundle bundle6 = bundle.getBundle(f73658q);
        return new MediaItem(str, clippingProperties, bundle6 == null ? null : (LocalConfiguration) LocalConfiguration.f73757s.fromBundle(bundle6), liveConfiguration, mediaMetadata, requestMetadata);
    }

    /* JADX INFO: renamed from: d */
    public static MediaItem m67647d(String str) {
        return new Builder().m67665k(str).m67655a();
    }

    /* JADX INFO: renamed from: e */
    private Bundle m67648e(boolean z2) {
        LocalConfiguration localConfiguration;
        Bundle bundle = new Bundle();
        if (!this.f73660b.equals("")) {
            bundle.putString(f73653l, this.f73660b);
        }
        if (!this.f73663f.equals(LiveConfiguration.f73733h)) {
            bundle.putBundle(f73654m, this.f73663f.toBundle());
        }
        if (!this.f73664g.equals(MediaMetadata.f73800K)) {
            bundle.putBundle(f73655n, this.f73664g.toBundle());
        }
        if (!this.f73665h.equals(ClippingConfiguration.f73687h)) {
            bundle.putBundle(f73656o, this.f73665h.toBundle());
        }
        if (!this.f73667j.equals(RequestMetadata.f73767f)) {
            bundle.putBundle(f73657p, this.f73667j.toBundle());
        }
        if (z2 && (localConfiguration = this.f73661c) != null) {
            bundle.putBundle(f73658q, localConfiguration.toBundle());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public Builder m67649b() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) obj;
        return Util.m74015c(this.f73660b, mediaItem.f73660b) && this.f73665h.equals(mediaItem.f73665h) && Util.m74015c(this.f73661c, mediaItem.f73661c) && Util.m74015c(this.f73663f, mediaItem.f73663f) && Util.m74015c(this.f73664g, mediaItem.f73664g) && Util.m74015c(this.f73667j, mediaItem.f73667j);
    }

    public int hashCode() {
        int iHashCode = this.f73660b.hashCode() * 31;
        LocalConfiguration localConfiguration = this.f73661c;
        return ((((((((iHashCode + (localConfiguration != null ? localConfiguration.hashCode() : 0)) * 31) + this.f73663f.hashCode()) * 31) + this.f73665h.hashCode()) * 31) + this.f73664g.hashCode()) * 31) + this.f73667j.hashCode();
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        return m67648e(false);
    }
}
