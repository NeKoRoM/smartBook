package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
final class SessionDescription {

    /* JADX INFO: renamed from: a */
    public final ImmutableMap f78463a;

    /* JADX INFO: renamed from: b */
    public final ImmutableList f78464b;

    /* JADX INFO: renamed from: c */
    public final String f78465c;

    /* JADX INFO: renamed from: d */
    public final String f78466d;

    /* JADX INFO: renamed from: e */
    public final String f78467e;

    /* JADX INFO: renamed from: f */
    public final int f78468f;

    /* JADX INFO: renamed from: g */
    public final Uri f78469g;

    /* JADX INFO: renamed from: h */
    public final String f78470h;

    /* JADX INFO: renamed from: i */
    public final String f78471i;

    /* JADX INFO: renamed from: j */
    public final String f78472j;

    /* JADX INFO: renamed from: k */
    public final String f78473k;

    /* JADX INFO: renamed from: l */
    public final String f78474l;

    /* JADX INFO: loaded from: classes.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final HashMap f78475a = new HashMap();

        /* JADX INFO: renamed from: b */
        private final ImmutableList.Builder f78476b = new ImmutableList.Builder();

        /* JADX INFO: renamed from: c */
        private int f78477c = -1;

        /* JADX INFO: renamed from: d */
        private String f78478d;

        /* JADX INFO: renamed from: e */
        private String f78479e;

        /* JADX INFO: renamed from: f */
        private String f78480f;

        /* JADX INFO: renamed from: g */
        private Uri f78481g;

        /* JADX INFO: renamed from: h */
        private String f78482h;

        /* JADX INFO: renamed from: i */
        private String f78483i;

        /* JADX INFO: renamed from: j */
        private String f78484j;

        /* JADX INFO: renamed from: k */
        private String f78485k;

        /* JADX INFO: renamed from: l */
        private String f78486l;

        /* JADX INFO: renamed from: m */
        public Builder m72100m(String str, String str2) {
            this.f78475a.put(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: n */
        public Builder m72101n(MediaDescription mediaDescription) {
            this.f78476b.mo80186a(mediaDescription);
            return this;
        }

        /* JADX INFO: renamed from: o */
        public SessionDescription m72102o() {
            return new SessionDescription(this);
        }

        /* JADX INFO: renamed from: p */
        public Builder m72103p(int i3) {
            this.f78477c = i3;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public Builder m72104q(String str) {
            this.f78482h = str;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public Builder m72105r(String str) {
            this.f78485k = str;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public Builder m72106s(String str) {
            this.f78483i = str;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public Builder m72107t(String str) {
            this.f78479e = str;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public Builder m72108u(String str) {
            this.f78486l = str;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public Builder m72109v(String str) {
            this.f78484j = str;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public Builder m72110w(String str) {
            this.f78478d = str;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public Builder m72111x(String str) {
            this.f78480f = str;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public Builder m72112y(Uri uri) {
            this.f78481g = uri;
            return this;
        }
    }

    private SessionDescription(Builder builder) {
        this.f78463a = ImmutableMap.m80233c(builder.f78475a);
        this.f78464b = builder.f78476b.m80218m();
        this.f78465c = (String) Util.m74036j(builder.f78478d);
        this.f78466d = (String) Util.m74036j(builder.f78479e);
        this.f78467e = (String) Util.m74036j(builder.f78480f);
        this.f78469g = builder.f78481g;
        this.f78470h = builder.f78482h;
        this.f78468f = builder.f78477c;
        this.f78471i = builder.f78483i;
        this.f78472j = builder.f78485k;
        this.f78473k = builder.f78486l;
        this.f78474l = builder.f78484j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SessionDescription.class != obj.getClass()) {
            return false;
        }
        SessionDescription sessionDescription = (SessionDescription) obj;
        return this.f78468f == sessionDescription.f78468f && this.f78463a.equals(sessionDescription.f78463a) && this.f78464b.equals(sessionDescription.f78464b) && Util.m74015c(this.f78466d, sessionDescription.f78466d) && Util.m74015c(this.f78465c, sessionDescription.f78465c) && Util.m74015c(this.f78467e, sessionDescription.f78467e) && Util.m74015c(this.f78474l, sessionDescription.f78474l) && Util.m74015c(this.f78469g, sessionDescription.f78469g) && Util.m74015c(this.f78472j, sessionDescription.f78472j) && Util.m74015c(this.f78473k, sessionDescription.f78473k) && Util.m74015c(this.f78470h, sessionDescription.f78470h) && Util.m74015c(this.f78471i, sessionDescription.f78471i);
    }

    public int hashCode() {
        int iHashCode = (((217 + this.f78463a.hashCode()) * 31) + this.f78464b.hashCode()) * 31;
        String str = this.f78466d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f78465c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f78467e;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f78468f) * 31;
        String str4 = this.f78474l;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Uri uri = this.f78469g;
        int iHashCode6 = (iHashCode5 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str5 = this.f78472j;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f78473k;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f78470h;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f78471i;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }
}
