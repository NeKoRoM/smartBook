package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.Iterables;
import com.mbridge.msdk.foundation.download.Command;
import java.util.List;
import java.util.Map;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
final class RtspHeaders {

    /* JADX INFO: renamed from: b */
    public static final RtspHeaders f78353b = new Builder().m71956e();

    /* JADX INFO: renamed from: a */
    private final ImmutableListMultimap f78354a;

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final ImmutableListMultimap.Builder f78355a;

        public Builder() {
            this.f78355a = new ImmutableListMultimap.Builder();
        }

        public Builder(String str, String str2, int i3) {
            this();
            m71953b("User-Agent", str);
            m71953b("CSeq", String.valueOf(i3));
            if (str2 != null) {
                m71953b("Session", str2);
            }
        }

        /* JADX INFO: renamed from: b */
        public Builder m71953b(String str, String str2) {
            this.f78355a.m80230e(RtspHeaders.m71948c(str.trim()), str2.trim());
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m71954c(List list) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                String[] strArrM74000V0 = Util.m74000V0((String) list.get(i3), ":\\s?");
                if (strArrM74000V0.length == 2) {
                    m71953b(strArrM74000V0[0], strArrM74000V0[1]);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m71955d(Map map) {
            for (Map.Entry entry : map.entrySet()) {
                m71953b((String) entry.getKey(), (String) entry.getValue());
            }
            return this;
        }

        /* JADX INFO: renamed from: e */
        public RtspHeaders m71956e() {
            return new RtspHeaders(this);
        }
    }

    private RtspHeaders(Builder builder) {
        this.f78354a = builder.f78355a.m80229d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static String m71948c(String str) {
        if (Ascii.m79165a(str, "Accept")) {
            return "Accept";
        }
        if (Ascii.m79165a(str, "Allow")) {
            return "Allow";
        }
        if (Ascii.m79165a(str, HttpHeaders.AUTHORIZATION)) {
            return HttpHeaders.AUTHORIZATION;
        }
        if (Ascii.m79165a(str, "Bandwidth")) {
            return "Bandwidth";
        }
        if (Ascii.m79165a(str, "Blocksize")) {
            return "Blocksize";
        }
        if (Ascii.m79165a(str, "Cache-Control")) {
            return "Cache-Control";
        }
        if (Ascii.m79165a(str, "Connection")) {
            return "Connection";
        }
        if (Ascii.m79165a(str, "Content-Base")) {
            return "Content-Base";
        }
        if (Ascii.m79165a(str, "Content-Encoding")) {
            return "Content-Encoding";
        }
        if (Ascii.m79165a(str, "Content-Language")) {
            return "Content-Language";
        }
        if (Ascii.m79165a(str, "Content-Length")) {
            return "Content-Length";
        }
        if (Ascii.m79165a(str, "Content-Location")) {
            return "Content-Location";
        }
        if (Ascii.m79165a(str, "Content-Type")) {
            return "Content-Type";
        }
        if (Ascii.m79165a(str, "CSeq")) {
            return "CSeq";
        }
        if (Ascii.m79165a(str, "Date")) {
            return "Date";
        }
        if (Ascii.m79165a(str, "Expires")) {
            return "Expires";
        }
        if (Ascii.m79165a(str, HttpHeaders.LOCATION)) {
            return HttpHeaders.LOCATION;
        }
        if (Ascii.m79165a(str, "Proxy-Authenticate")) {
            return "Proxy-Authenticate";
        }
        if (Ascii.m79165a(str, "Proxy-Require")) {
            return "Proxy-Require";
        }
        if (Ascii.m79165a(str, "Public")) {
            return "Public";
        }
        if (Ascii.m79165a(str, Command.HTTP_HEADER_RANGE)) {
            return Command.HTTP_HEADER_RANGE;
        }
        if (Ascii.m79165a(str, "RTP-Info")) {
            return "RTP-Info";
        }
        if (Ascii.m79165a(str, "RTCP-Interval")) {
            return "RTCP-Interval";
        }
        if (Ascii.m79165a(str, "Scale")) {
            return "Scale";
        }
        if (Ascii.m79165a(str, "Session")) {
            return "Session";
        }
        if (Ascii.m79165a(str, "Speed")) {
            return "Speed";
        }
        if (Ascii.m79165a(str, "Supported")) {
            return "Supported";
        }
        if (Ascii.m79165a(str, "Timestamp")) {
            return "Timestamp";
        }
        if (Ascii.m79165a(str, "Transport")) {
            return "Transport";
        }
        if (Ascii.m79165a(str, "User-Agent")) {
            return "User-Agent";
        }
        if (Ascii.m79165a(str, "Via")) {
            return "Via";
        }
        return Ascii.m79165a(str, "WWW-Authenticate") ? "WWW-Authenticate" : str;
    }

    /* JADX INFO: renamed from: b */
    public ImmutableListMultimap m71949b() {
        return this.f78354a;
    }

    /* JADX INFO: renamed from: d */
    public String m71950d(String str) {
        ImmutableList immutableListM71951e = m71951e(str);
        if (immutableListM71951e.isEmpty()) {
            return null;
        }
        return (String) Iterables.m80393i(immutableListM71951e);
    }

    /* JADX INFO: renamed from: e */
    public ImmutableList m71951e(String str) {
        return this.f78354a.get(m71948c(str));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RtspHeaders) {
            return this.f78354a.equals(((RtspHeaders) obj).f78354a);
        }
        return false;
    }

    public int hashCode() {
        return this.f78354a.hashCode();
    }
}
