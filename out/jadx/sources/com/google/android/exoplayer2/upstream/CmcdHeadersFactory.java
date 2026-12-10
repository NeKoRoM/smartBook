package com.google.android.exoplayer2.upstream;

import android.text.TextUtils;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import com.json.C12918ad;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class CmcdHeadersFactory {

    /* JADX INFO: renamed from: a */
    private final CmcdConfiguration f79980a;

    /* JADX INFO: renamed from: b */
    private final ExoTrackSelection f79981b;

    /* JADX INFO: renamed from: c */
    private final long f79982c;

    /* JADX INFO: renamed from: d */
    private final String f79983d;

    /* JADX INFO: renamed from: e */
    private final boolean f79984e;

    /* JADX INFO: renamed from: f */
    private long f79985f;

    /* JADX INFO: renamed from: g */
    private String f79986g;

    /* JADX INFO: loaded from: classes4.dex */
    private static final class CmcdObject {

        /* JADX INFO: renamed from: a */
        public final int f79987a;

        /* JADX INFO: renamed from: b */
        public final int f79988b;

        /* JADX INFO: renamed from: c */
        public final long f79989c;

        /* JADX INFO: renamed from: d */
        public final String f79990d;

        /* JADX INFO: renamed from: e */
        public final String f79991e;

        /* JADX INFO: loaded from: classes11.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private int f79992a = -2147483647;

            /* JADX INFO: renamed from: b */
            private int f79993b = -2147483647;

            /* JADX INFO: renamed from: c */
            private long f79994c = C16907C.TIME_UNSET;

            /* JADX INFO: renamed from: d */
            private String f79995d;

            /* JADX INFO: renamed from: e */
            private String f79996e;

            /* JADX INFO: renamed from: f */
            public CmcdObject m73250f() {
                return new CmcdObject(this);
            }

            /* JADX INFO: renamed from: g */
            public Builder m73251g(int i3) {
                this.f79992a = i3;
                return this;
            }

            /* JADX INFO: renamed from: h */
            public Builder m73252h(String str) {
                this.f79996e = str;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public Builder m73253i(long j3) {
                Assertions.m73582a(j3 >= 0);
                this.f79994c = j3;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public Builder m73254j(String str) {
                this.f79995d = str;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public Builder m73255k(int i3) {
                this.f79993b = i3;
                return this;
            }
        }

        private CmcdObject(Builder builder) {
            this.f79987a = builder.f79992a;
            this.f79988b = builder.f79993b;
            this.f79989c = builder.f79994c;
            this.f79990d = builder.f79995d;
            this.f79991e = builder.f79996e;
        }

        /* JADX INFO: renamed from: a */
        public void m73244a(ImmutableMap.Builder builder) {
            StringBuilder sb = new StringBuilder();
            int i3 = this.f79987a;
            if (i3 != -2147483647) {
                sb.append(Util.m73963D("%s=%d,", TtmlNode.TAG_BR, Integer.valueOf(i3)));
            }
            int i4 = this.f79988b;
            if (i4 != -2147483647) {
                sb.append(Util.m73963D("%s=%d,", "tb", Integer.valueOf(i4)));
            }
            long j3 = this.f79989c;
            if (j3 != C16907C.TIME_UNSET) {
                sb.append(Util.m73963D("%s=%d,", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, Long.valueOf(j3)));
            }
            if (!TextUtils.isEmpty(this.f79990d)) {
                sb.append(Util.m73963D("%s=%s,", "ot", this.f79990d));
            }
            if (!TextUtils.isEmpty(this.f79991e)) {
                sb.append(Util.m73963D("%s,", this.f79991e));
            }
            if (sb.length() == 0) {
                return;
            }
            sb.setLength(sb.length() - 1);
            builder.mo80170g("CMCD-Object", sb.toString());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class CmcdRequest {

        /* JADX INFO: renamed from: a */
        public final long f79997a;

        /* JADX INFO: renamed from: b */
        public final long f79998b;

        /* JADX INFO: renamed from: c */
        public final String f79999c;

        /* JADX INFO: loaded from: classes.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private long f80000a = C16907C.TIME_UNSET;

            /* JADX INFO: renamed from: b */
            private long f80001b = Long.MIN_VALUE;

            /* JADX INFO: renamed from: c */
            private String f80002c;

            /* JADX INFO: renamed from: d */
            public CmcdRequest m73260d() {
                return new CmcdRequest(this);
            }

            /* JADX INFO: renamed from: e */
            public Builder m73261e(long j3) {
                Assertions.m73582a(j3 >= 0);
                this.f80000a = ((j3 + 50) / 100) * 100;
                return this;
            }

            /* JADX INFO: renamed from: f */
            public Builder m73262f(String str) {
                this.f80002c = str;
                return this;
            }

            /* JADX INFO: renamed from: g */
            public Builder m73263g(long j3) {
                Assertions.m73582a(j3 >= 0);
                this.f80001b = ((j3 + 50) / 100) * 100;
                return this;
            }
        }

        private CmcdRequest(Builder builder) {
            this.f79997a = builder.f80000a;
            this.f79998b = builder.f80001b;
            this.f79999c = builder.f80002c;
        }

        /* JADX INFO: renamed from: a */
        public void m73256a(ImmutableMap.Builder builder) {
            StringBuilder sb = new StringBuilder();
            long j3 = this.f79997a;
            if (j3 != C16907C.TIME_UNSET) {
                sb.append(Util.m73963D("%s=%d,", "bl", Long.valueOf(j3)));
            }
            long j4 = this.f79998b;
            if (j4 != Long.MIN_VALUE) {
                sb.append(Util.m73963D("%s=%d,", "mtp", Long.valueOf(j4)));
            }
            if (!TextUtils.isEmpty(this.f79999c)) {
                sb.append(Util.m73963D("%s,", this.f79999c));
            }
            if (sb.length() == 0) {
                return;
            }
            sb.setLength(sb.length() - 1);
            builder.mo80170g("CMCD-Request", sb.toString());
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class CmcdSession {

        /* JADX INFO: renamed from: a */
        public final String f80003a;

        /* JADX INFO: renamed from: b */
        public final String f80004b;

        /* JADX INFO: renamed from: c */
        public final String f80005c;

        /* JADX INFO: renamed from: d */
        public final String f80006d;

        /* JADX INFO: renamed from: e */
        public final String f80007e;

        /* JADX INFO: loaded from: classes2.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private String f80008a;

            /* JADX INFO: renamed from: b */
            private String f80009b;

            /* JADX INFO: renamed from: c */
            private String f80010c;

            /* JADX INFO: renamed from: d */
            private String f80011d;

            /* JADX INFO: renamed from: e */
            private String f80012e;

            /* JADX INFO: renamed from: f */
            public CmcdSession m73270f() {
                return new CmcdSession(this);
            }

            /* JADX INFO: renamed from: g */
            public Builder m73271g(String str) {
                Assertions.m73582a(str == null || str.length() <= 64);
                this.f80008a = str;
                return this;
            }

            /* JADX INFO: renamed from: h */
            public Builder m73272h(String str) {
                this.f80012e = str;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public Builder m73273i(String str) {
                Assertions.m73582a(str == null || str.length() <= 64);
                this.f80009b = str;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public Builder m73274j(String str) {
                this.f80011d = str;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public Builder m73275k(String str) {
                this.f80010c = str;
                return this;
            }
        }

        private CmcdSession(Builder builder) {
            this.f80003a = builder.f80008a;
            this.f80004b = builder.f80009b;
            this.f80005c = builder.f80010c;
            this.f80006d = builder.f80011d;
            this.f80007e = builder.f80012e;
        }

        /* JADX INFO: renamed from: a */
        public void m73264a(ImmutableMap.Builder builder) {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(this.f80003a)) {
                sb.append(Util.m73963D("%s=\"%s\",", BidResponsedEx.KEY_CID, this.f80003a));
            }
            if (!TextUtils.isEmpty(this.f80004b)) {
                sb.append(Util.m73963D("%s=\"%s\",", C12918ad.f95408L0, this.f80004b));
            }
            if (!TextUtils.isEmpty(this.f80005c)) {
                sb.append(Util.m73963D("%s=%s,", "sf", this.f80005c));
            }
            if (!TextUtils.isEmpty(this.f80006d)) {
                sb.append(Util.m73963D("%s=%s,", "st", this.f80006d));
            }
            if (!TextUtils.isEmpty(this.f80007e)) {
                sb.append(Util.m73963D("%s,", this.f80007e));
            }
            if (sb.length() == 0) {
                return;
            }
            sb.setLength(sb.length() - 1);
            builder.mo80170g("CMCD-Session", sb.toString());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class CmcdStatus {

        /* JADX INFO: renamed from: a */
        public final int f80013a;

        /* JADX INFO: renamed from: b */
        public final String f80014b;

        /* JADX INFO: loaded from: classes9.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private int f80015a = -2147483647;

            /* JADX INFO: renamed from: b */
            private String f80016b;

            /* JADX INFO: renamed from: c */
            public CmcdStatus m73279c() {
                return new CmcdStatus(this);
            }

            /* JADX INFO: renamed from: d */
            public Builder m73280d(String str) {
                this.f80016b = str;
                return this;
            }

            /* JADX INFO: renamed from: e */
            public Builder m73281e(int i3) {
                Assertions.m73582a(i3 == -2147483647 || i3 >= 0);
                if (i3 != -2147483647) {
                    i3 = ((i3 + 50) / 100) * 100;
                }
                this.f80015a = i3;
                return this;
            }
        }

        private CmcdStatus(Builder builder) {
            this.f80013a = builder.f80015a;
            this.f80014b = builder.f80016b;
        }

        /* JADX INFO: renamed from: a */
        public void m73276a(ImmutableMap.Builder builder) {
            StringBuilder sb = new StringBuilder();
            int i3 = this.f80013a;
            if (i3 != -2147483647) {
                sb.append(Util.m73963D("%s=%d,", "rtp", Integer.valueOf(i3)));
            }
            if (!TextUtils.isEmpty(this.f80014b)) {
                sb.append(Util.m73963D("%s,", this.f80014b));
            }
            if (sb.length() == 0) {
                return;
            }
            sb.setLength(sb.length() - 1);
            builder.mo80170g("CMCD-Status", sb.toString());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ObjectType {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamType {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamingFormat {
    }

    public CmcdHeadersFactory(CmcdConfiguration cmcdConfiguration, ExoTrackSelection exoTrackSelection, long j3, String str, boolean z2) {
        Assertions.m73582a(j3 >= 0);
        this.f79980a = cmcdConfiguration;
        this.f79981b = exoTrackSelection;
        this.f79982c = j3;
        this.f79983d = str;
        this.f79984e = z2;
        this.f79985f = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: b */
    private boolean m73239b() {
        String str = this.f79986g;
        return str != null && str.equals("i");
    }

    /* JADX INFO: renamed from: c */
    public static String m73240c(ExoTrackSelection exoTrackSelection) {
        Assertions.m73582a(exoTrackSelection != null);
        int iM73774k = MimeTypes.m73774k(exoTrackSelection.getSelectedFormat().f73597n);
        if (iM73774k == -1) {
            iM73774k = MimeTypes.m73774k(exoTrackSelection.getSelectedFormat().f73596m);
        }
        if (iM73774k == 1) {
            return "a";
        }
        if (iM73774k == 2) {
            return "v";
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public ImmutableMap m73241a() {
        ImmutableMap immutableMapMo73237b = this.f79980a.f79979c.mo73237b();
        int iM74040l = Util.m74040l(this.f79981b.getSelectedFormat().f73593j, 1000);
        CmcdObject.Builder builderM73252h = new CmcdObject.Builder().m73252h((String) immutableMapMo73237b.get("CMCD-Object"));
        if (!m73239b()) {
            if (this.f79980a.m73224a()) {
                builderM73252h.m73251g(iM74040l);
            }
            if (this.f79980a.m73234k()) {
                TrackGroup trackGroup = this.f79981b.getTrackGroup();
                int iMax = this.f79981b.getSelectedFormat().f73593j;
                for (int i3 = 0; i3 < trackGroup.f77296b; i3++) {
                    iMax = Math.max(iMax, trackGroup.m71032c(i3).f73593j);
                }
                builderM73252h.m73255k(Util.m74040l(iMax, 1000));
            }
            if (this.f79980a.m73229f()) {
                long j3 = this.f79985f;
                if (j3 != C16907C.TIME_UNSET) {
                    builderM73252h.m73253i(j3 / 1000);
                }
            }
        }
        if (this.f79980a.m73230g()) {
            builderM73252h.m73254j(this.f79986g);
        }
        CmcdRequest.Builder builderM73262f = new CmcdRequest.Builder().m73262f((String) immutableMapMo73237b.get("CMCD-Request"));
        if (!m73239b() && this.f79980a.m73225b()) {
            builderM73262f.m73261e(this.f79982c / 1000);
        }
        if (this.f79980a.m73228e() && this.f79981b.mo70845a() != Long.MIN_VALUE) {
            builderM73262f.m73263g(Util.m74042m(this.f79981b.mo70845a(), 1000L));
        }
        CmcdSession.Builder builderM73272h = new CmcdSession.Builder().m73272h((String) immutableMapMo73237b.get("CMCD-Session"));
        if (this.f79980a.m73226c()) {
            builderM73272h.m73271g(this.f79980a.f79978b);
        }
        if (this.f79980a.m73231h()) {
            builderM73272h.m73273i(this.f79980a.f79977a);
        }
        if (this.f79980a.m73233j()) {
            builderM73272h.m73275k(this.f79983d);
        }
        if (this.f79980a.m73232i()) {
            builderM73272h.m73274j(this.f79984e ? "l" : "v");
        }
        CmcdStatus.Builder builderM73280d = new CmcdStatus.Builder().m73280d((String) immutableMapMo73237b.get("CMCD-Status"));
        if (this.f79980a.m73227d()) {
            builderM73280d.m73281e(this.f79980a.f79979c.mo73238c(iM74040l));
        }
        ImmutableMap.Builder builderM80231a = ImmutableMap.m80231a();
        builderM73252h.m73250f().m73244a(builderM80231a);
        builderM73262f.m73260d().m73256a(builderM80231a);
        builderM73272h.m73270f().m73264a(builderM80231a);
        builderM73280d.m73279c().m73276a(builderM80231a);
        return builderM80231a.mo80169d();
    }

    /* JADX INFO: renamed from: d */
    public CmcdHeadersFactory m73242d(long j3) {
        Assertions.m73582a(j3 >= 0);
        this.f79985f = j3;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public CmcdHeadersFactory m73243e(String str) {
        this.f79986g = str;
        return this;
    }
}
