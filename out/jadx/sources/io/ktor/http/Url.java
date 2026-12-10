package io.ktor.http;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b3\u0018\u0000 @2\u00020\u0001:\u0001ABc\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001aR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\u0015R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b/\u0010\u0015R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u0010 \u001a\u0004\b0\u0010\u0015R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b'\u00101\u001a\u0004\b2\u00103R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010 R\u001b\u00106\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u00105\u001a\u0004\b%\u0010\u0015R\u001b\u00107\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u00105\u001a\u0004\b)\u0010\u0015R\u001b\u00109\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u00105\u001a\u0004\b8\u0010\u0015R\u001d\u0010:\u001a\u0004\u0018\u00010\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u00105\u001a\u0004\b-\u0010\u0015R\u001d\u0010<\u001a\u0004\u0018\u00010\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u00105\u001a\u0004\b\"\u0010\u0015R\u001b\u0010>\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u00105\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010?\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b4\u0010\u001a¨\u0006B"}, m150671d2 = {"Lio/ktor/http/Url;", "", "Lio/ktor/http/URLProtocol;", "protocol", "", "host", "", "specifiedPort", "", "pathSegments", "Lio/ktor/http/Parameters;", "parameters", "fragment", "user", "password", "", "trailingQuery", "urlString", "<init>", "(Lio/ktor/http/URLProtocol;Ljava/lang/String;ILjava/util/List;Lio/ktor/http/Parameters;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Lio/ktor/http/URLProtocol;", CampaignEx.JSON_KEY_AD_K, "()Lio/ktor/http/URLProtocol;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "g", "c", "I", "l", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "i", "()Ljava/util/List;", "e", "Lio/ktor/http/Parameters;", "getParameters", "()Lio/ktor/http/Parameters;", "f", "getFragment", C13832nb.f102296q, "h", "Z", "m", "()Z", "j", "Lkotlin/Lazy;", "encodedPath", "encodedQuery", "getEncodedPathAndQuery", "encodedPathAndQuery", "encodedUser", "o", "encodedPassword", TtmlNode.TAG_P, "encodedFragment", "port", CampaignEx.JSON_KEY_AD_Q, "Companion", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class Url {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final URLProtocol protocol;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String host;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int specifiedPort;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List pathSegments;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Parameters parameters;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String fragment;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String user;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final String password;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final boolean trailingQuery;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final String urlString;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Lazy encodedPath;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Lazy encodedQuery;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Lazy encodedPathAndQuery;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Lazy encodedUser;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Lazy encodedPassword;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Lazy encodedFragment;

    public Url(URLProtocol protocol, String host, int i3, List pathSegments, Parameters parameters, String fragment, String str, String str2, boolean z2, String urlString) {
        Intrinsics.m151744j(protocol, "protocol");
        Intrinsics.m151744j(host, "host");
        Intrinsics.m151744j(pathSegments, "pathSegments");
        Intrinsics.m151744j(parameters, "parameters");
        Intrinsics.m151744j(fragment, "fragment");
        Intrinsics.m151744j(urlString, "urlString");
        this.protocol = protocol;
        this.host = host;
        this.specifiedPort = i3;
        this.pathSegments = pathSegments;
        this.parameters = parameters;
        this.fragment = fragment;
        this.user = str;
        this.password = str2;
        this.trailingQuery = z2;
        this.urlString = urlString;
        if ((i3 < 0 || i3 >= 65536) && i3 != 0) {
            throw new IllegalArgumentException("port must be between 0 and 65535, or 0 if not set");
        }
        this.encodedPath = LazyKt.m150666b(new Function0<String>() { // from class: io.ktor.http.Url$encodedPath$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                int iJ0;
                if (this.f168038g.getPathSegments().isEmpty() || (iJ0 = StringsKt.m158033j0(this.f168038g.urlString, '/', this.f168038g.getProtocol().getName().length() + 3, false, 4, null)) == -1) {
                    return "";
                }
                int iM0 = StringsKt.m158039m0(this.f168038g.urlString, new char[]{'?', '#'}, iJ0, false, 4, null);
                if (iM0 == -1) {
                    String strSubstring = this.f168038g.urlString.substring(iJ0);
                    Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
                    return strSubstring;
                }
                String strSubstring2 = this.f168038g.urlString.substring(iJ0, iM0);
                Intrinsics.m151743i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring2;
            }
        });
        this.encodedQuery = LazyKt.m150666b(new Function0<String>() { // from class: io.ktor.http.Url$encodedQuery$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                int iJ0 = StringsKt.m158033j0(this.f168040g.urlString, '?', 0, false, 6, null) + 1;
                if (iJ0 == 0) {
                    return "";
                }
                int iJ1 = StringsKt.m158033j0(this.f168040g.urlString, '#', iJ0, false, 4, null);
                if (iJ1 == -1) {
                    String strSubstring = this.f168040g.urlString.substring(iJ0);
                    Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
                    return strSubstring;
                }
                String strSubstring2 = this.f168040g.urlString.substring(iJ0, iJ1);
                Intrinsics.m151743i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring2;
            }
        });
        this.encodedPathAndQuery = LazyKt.m150666b(new Function0<String>() { // from class: io.ktor.http.Url$encodedPathAndQuery$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                int iJ0 = StringsKt.m158033j0(this.f168039g.urlString, '/', this.f168039g.getProtocol().getName().length() + 3, false, 4, null);
                if (iJ0 == -1) {
                    return "";
                }
                int iJ1 = StringsKt.m158033j0(this.f168039g.urlString, '#', iJ0, false, 4, null);
                if (iJ1 == -1) {
                    String strSubstring = this.f168039g.urlString.substring(iJ0);
                    Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
                    return strSubstring;
                }
                String strSubstring2 = this.f168039g.urlString.substring(iJ0, iJ1);
                Intrinsics.m151743i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring2;
            }
        });
        this.encodedUser = LazyKt.m150666b(new Function0<String>() { // from class: io.ktor.http.Url$encodedUser$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                if (this.f168041g.getUser() == null) {
                    return null;
                }
                if (this.f168041g.getUser().length() == 0) {
                    return "";
                }
                int length = this.f168041g.getProtocol().getName().length() + 3;
                String strSubstring = this.f168041g.urlString.substring(length, StringsKt.m158039m0(this.f168041g.urlString, new char[]{':', '@'}, length, false, 4, null));
                Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring;
            }
        });
        this.encodedPassword = LazyKt.m150666b(new Function0<String>() { // from class: io.ktor.http.Url$encodedPassword$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                if (this.f168037g.getPassword() == null) {
                    return null;
                }
                if (this.f168037g.getPassword().length() == 0) {
                    return "";
                }
                String strSubstring = this.f168037g.urlString.substring(StringsKt.m158033j0(this.f168037g.urlString, ':', this.f168037g.getProtocol().getName().length() + 3, false, 4, null) + 1, StringsKt.m158033j0(this.f168037g.urlString, '@', 0, false, 6, null));
                Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring;
            }
        });
        this.encodedFragment = LazyKt.m150666b(new Function0<String>() { // from class: io.ktor.http.Url$encodedFragment$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                int iJ0 = StringsKt.m158033j0(this.f168036g.urlString, '#', 0, false, 6, null) + 1;
                if (iJ0 == 0) {
                    return "";
                }
                String strSubstring = this.f168036g.urlString.substring(iJ0);
                Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
                return strSubstring;
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final String m147260b() {
        return (String) this.encodedFragment.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final String m147261c() {
        return (String) this.encodedPassword.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final String m147262d() {
        return (String) this.encodedPath.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final String m147263e() {
        return (String) this.encodedQuery.getValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other != null && Intrinsics.m151739e(Reflection.m151767b(Url.class), Reflection.m151767b(other.getClass())) && Intrinsics.m151739e(this.urlString, ((Url) other).urlString);
    }

    /* JADX INFO: renamed from: f */
    public final String m147264f() {
        return (String) this.encodedUser.getValue();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    public int hashCode() {
        return this.urlString.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final List getPathSegments() {
        return this.pathSegments;
    }

    /* JADX INFO: renamed from: j */
    public final int m147268j() {
        Integer numValueOf = Integer.valueOf(this.specifiedPort);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : this.protocol.getDefaultPort();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final URLProtocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getSpecifiedPort() {
        return this.specifiedPort;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getTrailingQuery() {
        return this.trailingQuery;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getUrlString() {
        return this.urlString;
    }
}
