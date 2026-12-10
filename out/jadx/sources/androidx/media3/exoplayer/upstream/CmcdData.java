package androidx.media3.exoplayer.upstream;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import com.google.common.base.Joiner;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.UnmodifiableIterator;
import com.json.C12918ad;
import com.json.C14170v8;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class CmcdData {

    /* JADX INFO: renamed from: f */
    private static final Joiner f43377f = Joiner.m79244i(StringUtils.COMMA);

    /* JADX INFO: renamed from: a */
    private final CmcdObject f43378a;

    /* JADX INFO: renamed from: b */
    private final CmcdRequest f43379b;

    /* JADX INFO: renamed from: c */
    private final CmcdSession f43380c;

    /* JADX INFO: renamed from: d */
    private final CmcdStatus f43381d;

    /* JADX INFO: renamed from: e */
    private final int f43382e;

    /* JADX INFO: loaded from: classes4.dex */
    private static final class CmcdObject {

        /* JADX INFO: renamed from: a */
        public final int f43383a;

        /* JADX INFO: renamed from: b */
        public final int f43384b;

        /* JADX INFO: renamed from: c */
        public final long f43385c;

        /* JADX INFO: renamed from: d */
        public final String f43386d;

        /* JADX INFO: renamed from: e */
        public final ImmutableList f43387e;

        /* JADX INFO: loaded from: classes13.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: d */
            private String f43391d;

            /* JADX INFO: renamed from: a */
            private int f43388a = -2147483647;

            /* JADX INFO: renamed from: b */
            private int f43389b = -2147483647;

            /* JADX INFO: renamed from: c */
            private long f43390c = C16907C.TIME_UNSET;

            /* JADX INFO: renamed from: e */
            private ImmutableList f43392e = ImmutableList.m80208z();

            /* JADX INFO: renamed from: f */
            public CmcdObject m36704f() {
                return new CmcdObject(this);
            }

            /* JADX INFO: renamed from: g */
            public Builder m36705g(int i3) {
                Assertions.m32640a(i3 >= 0 || i3 == -2147483647);
                this.f43388a = i3;
                return this;
            }

            /* JADX INFO: renamed from: h */
            public Builder m36706h(List list) {
                this.f43392e = ImmutableList.m80205u(list);
                return this;
            }

            /* JADX INFO: renamed from: i */
            public Builder m36707i(long j3) {
                Assertions.m32640a(j3 >= 0 || j3 == C16907C.TIME_UNSET);
                this.f43390c = j3;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public Builder m36708j(String str) {
                this.f43391d = str;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public Builder m36709k(int i3) {
                Assertions.m32640a(i3 >= 0 || i3 == -2147483647);
                this.f43389b = i3;
                return this;
            }
        }

        private CmcdObject(Builder builder) {
            this.f43383a = builder.f43388a;
            this.f43384b = builder.f43389b;
            this.f43385c = builder.f43390c;
            this.f43386d = builder.f43391d;
            this.f43387e = builder.f43392e;
        }

        /* JADX INFO: renamed from: a */
        public void m36698a(ArrayListMultimap arrayListMultimap) {
            ArrayList arrayList = new ArrayList();
            if (this.f43383a != -2147483647) {
                arrayList.add("br=" + this.f43383a);
            }
            if (this.f43384b != -2147483647) {
                arrayList.add("tb=" + this.f43384b);
            }
            if (this.f43385c != C16907C.TIME_UNSET) {
                arrayList.add("d=" + this.f43385c);
            }
            if (!TextUtils.isEmpty(this.f43386d)) {
                arrayList.add("ot=" + this.f43386d);
            }
            arrayList.addAll(this.f43387e);
            if (arrayList.isEmpty()) {
                return;
            }
            arrayListMultimap.mo79692i("CMCD-Object", arrayList);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class CmcdRequest {

        /* JADX INFO: renamed from: a */
        public final long f43393a;

        /* JADX INFO: renamed from: b */
        public final long f43394b;

        /* JADX INFO: renamed from: c */
        public final long f43395c;

        /* JADX INFO: renamed from: d */
        public final boolean f43396d;

        /* JADX INFO: renamed from: e */
        public final String f43397e;

        /* JADX INFO: renamed from: f */
        public final String f43398f;

        /* JADX INFO: renamed from: g */
        public final ImmutableList f43399g;

        /* JADX INFO: loaded from: classes8.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: d */
            private boolean f43403d;

            /* JADX INFO: renamed from: e */
            private String f43404e;

            /* JADX INFO: renamed from: f */
            private String f43405f;

            /* JADX INFO: renamed from: a */
            private long f43400a = C16907C.TIME_UNSET;

            /* JADX INFO: renamed from: b */
            private long f43401b = -2147483647L;

            /* JADX INFO: renamed from: c */
            private long f43402c = C16907C.TIME_UNSET;

            /* JADX INFO: renamed from: g */
            private ImmutableList f43406g = ImmutableList.m80208z();

            /* JADX INFO: renamed from: h */
            public CmcdRequest m36718h() {
                return new CmcdRequest(this);
            }

            /* JADX INFO: renamed from: i */
            public Builder m36719i(long j3) {
                Assertions.m32640a(j3 >= 0 || j3 == C16907C.TIME_UNSET);
                this.f43400a = ((j3 + 50) / 100) * 100;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public Builder m36720j(List list) {
                this.f43406g = ImmutableList.m80205u(list);
                return this;
            }

            /* JADX INFO: renamed from: k */
            public Builder m36721k(long j3) {
                Assertions.m32640a(j3 >= 0 || j3 == C16907C.TIME_UNSET);
                this.f43402c = ((j3 + 50) / 100) * 100;
                return this;
            }

            /* JADX INFO: renamed from: l */
            public Builder m36722l(long j3) {
                Assertions.m32640a(j3 >= 0 || j3 == -2147483647L);
                this.f43401b = ((j3 + 50) / 100) * 100;
                return this;
            }

            /* JADX INFO: renamed from: m */
            public Builder m36723m(String str) {
                this.f43404e = str == null ? null : Uri.encode(str);
                return this;
            }

            /* JADX INFO: renamed from: n */
            public Builder m36724n(String str) {
                this.f43405f = str;
                return this;
            }

            /* JADX INFO: renamed from: o */
            public Builder m36725o(boolean z2) {
                this.f43403d = z2;
                return this;
            }
        }

        private CmcdRequest(Builder builder) {
            this.f43393a = builder.f43400a;
            this.f43394b = builder.f43401b;
            this.f43395c = builder.f43402c;
            this.f43396d = builder.f43403d;
            this.f43397e = builder.f43404e;
            this.f43398f = builder.f43405f;
            this.f43399g = builder.f43406g;
        }

        /* JADX INFO: renamed from: a */
        public void m36710a(ArrayListMultimap arrayListMultimap) {
            ArrayList arrayList = new ArrayList();
            if (this.f43393a != C16907C.TIME_UNSET) {
                arrayList.add("bl=" + this.f43393a);
            }
            if (this.f43394b != -2147483647L) {
                arrayList.add("mtp=" + this.f43394b);
            }
            if (this.f43395c != C16907C.TIME_UNSET) {
                arrayList.add("dl=" + this.f43395c);
            }
            if (this.f43396d) {
                arrayList.add("su");
            }
            if (!TextUtils.isEmpty(this.f43397e)) {
                arrayList.add(Util.m32927C("%s=\"%s\"", "nor", this.f43397e));
            }
            if (!TextUtils.isEmpty(this.f43398f)) {
                arrayList.add(Util.m32927C("%s=\"%s\"", "nrr", this.f43398f));
            }
            arrayList.addAll(this.f43399g);
            if (arrayList.isEmpty()) {
                return;
            }
            arrayListMultimap.mo79692i("CMCD-Request", arrayList);
        }
    }

    private static final class CmcdSession {

        /* JADX INFO: renamed from: a */
        public final String f43407a;

        /* JADX INFO: renamed from: b */
        public final String f43408b;

        /* JADX INFO: renamed from: c */
        public final String f43409c;

        /* JADX INFO: renamed from: d */
        public final String f43410d;

        /* JADX INFO: renamed from: e */
        public final float f43411e;

        /* JADX INFO: renamed from: f */
        public final ImmutableList f43412f;

        /* JADX INFO: loaded from: classes10.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private String f43413a;

            /* JADX INFO: renamed from: b */
            private String f43414b;

            /* JADX INFO: renamed from: c */
            private String f43415c;

            /* JADX INFO: renamed from: d */
            private String f43416d;

            /* JADX INFO: renamed from: e */
            private float f43417e;

            /* JADX INFO: renamed from: f */
            private ImmutableList f43418f = ImmutableList.m80208z();

            /* JADX INFO: renamed from: g */
            public CmcdSession m36733g() {
                return new CmcdSession(this);
            }

            /* JADX INFO: renamed from: h */
            public Builder m36734h(String str) {
                Assertions.m32640a(str == null || str.length() <= 64);
                this.f43413a = str;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public Builder m36735i(List list) {
                this.f43418f = ImmutableList.m80205u(list);
                return this;
            }

            /* JADX INFO: renamed from: j */
            public Builder m36736j(float f3) {
                Assertions.m32640a(f3 > 0.0f || f3 == -3.4028235E38f);
                this.f43417e = f3;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public Builder m36737k(String str) {
                Assertions.m32640a(str == null || str.length() <= 64);
                this.f43414b = str;
                return this;
            }

            /* JADX INFO: renamed from: l */
            public Builder m36738l(String str) {
                this.f43416d = str;
                return this;
            }

            /* JADX INFO: renamed from: m */
            public Builder m36739m(String str) {
                this.f43415c = str;
                return this;
            }
        }

        private CmcdSession(Builder builder) {
            this.f43407a = builder.f43413a;
            this.f43408b = builder.f43414b;
            this.f43409c = builder.f43415c;
            this.f43410d = builder.f43416d;
            this.f43411e = builder.f43417e;
            this.f43412f = builder.f43418f;
        }

        /* JADX INFO: renamed from: a */
        public void m36726a(ArrayListMultimap arrayListMultimap) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.f43407a)) {
                arrayList.add(Util.m32927C("%s=\"%s\"", BidResponsedEx.KEY_CID, this.f43407a));
            }
            if (!TextUtils.isEmpty(this.f43408b)) {
                arrayList.add(Util.m32927C("%s=\"%s\"", C12918ad.f95408L0, this.f43408b));
            }
            if (!TextUtils.isEmpty(this.f43409c)) {
                arrayList.add("sf=" + this.f43409c);
            }
            if (!TextUtils.isEmpty(this.f43410d)) {
                arrayList.add("st=" + this.f43410d);
            }
            float f3 = this.f43411e;
            if (f3 != -3.4028235E38f && f3 != 1.0f) {
                arrayList.add(Util.m32927C("%s=%.2f", "pr", Float.valueOf(f3)));
            }
            arrayList.addAll(this.f43412f);
            if (arrayList.isEmpty()) {
                return;
            }
            arrayListMultimap.mo79692i("CMCD-Session", arrayList);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class CmcdStatus {

        /* JADX INFO: renamed from: a */
        public final int f43419a;

        /* JADX INFO: renamed from: b */
        public final boolean f43420b;

        /* JADX INFO: renamed from: c */
        public final ImmutableList f43421c;

        /* JADX INFO: loaded from: classes11.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: b */
            private boolean f43423b;

            /* JADX INFO: renamed from: a */
            private int f43422a = -2147483647;

            /* JADX INFO: renamed from: c */
            private ImmutableList f43424c = ImmutableList.m80208z();

            /* JADX INFO: renamed from: d */
            public CmcdStatus m36744d() {
                return new CmcdStatus(this);
            }

            /* JADX INFO: renamed from: e */
            public Builder m36745e(boolean z2) {
                this.f43423b = z2;
                return this;
            }

            /* JADX INFO: renamed from: f */
            public Builder m36746f(List list) {
                this.f43424c = ImmutableList.m80205u(list);
                return this;
            }

            /* JADX INFO: renamed from: g */
            public Builder m36747g(int i3) {
                Assertions.m32640a(i3 >= 0 || i3 == -2147483647);
                if (i3 != -2147483647) {
                    i3 = ((i3 + 50) / 100) * 100;
                }
                this.f43422a = i3;
                return this;
            }
        }

        private CmcdStatus(Builder builder) {
            this.f43419a = builder.f43422a;
            this.f43420b = builder.f43423b;
            this.f43421c = builder.f43424c;
        }

        /* JADX INFO: renamed from: a */
        public void m36740a(ArrayListMultimap arrayListMultimap) {
            ArrayList arrayList = new ArrayList();
            if (this.f43419a != -2147483647) {
                arrayList.add("rtp=" + this.f43419a);
            }
            if (this.f43420b) {
                arrayList.add("bs");
            }
            arrayList.addAll(this.f43421c);
            if (arrayList.isEmpty()) {
                return;
            }
            arrayListMultimap.mo79692i("CMCD-Status", arrayList);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Factory {

        /* JADX INFO: renamed from: m */
        private static final Pattern f43425m = Pattern.compile("[a-zA-Z0-9]+(-[a-zA-Z0-9]+)+");

        /* JADX INFO: renamed from: a */
        private final CmcdConfiguration f43426a;

        /* JADX INFO: renamed from: b */
        private final ExoTrackSelection f43427b;

        /* JADX INFO: renamed from: c */
        private final long f43428c;

        /* JADX INFO: renamed from: d */
        private final float f43429d;

        /* JADX INFO: renamed from: e */
        private final String f43430e;

        /* JADX INFO: renamed from: f */
        private final boolean f43431f;

        /* JADX INFO: renamed from: g */
        private final boolean f43432g;

        /* JADX INFO: renamed from: h */
        private final boolean f43433h;

        /* JADX INFO: renamed from: i */
        private long f43434i;

        /* JADX INFO: renamed from: j */
        private String f43435j;

        /* JADX INFO: renamed from: k */
        private String f43436k;

        /* JADX INFO: renamed from: l */
        private String f43437l;

        public Factory(CmcdConfiguration cmcdConfiguration, ExoTrackSelection exoTrackSelection, long j3, float f3, String str, boolean z2, boolean z3, boolean z4) {
            Assertions.m32640a(j3 >= 0);
            Assertions.m32640a(f3 > 0.0f);
            this.f43426a = cmcdConfiguration;
            this.f43427b = exoTrackSelection;
            this.f43428c = j3;
            this.f43429d = f3;
            this.f43430e = str;
            this.f43431f = z2;
            this.f43432g = z3;
            this.f43433h = z4;
            this.f43434i = C16907C.TIME_UNSET;
        }

        /* JADX INFO: renamed from: b */
        private boolean m36748b() {
            String str = this.f43435j;
            return str != null && str.equals("i");
        }

        /* JADX INFO: renamed from: c */
        public static String m36749c(ExoTrackSelection exoTrackSelection) {
            Assertions.m32640a(exoTrackSelection != null);
            int iM32123k = MimeTypes.m32123k(exoTrackSelection.getSelectedFormat().f38947n);
            if (iM32123k == -1) {
                iM32123k = MimeTypes.m32123k(exoTrackSelection.getSelectedFormat().f38946m);
            }
            if (iM32123k == 1) {
                return "a";
            }
            if (iM32123k == 2) {
                return "v";
            }
            return null;
        }

        /* JADX INFO: renamed from: h */
        private void m36750h(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Assertions.m32646g(f43425m.matcher(Util.m32977a1((String) it.next(), C14170v8.i.f104242b)[0]).matches());
            }
        }

        /* JADX INFO: renamed from: a */
        public CmcdData m36751a() {
            ImmutableListMultimap immutableListMultimapMo36695b = this.f43426a.f43375c.mo36695b();
            UnmodifiableIterator it = immutableListMultimapMo36695b.keySet().iterator();
            while (it.hasNext()) {
                m36750h(immutableListMultimapMo36695b.get((String) it.next()));
            }
            int iM33005k = Util.m33005k(this.f43427b.getSelectedFormat().f38943j, 1000);
            CmcdObject.Builder builder = new CmcdObject.Builder();
            if (!m36748b()) {
                if (this.f43426a.m36676a()) {
                    builder.m36705g(iM33005k);
                }
                if (this.f43426a.m36692q()) {
                    TrackGroup trackGroup = this.f43427b.getTrackGroup();
                    int iMax = this.f43427b.getSelectedFormat().f38943j;
                    for (int i3 = 0; i3 < trackGroup.f39523b; i3++) {
                        iMax = Math.max(iMax, trackGroup.m32404c(i3).f38943j);
                    }
                    builder.m36709k(Util.m33005k(iMax, 1000));
                }
                if (this.f43426a.m36685j()) {
                    builder.m36707i(Util.m33016n1(this.f43434i));
                }
            }
            if (this.f43426a.m36686k()) {
                builder.m36708j(this.f43435j);
            }
            if (immutableListMultimapMo36695b.containsKey("CMCD-Object")) {
                builder.m36706h(immutableListMultimapMo36695b.get("CMCD-Object"));
            }
            CmcdRequest.Builder builder2 = new CmcdRequest.Builder();
            if (!m36748b() && this.f43426a.m36677b()) {
                builder2.m36719i(Util.m33016n1(this.f43428c));
            }
            if (this.f43426a.m36682g() && this.f43427b.mo36044a() != -2147483647L) {
                builder2.m36722l(Util.m33008l(this.f43427b.mo36044a(), 1000L));
            }
            if (this.f43426a.m36680e()) {
                builder2.m36721k(Util.m33016n1((long) (this.f43428c / this.f43429d)));
            }
            if (this.f43426a.m36689n()) {
                builder2.m36725o(this.f43432g || this.f43433h);
            }
            if (this.f43426a.m36683h()) {
                builder2.m36723m(this.f43436k);
            }
            if (this.f43426a.m36684i()) {
                builder2.m36724n(this.f43437l);
            }
            if (immutableListMultimapMo36695b.containsKey("CMCD-Request")) {
                builder2.m36720j(immutableListMultimapMo36695b.get("CMCD-Request"));
            }
            CmcdSession.Builder builder3 = new CmcdSession.Builder();
            if (this.f43426a.m36679d()) {
                builder3.m36734h(this.f43426a.f43374b);
            }
            if (this.f43426a.m36688m()) {
                builder3.m36737k(this.f43426a.f43373a);
            }
            if (this.f43426a.m36691p()) {
                builder3.m36739m(this.f43430e);
            }
            if (this.f43426a.m36690o()) {
                builder3.m36738l(this.f43431f ? "l" : "v");
            }
            if (this.f43426a.m36687l()) {
                builder3.m36736j(this.f43429d);
            }
            if (immutableListMultimapMo36695b.containsKey("CMCD-Session")) {
                builder3.m36735i(immutableListMultimapMo36695b.get("CMCD-Session"));
            }
            CmcdStatus.Builder builder4 = new CmcdStatus.Builder();
            if (this.f43426a.m36681f()) {
                builder4.m36747g(this.f43426a.f43375c.mo36696c(iM33005k));
            }
            if (this.f43426a.m36678c()) {
                builder4.m36745e(this.f43432g);
            }
            if (immutableListMultimapMo36695b.containsKey("CMCD-Status")) {
                builder4.m36746f(immutableListMultimapMo36695b.get("CMCD-Status"));
            }
            return new CmcdData(builder.m36704f(), builder2.m36718h(), builder3.m36733g(), builder4.m36744d(), this.f43426a.f43376d);
        }

        /* JADX INFO: renamed from: d */
        public Factory m36752d(long j3) {
            Assertions.m32640a(j3 >= 0);
            this.f43434i = j3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Factory m36753e(String str) {
            this.f43436k = str;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Factory m36754f(String str) {
            this.f43437l = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Factory m36755g(String str) {
            this.f43435j = str;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ObjectType {
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamType {
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamingFormat {
    }

    private CmcdData(CmcdObject cmcdObject, CmcdRequest cmcdRequest, CmcdSession cmcdSession, CmcdStatus cmcdStatus, int i3) {
        this.f43378a = cmcdObject;
        this.f43379b = cmcdRequest;
        this.f43380c = cmcdSession;
        this.f43381d = cmcdStatus;
        this.f43382e = i3;
    }

    /* JADX INFO: renamed from: a */
    public DataSpec m36697a(DataSpec dataSpec) {
        ArrayListMultimap arrayListMultimapM79731I = ArrayListMultimap.m79731I();
        this.f43378a.m36698a(arrayListMultimapM79731I);
        this.f43379b.m36710a(arrayListMultimapM79731I);
        this.f43380c.m36726a(arrayListMultimapM79731I);
        this.f43381d.m36740a(arrayListMultimapM79731I);
        if (this.f43382e != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListMultimapM79731I.mo79621x().values().iterator();
            while (it.hasNext()) {
                arrayList.addAll((Collection) it.next());
            }
            Collections.sort(arrayList);
            return dataSpec.m33124a().m33138i(dataSpec.f40074a.buildUpon().appendQueryParameter("CMCD", Uri.encode(f43377f.m79248e(arrayList))).build()).m33130a();
        }
        ImmutableMap.Builder builderM80231a = ImmutableMap.m80231a();
        for (String str : arrayListMultimapM79731I.keySet()) {
            List listMo80227s = arrayListMultimapM79731I.mo80227s((Object) str);
            Collections.sort(listMo80227s);
            builderM80231a.mo80170g(str, f43377f.m79248e(listMo80227s));
        }
        return dataSpec.m33129g(builderM80231a.mo80169d());
    }
}
