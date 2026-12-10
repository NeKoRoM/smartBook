package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import com.json.C14170v8;
import com.unity3d.services.UnityAdsConstants;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
final class MediaDescription {

    /* JADX INFO: renamed from: a */
    public final String f78233a;

    /* JADX INFO: renamed from: b */
    public final int f78234b;

    /* JADX INFO: renamed from: c */
    public final String f78235c;

    /* JADX INFO: renamed from: d */
    public final int f78236d;

    /* JADX INFO: renamed from: e */
    public final int f78237e;

    /* JADX INFO: renamed from: f */
    public final String f78238f;

    /* JADX INFO: renamed from: g */
    public final String f78239g;

    /* JADX INFO: renamed from: h */
    public final String f78240h;

    /* JADX INFO: renamed from: i */
    public final ImmutableMap f78241i;

    /* JADX INFO: renamed from: j */
    public final RtpMapAttribute f78242j;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final String f78243a;

        /* JADX INFO: renamed from: b */
        private final int f78244b;

        /* JADX INFO: renamed from: c */
        private final String f78245c;

        /* JADX INFO: renamed from: d */
        private final int f78246d;

        /* JADX INFO: renamed from: e */
        private final HashMap f78247e = new HashMap();

        /* JADX INFO: renamed from: f */
        private int f78248f = -1;

        /* JADX INFO: renamed from: g */
        private String f78249g;

        /* JADX INFO: renamed from: h */
        private String f78250h;

        /* JADX INFO: renamed from: i */
        private String f78251i;

        public Builder(String str, int i3, String str2, int i4) {
            this.f78243a = str;
            this.f78244b = i3;
            this.f78245c = str2;
            this.f78246d = i4;
        }

        /* JADX INFO: renamed from: k */
        private static String m71812k(int i3, String str, int i4, int i5) {
            return Util.m73963D("%d %s/%d/%d", Integer.valueOf(i3), str, Integer.valueOf(i4), Integer.valueOf(i5));
        }

        /* JADX INFO: renamed from: l */
        private static String m71813l(int i3) {
            Assertions.m73582a(i3 < 96);
            if (i3 == 0) {
                return m71812k(0, "PCMU", 8000, 1);
            }
            if (i3 == 8) {
                return m71812k(8, "PCMA", 8000, 1);
            }
            if (i3 == 10) {
                return m71812k(10, "L16", 44100, 2);
            }
            if (i3 == 11) {
                return m71812k(11, "L16", 44100, 1);
            }
            throw new IllegalStateException("Unsupported static paylod type " + i3);
        }

