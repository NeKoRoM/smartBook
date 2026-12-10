package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes11.dex */
public final class MediaItem implements Bundleable {

    /* JADX INFO: renamed from: k */
    public static final MediaItem f39018k = new Builder().m31935a();

    /* JADX INFO: renamed from: l */
    private static final String f39019l = Util.m33029t0(0);

    /* JADX INFO: renamed from: m */
    private static final String f39020m = Util.m33029t0(1);

    /* JADX INFO: renamed from: n */
    private static final String f39021n = Util.m33029t0(2);

    /* JADX INFO: renamed from: o */
    private static final String f39022o = Util.m33029t0(3);

    /* JADX INFO: renamed from: p */
    private static final String f39023p = Util.m33029t0(4);

    /* JADX INFO: renamed from: q */
    private static final String f39024q = Util.m33029t0(5);

    /* JADX INFO: renamed from: r */
    public static final Bundleable.Creator f39025r = new Bundleable.Creator() { // from class: androidx.media3.common.m
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return MediaItem.m31925c(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final String f39026b;

    /* JADX INFO: renamed from: c */
    public final LocalConfiguration f39027c;

    /* JADX INFO: renamed from: d */
    public final LocalConfiguration f39028d;

    /* JADX INFO: renamed from: f */
    public final LiveConfiguration f39029f;

    /* JADX INFO: renamed from: g */
    public final MediaMetadata f39030g;

    /* JADX INFO: renamed from: h */
    public final ClippingConfiguration f39031h;

    /* JADX INFO: renamed from: i */
    public final ClippingProperties f39032i;

    /* JADX INFO: renamed from: j */
    public final RequestMetadata f39033j;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class AdsConfiguration implements Bundleable {

        /* JADX INFO: renamed from: d */
        private static final String f39034d = Util.m33029t0(0);

        /* JADX INFO: renamed from: f */
        public static final Bundleable.Creator f39035f = new Bundleable.Creator() { // from class: androidx.media3.common.n
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.AdsConfiguration.m31931b(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final Uri f39036b;

        /* JADX INFO: renamed from: c */
        public final Object f39037c;

        /* JADX INFO: loaded from: classes.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private Uri f39038a;

            /* JADX INFO: renamed from: b */
            private Object f39039b;

            public Builder(Uri uri) {
                this.f39038a = uri;
            }

            /* JADX INFO: renamed from: c */
            public AdsConfiguration m31934c() {
                return new AdsConfiguration(this);
            }
        }

        private AdsConfiguration(Builder builder) {
            this.f39036b = builder.f39038a;
            this.f39037c = builder.f39039b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static AdsConfiguration m31931b(Bundle bundle) {
            Uri uri = (Uri) bundle.getParcelable(f39034d);
            Assertions.m32644e(uri);
            return new Builder(uri).m31934c();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdsConfiguration)) {
                return false;
            }
            AdsConfiguration adsConfiguration = (AdsConfiguration) obj;
            return this.f39036b.equals(adsConfiguration.f39036b) && Util.m32981c(this.f39037c, adsConfiguration.f39037c);
        }

        public int hashCode() {
            int iHashCode = this.f39036b.hashCode() * 31;
            Object obj = this.f39037c;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f39034d, this.f39036b);
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private String f39040a;

        /* JADX INFO: renamed from: b */
        private Uri f39041b;

        /* JADX INFO: renamed from: c */
        private String f39042c;

        /* JADX INFO: renamed from: d */
        private ClippingConfiguration.Builder f39043d;

        /* JADX INFO: renamed from: e */
        private DrmConfiguration.Builder f39044e;

        /* JADX INFO: renamed from: f */
        private List f39045f;

        /* JADX INFO: renamed from: g */
        private String f39046g;

        /* JADX INFO: renamed from: h */
        private ImmutableList f39047h;

        /* JADX INFO: renamed from: i */
        private AdsConfiguration f39048i;

        /* JADX INFO: renamed from: j */
        private Object f39049j;

        /* JADX INFO: renamed from: k */
        private long f39050k;

        /* JADX INFO: renamed from: l */
        private MediaMetadata f39051l;

        /* JADX INFO: renamed from: m */
        private LiveConfiguration.Builder f39052m;

        /* JADX INFO: renamed from: n */
        private RequestMetadata f39053n;

        public Builder() {
            this.f39043d = new ClippingConfiguration.Builder();
            this.f39044e = new DrmConfiguration.Builder();
            this.f39045f = Collections.emptyList();
            this.f39047h = ImmutableList.m80208z();
            this.f39052m = new LiveConfiguration.Builder();
            this.f39053n = RequestMetadata.f39136f;
            this.f39050k = C16907C.TIME_UNSET;
        }

        private Builder(MediaItem mediaItem) {
            this();
            this.f39043d = mediaItem.f39031h.m31948b();
            this.f39040a = mediaItem.f39026b;
            this.f39051l = mediaItem.f39030g;
            this.f39052m = mediaItem.f39029f.m31984b();
            this.f39053n = mediaItem.f39033j;
            LocalConfiguration localConfiguration = mediaItem.f39027c;
            if (localConfiguration != null) {
                this.f39046g = localConfiguration.f39131h;
                this.f39042c = localConfiguration.f39127c;
                this.f39041b = localConfiguration.f39126b;
                this.f39045f = localConfiguration.f39130g;
                this.f39047h = localConfiguration.f39132i;
                this.f39049j = localConfiguration.f39134k;
                DrmConfiguration drmConfiguration = localConfiguration.f39128d;
                this.f39044e = drmConfiguration != null ? drmConfiguration.m31964c() : new DrmConfiguration.Builder();
                this.f39048i = localConfiguration.f39129f;
                this.f39050k = localConfiguration.f39135l;
            }
        }

        /* JADX INFO: renamed from: a */
        public MediaItem m31935a() {
            LocalConfiguration localConfiguration;
            Assertions.m32646g(this.f39044e.f39093b == null || this.f39044e.f39092a != null);
            Uri uri = this.f39041b;
            if (uri != null) {
                localConfiguration = new LocalConfiguration(uri, this.f39042c, this.f39044e.f39092a != null ? this.f39044e.m31974i() : null, this.f39048i, this.f39045f, this.f39046g, this.f39047h, this.f39049j, this.f39050k);
            } else {
                localConfiguration = null;
            }
            String str = this.f39040a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            ClippingProperties clippingPropertiesM31955g = this.f39043d.m31955g();
            LiveConfiguration liveConfigurationM31990f = this.f39052m.m31990f();
            MediaMetadata mediaMetadata = this.f39051l;
            if (mediaMetadata == null) {
                mediaMetadata = MediaMetadata.f39171K;
            }
            return new MediaItem(str2, clippingPropertiesM31955g, localConfiguration, liveConfigurationM31990f, mediaMetadata, this.f39053n);
        }

        /* JADX INFO: renamed from: b */
        public Builder m31936b(String str) {
            this.f39046g = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m31937c(DrmConfiguration drmConfiguration) {
            this.f39044e = drmConfiguration != null ? drmConfiguration.m31964c() : new DrmConfiguration.Builder();
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m31938d(LiveConfiguration liveConfiguration) {
            this.f39052m = liveConfiguration.m31984b();
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m31939e(String str) {
            this.f39040a = (String) Assertions.m32644e(str);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m31940f(String str) {
            this.f39042c = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m31941g(List list) {
            this.f39045f = (list == null || list.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m31942h(List list) {
            this.f39047h = ImmutableList.m80205u(list);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m31943i(Object obj) {
            this.f39049j = obj;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public Builder m31944j(Uri uri) {
            this.f39041b = uri;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder m31945k(String str) {
            return m31944j(str == null ? null : Uri.parse(str));
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class ClippingConfiguration implements Bundleable {

        /* JADX INFO: renamed from: h */
        public static final ClippingConfiguration f39054h = new Builder().m31954f();

        /* JADX INFO: renamed from: i */
        private static final String f39055i = Util.m33029t0(0);

        /* JADX INFO: renamed from: j */
        private static final String f39056j = Util.m33029t0(1);

        /* JADX INFO: renamed from: k */
        private static final String f39057k = Util.m33029t0(2);

        /* JADX INFO: renamed from: l */
        private static final String f39058l = Util.m33029t0(3);

        /* JADX INFO: renamed from: m */
        private static final String f39059m = Util.m33029t0(4);

        /* JADX INFO: renamed from: n */
        public static final Bundleable.Creator f39060n = new Bundleable.Creator() { // from class: androidx.media3.common.o
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.ClippingConfiguration.m31947c(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final long f39061b;

        /* JADX INFO: renamed from: c */
        public final long f39062c;

        /* JADX INFO: renamed from: d */
        public final boolean f39063d;

        /* JADX INFO: renamed from: f */
        public final boolean f39064f;

        /* JADX INFO: renamed from: g */
        public final boolean f39065g;

        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private long f39066a;

            /* JADX INFO: renamed from: b */
            private long f39067b;

            /* JADX INFO: renamed from: c */
            private boolean f39068c;

            /* JADX INFO: renamed from: d */
            private boolean f39069d;

            /* JADX INFO: renamed from: e */
            private boolean f39070e;

            public Builder() {
                this.f39067b = Long.MIN_VALUE;
            }

            private Builder(ClippingConfiguration clippingConfiguration) {
                this.f39066a = clippingConfiguration.f39061b;
                this.f39067b = clippingConfiguration.f39062c;
                this.f39068c = clippingConfiguration.f39063d;
                this.f39069d = clippingConfiguration.f39064f;
                this.f39070e = clippingConfiguration.f39065g;
            }

            /* JADX INFO: renamed from: f */
            public ClippingConfiguration m31954f() {
                return m31955g();
            }

            /* JADX INFO: renamed from: g */
            public ClippingProperties m31955g() {
                return new ClippingProperties(this);
            }

            /* JADX INFO: renamed from: h */
            public Builder m31956h(long j3) {
                Assertions.m32640a(j3 == Long.MIN_VALUE || j3 >= 0);
                this.f39067b = j3;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public Builder m31957i(boolean z2) {
                this.f39069d = z2;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public Builder m31958j(boolean z2) {
                this.f39068c = z2;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public Builder m31959k(long j3) {
                Assertions.m32640a(j3 >= 0);
                this.f39066a = j3;
                return this;
            }

            /* JADX INFO: renamed from: l */
            public Builder m31960l(boolean z2) {
                this.f39070e = z2;
                return this;
            }
        }

        private ClippingConfiguration(Builder builder) {
            this.f39061b = builder.f39066a;
            this.f39062c = builder.f39067b;
            this.f39063d = builder.f39068c;
            this.f39064f = builder.f39069d;
            this.f39065g = builder.f39070e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ ClippingProperties m31947c(Bundle bundle) {
            Builder builder = new Builder();
            String str = f39055i;
            ClippingConfiguration clippingConfiguration = f39054h;
            return builder.m31959k(bundle.getLong(str, clippingConfiguration.f39061b)).m31956h(bundle.getLong(f39056j, clippingConfiguration.f39062c)).m31958j(bundle.getBoolean(f39057k, clippingConfiguration.f39063d)).m31957i(bundle.getBoolean(f39058l, clippingConfiguration.f39064f)).m31960l(bundle.getBoolean(f39059m, clippingConfiguration.f39065g)).m31955g();
        }

        /* JADX INFO: renamed from: b */
        public Builder m31948b() {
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
            return this.f39061b == clippingConfiguration.f39061b && this.f39062c == clippingConfiguration.f39062c && this.f39063d == clippingConfiguration.f39063d && this.f39064f == clippingConfiguration.f39064f && this.f39065g == clippingConfiguration.f39065g;
        }

        public int hashCode() {
            long j3 = this.f39061b;
            int i3 = ((int) (j3 ^ (j3 >>> 32))) * 31;
            long j4 = this.f39062c;
            return ((((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f39063d ? 1 : 0)) * 31) + (this.f39064f ? 1 : 0)) * 31) + (this.f39065g ? 1 : 0);
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            long j3 = this.f39061b;
            ClippingConfiguration clippingConfiguration = f39054h;
            if (j3 != clippingConfiguration.f39061b) {
                bundle.putLong(f39055i, j3);
            }
            long j4 = this.f39062c;
            if (j4 != clippingConfiguration.f39062c) {
                bundle.putLong(f39056j, j4);
            }
            boolean z2 = this.f39063d;
            if (z2 != clippingConfiguration.f39063d) {
                bundle.putBoolean(f39057k, z2);
            }
            boolean z3 = this.f39064f;
            if (z3 != clippingConfiguration.f39064f) {
                bundle.putBoolean(f39058l, z3);
            }
            boolean z4 = this.f39065g;
            if (z4 != clippingConfiguration.f39065g) {
                bundle.putBoolean(f39059m, z4);
            }
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @UnstableApi
    @Deprecated
    public static final class ClippingProperties extends ClippingConfiguration {

        /* JADX INFO: renamed from: o */
        public static final ClippingProperties f39071o = new ClippingConfiguration.Builder().m31955g();

        private ClippingProperties(ClippingConfiguration.Builder builder) {
            super(builder);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class DrmConfiguration implements Bundleable {

        /* JADX INFO: renamed from: n */
        private static final String f39072n = Util.m33029t0(0);

        /* JADX INFO: renamed from: o */
        private static final String f39073o = Util.m33029t0(1);

        /* JADX INFO: renamed from: p */
        private static final String f39074p = Util.m33029t0(2);

        /* JADX INFO: renamed from: q */
        private static final String f39075q = Util.m33029t0(3);

        /* JADX INFO: renamed from: r */
        private static final String f39076r = Util.m33029t0(4);

        /* JADX INFO: renamed from: s */
        private static final String f39077s = Util.m33029t0(5);

        /* JADX INFO: renamed from: t */
        private static final String f39078t = Util.m33029t0(6);

        /* JADX INFO: renamed from: u */
        private static final String f39079u = Util.m33029t0(7);

        /* JADX INFO: renamed from: v */
        public static final Bundleable.Creator f39080v = new Bundleable.Creator() { // from class: androidx.media3.common.p
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.DrmConfiguration.m31963d(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final UUID f39081b;

        /* JADX INFO: renamed from: c */
        public final UUID f39082c;

        /* JADX INFO: renamed from: d */
        public final Uri f39083d;

        /* JADX INFO: renamed from: f */
        public final ImmutableMap f39084f;

        /* JADX INFO: renamed from: g */
        public final ImmutableMap f39085g;

        /* JADX INFO: renamed from: h */
        public final boolean f39086h;

        /* JADX INFO: renamed from: i */
        public final boolean f39087i;

        /* JADX INFO: renamed from: j */
        public final boolean f39088j;

        /* JADX INFO: renamed from: k */
        public final ImmutableList f39089k;

        /* JADX INFO: renamed from: l */
        public final ImmutableList f39090l;

        /* JADX INFO: renamed from: m */
        private final byte[] f39091m;

        /* JADX INFO: loaded from: classes7.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private UUID f39092a;

            /* JADX INFO: renamed from: b */
            private Uri f39093b;

            /* JADX INFO: renamed from: c */
            private ImmutableMap f39094c;

            /* JADX INFO: renamed from: d */
            private boolean f39095d;

            /* JADX INFO: renamed from: e */
            private boolean f39096e;

            /* JADX INFO: renamed from: f */
            private boolean f39097f;

            /* JADX INFO: renamed from: g */
            private ImmutableList f39098g;

            /* JADX INFO: renamed from: h */
            private byte[] f39099h;

            private Builder() {
                this.f39094c = ImmutableMap.m80234p();
                this.f39098g = ImmutableList.m80208z();
            }

            private Builder(DrmConfiguration drmConfiguration) {
                this.f39092a = drmConfiguration.f39081b;
                this.f39093b = drmConfiguration.f39083d;
                this.f39094c = drmConfiguration.f39085g;
                this.f39095d = drmConfiguration.f39086h;
                this.f39096e = drmConfiguration.f39087i;
                this.f39097f = drmConfiguration.f39088j;
                this.f39098g = drmConfiguration.f39090l;
                this.f39099h = drmConfiguration.f39091m;
            }

            public Builder(UUID uuid) {
                this.f39092a = uuid;
                this.f39094c = ImmutableMap.m80234p();
                this.f39098g = ImmutableList.m80208z();
            }

            /* JADX INFO: renamed from: i */
            public DrmConfiguration m31974i() {
                return new DrmConfiguration(this);
            }

            /* JADX INFO: renamed from: j */
            public Builder m31975j(boolean z2) {
                this.f39097f = z2;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public Builder m31976k(List list) {
                this.f39098g = ImmutableList.m80205u(list);
                return this;
            }

            /* JADX INFO: renamed from: l */
            public Builder m31977l(byte[] bArr) {
                this.f39099h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
                return this;
            }

            /* JADX INFO: renamed from: m */
            public Builder m31978m(Map map) {
                this.f39094c = ImmutableMap.m80233c(map);
                return this;
            }

            /* JADX INFO: renamed from: n */
            public Builder m31979n(Uri uri) {
                this.f39093b = uri;
                return this;
            }

            /* JADX INFO: renamed from: o */
            public Builder m31980o(boolean z2) {
                this.f39095d = z2;
                return this;
            }

            /* JADX INFO: renamed from: p */
            public Builder m31981p(boolean z2) {
                this.f39096e = z2;
                return this;
            }
        }

        private DrmConfiguration(Builder builder) {
            Assertions.m32646g((builder.f39097f && builder.f39093b == null) ? false : true);
            UUID uuid = (UUID) Assertions.m32644e(builder.f39092a);
            this.f39081b = uuid;
            this.f39082c = uuid;
            this.f39083d = builder.f39093b;
            this.f39084f = builder.f39094c;
            this.f39085g = builder.f39094c;
            this.f39086h = builder.f39095d;
            this.f39088j = builder.f39097f;
            this.f39087i = builder.f39096e;
            this.f39089k = builder.f39098g;
            this.f39090l = builder.f39098g;
            this.f39091m = builder.f39099h != null ? Arrays.copyOf(builder.f39099h, builder.f39099h.length) : null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static DrmConfiguration m31963d(Bundle bundle) {
            UUID uuidFromString = UUID.fromString((String) Assertions.m32644e(bundle.getString(f39072n)));
            Uri uri = (Uri) bundle.getParcelable(f39073o);
            ImmutableMap immutableMapM32661b = BundleableUtil.m32661b(BundleableUtil.m32665f(bundle, f39074p, Bundle.EMPTY));
            boolean z2 = bundle.getBoolean(f39075q, false);
            boolean z3 = bundle.getBoolean(f39076r, false);
            boolean z4 = bundle.getBoolean(f39077s, false);
            ImmutableList immutableListM80205u = ImmutableList.m80205u(BundleableUtil.m32666g(bundle, f39078t, new ArrayList()));
            return new Builder(uuidFromString).m31979n(uri).m31978m(immutableMapM32661b).m31980o(z2).m31975j(z4).m31981p(z3).m31976k(immutableListM80205u).m31977l(bundle.getByteArray(f39079u)).m31974i();
        }

        /* JADX INFO: renamed from: c */
        public Builder m31964c() {
            return new Builder();
        }

        /* JADX INFO: renamed from: e */
        public byte[] m31965e() {
            byte[] bArr = this.f39091m;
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
            return this.f39081b.equals(drmConfiguration.f39081b) && Util.m32981c(this.f39083d, drmConfiguration.f39083d) && Util.m32981c(this.f39085g, drmConfiguration.f39085g) && this.f39086h == drmConfiguration.f39086h && this.f39088j == drmConfiguration.f39088j && this.f39087i == drmConfiguration.f39087i && this.f39090l.equals(drmConfiguration.f39090l) && Arrays.equals(this.f39091m, drmConfiguration.f39091m);
        }

        public int hashCode() {
            int iHashCode = this.f39081b.hashCode() * 31;
            Uri uri = this.f39083d;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f39085g.hashCode()) * 31) + (this.f39086h ? 1 : 0)) * 31) + (this.f39088j ? 1 : 0)) * 31) + (this.f39087i ? 1 : 0)) * 31) + this.f39090l.hashCode()) * 31) + Arrays.hashCode(this.f39091m);
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putString(f39072n, this.f39081b.toString());
            Uri uri = this.f39083d;
            if (uri != null) {
                bundle.putParcelable(f39073o, uri);
            }
            if (!this.f39085g.isEmpty()) {
                bundle.putBundle(f39074p, BundleableUtil.m32667h(this.f39085g));
            }
            boolean z2 = this.f39086h;
            if (z2) {
                bundle.putBoolean(f39075q, z2);
            }
            boolean z3 = this.f39087i;
            if (z3) {
                bundle.putBoolean(f39076r, z3);
            }
            boolean z4 = this.f39088j;
            if (z4) {
                bundle.putBoolean(f39077s, z4);
            }
            if (!this.f39090l.isEmpty()) {
                bundle.putIntegerArrayList(f39078t, new ArrayList<>(this.f39090l));
            }
            byte[] bArr = this.f39091m;
            if (bArr != null) {
                bundle.putByteArray(f39079u, bArr);
            }
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class LiveConfiguration implements Bundleable {

        /* JADX INFO: renamed from: h */
        public static final LiveConfiguration f39100h = new Builder().m31990f();

        /* JADX INFO: renamed from: i */
        private static final String f39101i = Util.m33029t0(0);

        /* JADX INFO: renamed from: j */
        private static final String f39102j = Util.m33029t0(1);

        /* JADX INFO: renamed from: k */
        private static final String f39103k = Util.m33029t0(2);

        /* JADX INFO: renamed from: l */
        private static final String f39104l = Util.m33029t0(3);

        /* JADX INFO: renamed from: m */
        private static final String f39105m = Util.m33029t0(4);

        /* JADX INFO: renamed from: n */
        public static final Bundleable.Creator f39106n = new Bundleable.Creator() { // from class: androidx.media3.common.q
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.LiveConfiguration.m31983c(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final long f39107b;

        /* JADX INFO: renamed from: c */
        public final long f39108c;

        /* JADX INFO: renamed from: d */
        public final long f39109d;

        /* JADX INFO: renamed from: f */
        public final float f39110f;

        /* JADX INFO: renamed from: g */
        public final float f39111g;

        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private long f39112a;

            /* JADX INFO: renamed from: b */
            private long f39113b;

            /* JADX INFO: renamed from: c */
            private long f39114c;

            /* JADX INFO: renamed from: d */
            private float f39115d;

            /* JADX INFO: renamed from: e */
            private float f39116e;

            public Builder() {
                this.f39112a = C16907C.TIME_UNSET;
                this.f39113b = C16907C.TIME_UNSET;
                this.f39114c = C16907C.TIME_UNSET;
                this.f39115d = -3.4028235E38f;
                this.f39116e = -3.4028235E38f;
            }

            private Builder(LiveConfiguration liveConfiguration) {
                this.f39112a = liveConfiguration.f39107b;
                this.f39113b = liveConfiguration.f39108c;
                this.f39114c = liveConfiguration.f39109d;
                this.f39115d = liveConfiguration.f39110f;
                this.f39116e = liveConfiguration.f39111g;
            }

            /* JADX INFO: renamed from: f */
            public LiveConfiguration m31990f() {
                return new LiveConfiguration(this);
            }

            /* JADX INFO: renamed from: g */
            public Builder m31991g(long j3) {
                this.f39114c = j3;
                return this;
            }

            /* JADX INFO: renamed from: h */
            public Builder m31992h(float f3) {
                this.f39116e = f3;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public Builder m31993i(long j3) {
                this.f39113b = j3;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public Builder m31994j(float f3) {
                this.f39115d = f3;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public Builder m31995k(long j3) {
                this.f39112a = j3;
                return this;
            }
        }

        public LiveConfiguration(long j3, long j4, long j5, float f3, float f4) {
            this.f39107b = j3;
            this.f39108c = j4;
            this.f39109d = j5;
            this.f39110f = f3;
            this.f39111g = f4;
        }

        private LiveConfiguration(Builder builder) {
            this(builder.f39112a, builder.f39113b, builder.f39114c, builder.f39115d, builder.f39116e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ LiveConfiguration m31983c(Bundle bundle) {
            String str = f39101i;
            LiveConfiguration liveConfiguration = f39100h;
            return new LiveConfiguration(bundle.getLong(str, liveConfiguration.f39107b), bundle.getLong(f39102j, liveConfiguration.f39108c), bundle.getLong(f39103k, liveConfiguration.f39109d), bundle.getFloat(f39104l, liveConfiguration.f39110f), bundle.getFloat(f39105m, liveConfiguration.f39111g));
        }

        /* JADX INFO: renamed from: b */
        public Builder m31984b() {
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
            return this.f39107b == liveConfiguration.f39107b && this.f39108c == liveConfiguration.f39108c && this.f39109d == liveConfiguration.f39109d && this.f39110f == liveConfiguration.f39110f && this.f39111g == liveConfiguration.f39111g;
        }

        public int hashCode() {
            long j3 = this.f39107b;
            long j4 = this.f39108c;
            int i3 = ((((int) (j3 ^ (j3 >>> 32))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f39109d;
            int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            float f3 = this.f39110f;
            int iFloatToIntBits = (i4 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.f39111g;
            return iFloatToIntBits + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0);
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            long j3 = this.f39107b;
            LiveConfiguration liveConfiguration = f39100h;
            if (j3 != liveConfiguration.f39107b) {
                bundle.putLong(f39101i, j3);
            }
            long j4 = this.f39108c;
            if (j4 != liveConfiguration.f39108c) {
                bundle.putLong(f39102j, j4);
            }
            long j5 = this.f39109d;
            if (j5 != liveConfiguration.f39109d) {
                bundle.putLong(f39103k, j5);
            }
            float f3 = this.f39110f;
            if (f3 != liveConfiguration.f39110f) {
                bundle.putFloat(f39104l, f3);
            }
            float f4 = this.f39111g;
            if (f4 != liveConfiguration.f39111g) {
                bundle.putFloat(f39105m, f4);
            }
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class LocalConfiguration implements Bundleable {

        /* JADX INFO: renamed from: m */
        private static final String f39117m = Util.m33029t0(0);

        /* JADX INFO: renamed from: n */
        private static final String f39118n = Util.m33029t0(1);

        /* JADX INFO: renamed from: o */
        private static final String f39119o = Util.m33029t0(2);

        /* JADX INFO: renamed from: p */
        private static final String f39120p = Util.m33029t0(3);

        /* JADX INFO: renamed from: q */
        private static final String f39121q = Util.m33029t0(4);

        /* JADX INFO: renamed from: r */
        private static final String f39122r = Util.m33029t0(5);

        /* JADX INFO: renamed from: s */
        private static final String f39123s = Util.m33029t0(6);

        /* JADX INFO: renamed from: t */
        private static final String f39124t = Util.m33029t0(7);

        /* JADX INFO: renamed from: u */
        public static final Bundleable.Creator f39125u = new Bundleable.Creator() { // from class: androidx.media3.common.s
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.LocalConfiguration.m31997b(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final Uri f39126b;

        /* JADX INFO: renamed from: c */
        public final String f39127c;

        /* JADX INFO: renamed from: d */
        public final DrmConfiguration f39128d;

        /* JADX INFO: renamed from: f */
        public final AdsConfiguration f39129f;

        /* JADX INFO: renamed from: g */
        public final List f39130g;

        /* JADX INFO: renamed from: h */
        public final String f39131h;

        /* JADX INFO: renamed from: i */
        public final ImmutableList f39132i;

        /* JADX INFO: renamed from: j */
        public final List f39133j;

        /* JADX INFO: renamed from: k */
        public final Object f39134k;

        /* JADX INFO: renamed from: l */
        public final long f39135l;

        /* JADX WARN: Multi-variable type inference failed */
        private LocalConfiguration(Uri uri, String str, DrmConfiguration drmConfiguration, AdsConfiguration adsConfiguration, List list, String str2, ImmutableList immutableList, Object obj, long j3) {
            this.f39126b = uri;
            this.f39127c = str;
            this.f39128d = drmConfiguration;
            this.f39129f = adsConfiguration;
            this.f39130g = list;
            this.f39131h = str2;
            this.f39132i = immutableList;
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                builderM80202o.mo80186a(((SubtitleConfiguration) immutableList.get(i3)).m32009b().m32018j());
            }
            this.f39133j = builderM80202o.m80218m();
            this.f39134k = obj;
            this.f39135l = j3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static LocalConfiguration m31997b(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(f39119o);
            DrmConfiguration drmConfiguration = bundle2 == null ? null : (DrmConfiguration) DrmConfiguration.f39080v.fromBundle(bundle2);
            Bundle bundle3 = bundle.getBundle(f39120p);
            AdsConfiguration adsConfiguration = bundle3 != null ? (AdsConfiguration) AdsConfiguration.f39035f.fromBundle(bundle3) : null;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f39121q);
            ImmutableList immutableListM80208z = parcelableArrayList == null ? ImmutableList.m80208z() : BundleableUtil.m32663d(new Bundleable.Creator() { // from class: androidx.media3.common.t
                @Override // androidx.media3.common.Bundleable.Creator
                public final Bundleable fromBundle(Bundle bundle4) {
                    return StreamKey.m32347b(bundle4);
                }
            }, parcelableArrayList);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f39123s);
            return new LocalConfiguration((Uri) Assertions.m32644e((Uri) bundle.getParcelable(f39117m)), bundle.getString(f39118n), drmConfiguration, adsConfiguration, immutableListM80208z, bundle.getString(f39122r), parcelableArrayList2 == null ? ImmutableList.m80208z() : BundleableUtil.m32663d(SubtitleConfiguration.f39154q, parcelableArrayList2), null, bundle.getLong(f39124t, C16907C.TIME_UNSET));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LocalConfiguration)) {
                return false;
            }
            LocalConfiguration localConfiguration = (LocalConfiguration) obj;
            return this.f39126b.equals(localConfiguration.f39126b) && Util.m32981c(this.f39127c, localConfiguration.f39127c) && Util.m32981c(this.f39128d, localConfiguration.f39128d) && Util.m32981c(this.f39129f, localConfiguration.f39129f) && this.f39130g.equals(localConfiguration.f39130g) && Util.m32981c(this.f39131h, localConfiguration.f39131h) && this.f39132i.equals(localConfiguration.f39132i) && Util.m32981c(this.f39134k, localConfiguration.f39134k) && Util.m32981c(Long.valueOf(this.f39135l), Long.valueOf(localConfiguration.f39135l));
        }

        public int hashCode() {
            int iHashCode = this.f39126b.hashCode() * 31;
            String str = this.f39127c;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            DrmConfiguration drmConfiguration = this.f39128d;
            int iHashCode3 = (iHashCode2 + (drmConfiguration == null ? 0 : drmConfiguration.hashCode())) * 31;
            AdsConfiguration adsConfiguration = this.f39129f;
            int iHashCode4 = (((iHashCode3 + (adsConfiguration == null ? 0 : adsConfiguration.hashCode())) * 31) + this.f39130g.hashCode()) * 31;
            String str2 = this.f39131h;
            int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f39132i.hashCode()) * 31;
            Object obj = this.f39134k;
            return (int) ((((long) (iHashCode5 + (obj != null ? obj.hashCode() : 0))) * 31) + this.f39135l);
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f39117m, this.f39126b);
            String str = this.f39127c;
            if (str != null) {
                bundle.putString(f39118n, str);
            }
            DrmConfiguration drmConfiguration = this.f39128d;
            if (drmConfiguration != null) {
                bundle.putBundle(f39119o, drmConfiguration.toBundle());
            }
            AdsConfiguration adsConfiguration = this.f39129f;
            if (adsConfiguration != null) {
                bundle.putBundle(f39120p, adsConfiguration.toBundle());
            }
            if (!this.f39130g.isEmpty()) {
                bundle.putParcelableArrayList(f39121q, BundleableUtil.m32668i(this.f39130g));
            }
            String str2 = this.f39131h;
            if (str2 != null) {
                bundle.putString(f39122r, str2);
            }
            if (!this.f39132i.isEmpty()) {
                bundle.putParcelableArrayList(f39123s, BundleableUtil.m32668i(this.f39132i));
            }
            long j3 = this.f39135l;
            if (j3 != C16907C.TIME_UNSET) {
                bundle.putLong(f39124t, j3);
            }
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class RequestMetadata implements Bundleable {

        /* JADX INFO: renamed from: f */
        public static final RequestMetadata f39136f = new Builder().m32003d();

        /* JADX INFO: renamed from: g */
        private static final String f39137g = Util.m33029t0(0);

        /* JADX INFO: renamed from: h */
        private static final String f39138h = Util.m33029t0(1);

        /* JADX INFO: renamed from: i */
        private static final String f39139i = Util.m33029t0(2);

        /* JADX INFO: renamed from: j */
        public static final Bundleable.Creator f39140j = new Bundleable.Creator() { // from class: androidx.media3.common.u
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.RequestMetadata.m31999b(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final Uri f39141b;

        /* JADX INFO: renamed from: c */
        public final String f39142c;

        /* JADX INFO: renamed from: d */
        public final Bundle f39143d;

        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private Uri f39144a;

            /* JADX INFO: renamed from: b */
            private String f39145b;

            /* JADX INFO: renamed from: c */
            private Bundle f39146c;

            /* JADX INFO: renamed from: d */
            public RequestMetadata m32003d() {
                return new RequestMetadata(this);
            }

            /* JADX INFO: renamed from: e */
            public Builder m32004e(Bundle bundle) {
                this.f39146c = bundle;
                return this;
            }

            /* JADX INFO: renamed from: f */
            public Builder m32005f(Uri uri) {
                this.f39144a = uri;
                return this;
            }

            /* JADX INFO: renamed from: g */
            public Builder m32006g(String str) {
                this.f39145b = str;
                return this;
            }
        }

        private RequestMetadata(Builder builder) {
            this.f39141b = builder.f39144a;
            this.f39142c = builder.f39145b;
            this.f39143d = builder.f39146c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ RequestMetadata m31999b(Bundle bundle) {
            return new Builder().m32005f((Uri) bundle.getParcelable(f39137g)).m32006g(bundle.getString(f39138h)).m32004e(bundle.getBundle(f39139i)).m32003d();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RequestMetadata)) {
                return false;
            }
            RequestMetadata requestMetadata = (RequestMetadata) obj;
            return Util.m32981c(this.f39141b, requestMetadata.f39141b) && Util.m32981c(this.f39142c, requestMetadata.f39142c);
        }

        public int hashCode() {
            Uri uri = this.f39141b;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f39142c;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            Uri uri = this.f39141b;
            if (uri != null) {
                bundle.putParcelable(f39137g, uri);
            }
            String str = this.f39142c;
            if (str != null) {
                bundle.putString(f39138h, str);
            }
            Bundle bundle2 = this.f39143d;
            if (bundle2 != null) {
                bundle.putBundle(f39139i, bundle2);
            }
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @UnstableApi
    @Deprecated
    public static final class Subtitle extends SubtitleConfiguration {
        private Subtitle(SubtitleConfiguration.Builder builder) {
            super(builder);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class SubtitleConfiguration implements Bundleable {

        /* JADX INFO: renamed from: j */
        private static final String f39147j = Util.m33029t0(0);

        /* JADX INFO: renamed from: k */
        private static final String f39148k = Util.m33029t0(1);

        /* JADX INFO: renamed from: l */
        private static final String f39149l = Util.m33029t0(2);

        /* JADX INFO: renamed from: m */
        private static final String f39150m = Util.m33029t0(3);

        /* JADX INFO: renamed from: n */
        private static final String f39151n = Util.m33029t0(4);

        /* JADX INFO: renamed from: o */
        private static final String f39152o = Util.m33029t0(5);

        /* JADX INFO: renamed from: p */
        private static final String f39153p = Util.m33029t0(6);

        /* JADX INFO: renamed from: q */
        public static final Bundleable.Creator f39154q = new Bundleable.Creator() { // from class: androidx.media3.common.v
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return MediaItem.SubtitleConfiguration.m32008c(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final Uri f39155b;

        /* JADX INFO: renamed from: c */
        public final String f39156c;

        /* JADX INFO: renamed from: d */
        public final String f39157d;

        /* JADX INFO: renamed from: f */
        public final int f39158f;

        /* JADX INFO: renamed from: g */
        public final int f39159g;

        /* JADX INFO: renamed from: h */
        public final String f39160h;

        /* JADX INFO: renamed from: i */
        public final String f39161i;

        /* JADX INFO: loaded from: classes6.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private Uri f39162a;

            /* JADX INFO: renamed from: b */
            private String f39163b;

            /* JADX INFO: renamed from: c */
            private String f39164c;

            /* JADX INFO: renamed from: d */
            private int f39165d;

            /* JADX INFO: renamed from: e */
            private int f39166e;

            /* JADX INFO: renamed from: f */
            private String f39167f;

            /* JADX INFO: renamed from: g */
            private String f39168g;

            public Builder(Uri uri) {
                this.f39162a = uri;
            }

            private Builder(SubtitleConfiguration subtitleConfiguration) {
                this.f39162a = subtitleConfiguration.f39155b;
                this.f39163b = subtitleConfiguration.f39156c;
                this.f39164c = subtitleConfiguration.f39157d;
                this.f39165d = subtitleConfiguration.f39158f;
                this.f39166e = subtitleConfiguration.f39159g;
                this.f39167f = subtitleConfiguration.f39160h;
                this.f39168g = subtitleConfiguration.f39161i;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: j */
            public Subtitle m32018j() {
                return new Subtitle(this);
            }

            /* JADX INFO: renamed from: i */
            public SubtitleConfiguration m32019i() {
                return new SubtitleConfiguration(this);
            }

            /* JADX INFO: renamed from: k */
            public Builder m32020k(String str) {
                this.f39168g = str;
                return this;
            }

            /* JADX INFO: renamed from: l */
            public Builder m32021l(String str) {
                this.f39167f = str;
                return this;
            }

            /* JADX INFO: renamed from: m */
            public Builder m32022m(String str) {
                this.f39164c = str;
                return this;
            }

            /* JADX INFO: renamed from: n */
            public Builder m32023n(String str) {
                this.f39163b = str;
                return this;
            }

            /* JADX INFO: renamed from: o */
            public Builder m32024o(int i3) {
                this.f39166e = i3;
                return this;
            }

            /* JADX INFO: renamed from: p */
            public Builder m32025p(int i3) {
                this.f39165d = i3;
                return this;
            }
        }

        private SubtitleConfiguration(Builder builder) {
            this.f39155b = builder.f39162a;
            this.f39156c = builder.f39163b;
            this.f39157d = builder.f39164c;
            this.f39158f = builder.f39165d;
            this.f39159g = builder.f39166e;
            this.f39160h = builder.f39167f;
            this.f39161i = builder.f39168g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static SubtitleConfiguration m32008c(Bundle bundle) {
            Uri uri = (Uri) Assertions.m32644e((Uri) bundle.getParcelable(f39147j));
            String string = bundle.getString(f39148k);
            String string2 = bundle.getString(f39149l);
            int i3 = bundle.getInt(f39150m, 0);
            int i4 = bundle.getInt(f39151n, 0);
            String string3 = bundle.getString(f39152o);
            return new Builder(uri).m32023n(string).m32022m(string2).m32025p(i3).m32024o(i4).m32021l(string3).m32020k(bundle.getString(f39153p)).m32019i();
        }

        /* JADX INFO: renamed from: b */
        public Builder m32009b() {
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
            return this.f39155b.equals(subtitleConfiguration.f39155b) && Util.m32981c(this.f39156c, subtitleConfiguration.f39156c) && Util.m32981c(this.f39157d, subtitleConfiguration.f39157d) && this.f39158f == subtitleConfiguration.f39158f && this.f39159g == subtitleConfiguration.f39159g && Util.m32981c(this.f39160h, subtitleConfiguration.f39160h) && Util.m32981c(this.f39161i, subtitleConfiguration.f39161i);
        }

        public int hashCode() {
            int iHashCode = this.f39155b.hashCode() * 31;
            String str = this.f39156c;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f39157d;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f39158f) * 31) + this.f39159g) * 31;
            String str3 = this.f39160h;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f39161i;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f39147j, this.f39155b);
            String str = this.f39156c;
            if (str != null) {
                bundle.putString(f39148k, str);
            }
            String str2 = this.f39157d;
            if (str2 != null) {
                bundle.putString(f39149l, str2);
            }
            int i3 = this.f39158f;
            if (i3 != 0) {
                bundle.putInt(f39150m, i3);
            }
            int i4 = this.f39159g;
            if (i4 != 0) {
                bundle.putInt(f39151n, i4);
            }
            String str3 = this.f39160h;
            if (str3 != null) {
                bundle.putString(f39152o, str3);
            }
            String str4 = this.f39161i;
            if (str4 != null) {
                bundle.putString(f39153p, str4);
            }
            return bundle;
        }
    }

    private MediaItem(String str, ClippingProperties clippingProperties, LocalConfiguration localConfiguration, LiveConfiguration liveConfiguration, MediaMetadata mediaMetadata, RequestMetadata requestMetadata) {
        this.f39026b = str;
        this.f39027c = localConfiguration;
        this.f39028d = localConfiguration;
        this.f39029f = liveConfiguration;
        this.f39030g = mediaMetadata;
        this.f39031h = clippingProperties;
        this.f39032i = clippingProperties;
        this.f39033j = requestMetadata;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static MediaItem m31925c(Bundle bundle) {
        String str = (String) Assertions.m32644e(bundle.getString(f39019l, ""));
        Bundle bundle2 = bundle.getBundle(f39020m);
        LiveConfiguration liveConfiguration = bundle2 == null ? LiveConfiguration.f39100h : (LiveConfiguration) LiveConfiguration.f39106n.fromBundle(bundle2);
        Bundle bundle3 = bundle.getBundle(f39021n);
        MediaMetadata mediaMetadata = bundle3 == null ? MediaMetadata.f39171K : (MediaMetadata) MediaMetadata.f39205s0.fromBundle(bundle3);
        Bundle bundle4 = bundle.getBundle(f39022o);
        ClippingProperties clippingProperties = bundle4 == null ? ClippingProperties.f39071o : (ClippingProperties) ClippingConfiguration.f39060n.fromBundle(bundle4);
        Bundle bundle5 = bundle.getBundle(f39023p);
        RequestMetadata requestMetadata = bundle5 == null ? RequestMetadata.f39136f : (RequestMetadata) RequestMetadata.f39140j.fromBundle(bundle5);
        Bundle bundle6 = bundle.getBundle(f39024q);
        return new MediaItem(str, clippingProperties, bundle6 == null ? null : (LocalConfiguration) LocalConfiguration.f39125u.fromBundle(bundle6), liveConfiguration, mediaMetadata, requestMetadata);
    }

    /* JADX INFO: renamed from: d */
    public static MediaItem m31926d(Uri uri) {
        return new Builder().m31944j(uri).m31935a();
    }

    /* JADX INFO: renamed from: e */
    public static MediaItem m31927e(String str) {
        return new Builder().m31945k(str).m31935a();
    }

    /* JADX INFO: renamed from: f */
    private Bundle m31928f(boolean z2) {
        LocalConfiguration localConfiguration;
        Bundle bundle = new Bundle();
        if (!this.f39026b.equals("")) {
            bundle.putString(f39019l, this.f39026b);
        }
        if (!this.f39029f.equals(LiveConfiguration.f39100h)) {
            bundle.putBundle(f39020m, this.f39029f.toBundle());
        }
        if (!this.f39030g.equals(MediaMetadata.f39171K)) {
            bundle.putBundle(f39021n, this.f39030g.toBundle());
        }
        if (!this.f39031h.equals(ClippingConfiguration.f39054h)) {
            bundle.putBundle(f39022o, this.f39031h.toBundle());
        }
        if (!this.f39033j.equals(RequestMetadata.f39136f)) {
            bundle.putBundle(f39023p, this.f39033j.toBundle());
        }
        if (z2 && (localConfiguration = this.f39027c) != null) {
            bundle.putBundle(f39024q, localConfiguration.toBundle());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public Builder m31929b() {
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
        return Util.m32981c(this.f39026b, mediaItem.f39026b) && this.f39031h.equals(mediaItem.f39031h) && Util.m32981c(this.f39027c, mediaItem.f39027c) && Util.m32981c(this.f39029f, mediaItem.f39029f) && Util.m32981c(this.f39030g, mediaItem.f39030g) && Util.m32981c(this.f39033j, mediaItem.f39033j);
    }

    public int hashCode() {
        int iHashCode = this.f39026b.hashCode() * 31;
        LocalConfiguration localConfiguration = this.f39027c;
        return ((((((((iHashCode + (localConfiguration != null ? localConfiguration.hashCode() : 0)) * 31) + this.f39029f.hashCode()) * 31) + this.f39031h.hashCode()) * 31) + this.f39030g.hashCode()) * 31) + this.f39033j.hashCode();
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        return m31928f(false);
    }
}