        /* JADX INFO: renamed from: i */
        public Builder m71814i(String str, String str2) {
            this.f78247e.put(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public MediaDescription m71815j() {
            try {
                return new MediaDescription(this, ImmutableMap.m80233c(this.f78247e), this.f78247e.containsKey("rtpmap") ? RtpMapAttribute.m71820a((String) Util.m74036j((String) this.f78247e.get("rtpmap"))) : RtpMapAttribute.m71820a(m71813l(this.f78246d)));
            } catch (ParserException e3) {
                throw new IllegalStateException(e3);
            }
        }

        /* JADX INFO: renamed from: m */
        public Builder m71816m(int i3) {
            this.f78248f = i3;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public Builder m71817n(String str) {
            this.f78250h = str;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public Builder m71818o(String str) {
            this.f78251i = str;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public Builder m71819p(String str) {
            this.f78249g = str;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaType {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class RtpMapAttribute {

        /* JADX INFO: renamed from: a */
        public final int f78252a;

        /* JADX INFO: renamed from: b */
        public final String f78253b;

        /* JADX INFO: renamed from: c */
        public final int f78254c;

        /* JADX INFO: renamed from: d */
        public final int f78255d;

        private RtpMapAttribute(int i3, String str, int i4, int i5) {
            this.f78252a = i3;
            this.f78253b = str;
            this.f78254c = i4;
            this.f78255d = i5;
        }

        /* JADX INFO: renamed from: a */
        public static RtpMapAttribute m71820a(String str) throws ParserException {
            String[] strArrM74000V0 = Util.m74000V0(str, " ");
            Assertions.m73582a(strArrM74000V0.length == 2);
            int iM72069h = RtspMessageUtil.m72069h(strArrM74000V0[0]);
            String[] strArrM73998U0 = Util.m73998U0(strArrM74000V0[1].trim(), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
            Assertions.m73582a(strArrM73998U0.length >= 2);
            return new RtpMapAttribute(iM72069h, strArrM73998U0[0], RtspMessageUtil.m72069h(strArrM73998U0[1]), strArrM73998U0.length == 3 ? RtspMessageUtil.m72069h(strArrM73998U0[2]) : -1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || RtpMapAttribute.class != obj.getClass()) {
                return false;
            }
            RtpMapAttribute rtpMapAttribute = (RtpMapAttribute) obj;
            return this.f78252a == rtpMapAttribute.f78252a && this.f78253b.equals(rtpMapAttribute.f78253b) && this.f78254c == rtpMapAttribute.f78254c && this.f78255d == rtpMapAttribute.f78255d;
        }

        public int hashCode() {
            return ((((((217 + this.f78252a) * 31) + this.f78253b.hashCode()) * 31) + this.f78254c) * 31) + this.f78255d;
        }
    }

    private MediaDescription(Builder builder, ImmutableMap immutableMap, RtpMapAttribute rtpMapAttribute) {
        this.f78233a = builder.f78243a;
        this.f78234b = builder.f78244b;
        this.f78235c = builder.f78245c;
        this.f78236d = builder.f78246d;
        this.f78238f = builder.f78249g;
        this.f78239g = builder.f78250h;
        this.f78237e = builder.f78248f;
        this.f78240h = builder.f78251i;
        this.f78241i = immutableMap;
        this.f78242j = rtpMapAttribute;
    }

    /* JADX INFO: renamed from: a */
    public ImmutableMap m71803a() {
        String str = (String) this.f78241i.get("fmtp");
        if (str == null) {
            return ImmutableMap.m80234p();
        }
        String[] strArrM74000V0 = Util.m74000V0(str, " ");
        Assertions.m73583b(strArrM74000V0.length == 2, str);
        String[] strArrSplit = strArrM74000V0[1].split(";\\s?", 0);
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        for (String str2 : strArrSplit) {
            String[] strArrM74000V1 = Util.m74000V0(str2, C14170v8.i.f104242b);
            builder.mo80170g(strArrM74000V1[0], strArrM74000V1[1]);
        }
        return builder.mo80169d();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaDescription.class != obj.getClass()) {
            return false;
        }
        MediaDescription mediaDescription = (MediaDescription) obj;
        return this.f78233a.equals(mediaDescription.f78233a) && this.f78234b == mediaDescription.f78234b && this.f78235c.equals(mediaDescription.f78235c) && this.f78236d == mediaDescription.f78236d && this.f78237e == mediaDescription.f78237e && this.f78241i.equals(mediaDescription.f78241i) && this.f78242j.equals(mediaDescription.f78242j) && Util.m74015c(this.f78238f, mediaDescription.f78238f) && Util.m74015c(this.f78239g, mediaDescription.f78239g) && Util.m74015c(this.f78240h, mediaDescription.f78240h);
    }

    public int hashCode() {
        int iHashCode = (((((((((((((217 + this.f78233a.hashCode()) * 31) + this.f78234b) * 31) + this.f78235c.hashCode()) * 31) + this.f78236d) * 31) + this.f78237e) * 31) + this.f78241i.hashCode()) * 31) + this.f78242j.hashCode()) * 31;
        String str = this.f78238f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f78239g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f78240h;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }
}
