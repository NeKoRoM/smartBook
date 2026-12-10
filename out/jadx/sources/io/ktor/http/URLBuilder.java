package io.ktor.http;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 G2\u00020\u0001:\u0001OBk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010 \u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u00102\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010 \u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010#R$\u00105\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010 \u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010#R\"\u00108\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010 \u001a\u0004\b)\u0010\u0017\"\u0004\b7\u0010#R(\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00109\u001a\u0004\b6\u0010:\"\u0004\b;\u0010<R*\u0010E\u001a\u00020>2\u0006\u0010?\u001a\u00020>8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\b/\u0010B\"\u0004\bC\u0010DR$\u0010\r\u001a\u00020>2\u0006\u0010F\u001a\u00020>8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010A\u001a\u0004\bG\u0010BR(\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010\u0017\"\u0004\bI\u0010#R(\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010\u0017\"\u0004\bK\u0010#R$\u0010\u000e\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010\u0017\"\u0004\bL\u0010#R0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00040\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010:\"\u0004\bN\u0010<¨\u0006P"}, m150671d2 = {"Lio/ktor/http/URLBuilder;", "", "Lio/ktor/http/URLProtocol;", "protocol", "", "host", "", "port", "user", "password", "", "pathSegments", "Lio/ktor/http/Parameters;", "parameters", "fragment", "", "trailingQuery", "<init>", "(Lio/ktor/http/URLProtocol;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lio/ktor/http/Parameters;Ljava/lang/String;Z)V", "", "a", "()V", "c", "()Ljava/lang/String;", "Lio/ktor/http/Url;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/http/Url;", "Lio/ktor/http/URLProtocol;", "o", "()Lio/ktor/http/URLProtocol;", "y", "(Lio/ktor/http/URLProtocol;)V", "Ljava/lang/String;", "j", "w", "(Ljava/lang/String;)V", "I", C13832nb.f102296q, "()I", "x", "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", TtmlNode.TAG_P, "()Z", "z", "(Z)V", "e", "h", "v", "encodedUser", "f", "t", "encodedPassword", "g", "r", "encodedFragment", "Ljava/util/List;", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "encodedPathSegments", "Lio/ktor/http/ParametersBuilder;", "value", "i", "Lio/ktor/http/ParametersBuilder;", "()Lio/ktor/http/ParametersBuilder;", "s", "(Lio/ktor/http/ParametersBuilder;)V", "encodedParameters", "<set-?>", CampaignEx.JSON_KEY_AD_K, CampaignEx.JSON_KEY_AD_Q, "A", "l", "setPassword", "setFragment", "m", "setPathSegments", "Companion", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class URLBuilder {

    /* JADX INFO: renamed from: l */
    private static final Url f167995l;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private URLProtocol protocol;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String host;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int port;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean trailingQuery;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String encodedUser;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private String encodedPassword;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private String encodedFragment;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private List encodedPathSegments;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private ParametersBuilder encodedParameters;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private ParametersBuilder parameters;

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        f167995l = URLUtilsKt.m147250d(URLBuilderJvmKt.m147209a(companion));
    }

    public URLBuilder(URLProtocol protocol, String host, int i3, String str, String str2, List pathSegments, Parameters parameters, String fragment, boolean z2) {
        Intrinsics.m151744j(protocol, "protocol");
        Intrinsics.m151744j(host, "host");
        Intrinsics.m151744j(pathSegments, "pathSegments");
        Intrinsics.m151744j(parameters, "parameters");
        Intrinsics.m151744j(fragment, "fragment");
        this.protocol = protocol;
        this.host = host;
        this.port = i3;
        this.trailingQuery = z2;
        this.encodedUser = str != null ? CodecsKt.m146853m(str, false, 1, null) : null;
        this.encodedPassword = str2 != null ? CodecsKt.m146853m(str2, false, 1, null) : null;
        this.encodedFragment = CodecsKt.m146858r(fragment, false, false, null, 7, null);
        List list = pathSegments;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.m146856p((String) it.next()));
        }
        this.encodedPathSegments = arrayList;
        ParametersBuilder parametersBuilderM147289e = UrlDecodedParametersBuilderKt.m147289e(parameters);
        this.encodedParameters = parametersBuilderM147289e;
        this.parameters = new UrlDecodedParametersBuilder(parametersBuilderM147289e);
    }

    public /* synthetic */ URLBuilder(URLProtocol uRLProtocol, String str, int i3, String str2, String str3, List list, Parameters parameters, String str4, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? URLProtocol.INSTANCE.m147242c() : uRLProtocol, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? null : str2, (i4 & 16) == 0 ? str3 : null, (i4 & 32) != 0 ? CollectionsKt.m151042n() : list, (i4 & 64) != 0 ? Parameters.INSTANCE.m147163a() : parameters, (i4 & 128) == 0 ? str4 : "", (i4 & 256) == 0 ? z2 : false);
    }

    /* JADX INFO: renamed from: a */
    private final void m147182a() {
        if (this.host.length() <= 0 && !Intrinsics.m151739e(this.protocol.getName(), C14170v8.h.f104164b)) {
            Url url = f167995l;
            this.host = url.getHost();
            if (Intrinsics.m151739e(this.protocol, URLProtocol.INSTANCE.m147242c())) {
                this.protocol = url.getProtocol();
            }
            if (this.port == 0) {
                this.port = url.getSpecifiedPort();
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m147183A(String str) {
        this.encodedUser = str != null ? CodecsKt.m146853m(str, false, 1, null) : null;
    }

    /* JADX INFO: renamed from: b */
    public final Url m147184b() {
        m147182a();
        return new Url(this.protocol, this.host, this.port, m147195m(), this.parameters.build(), m147191i(), m147199q(), m147194l(), this.trailingQuery, m147185c());
    }

    /* JADX INFO: renamed from: c */
    public final String m147185c() {
        m147182a();
        String string = ((StringBuilder) URLBuilderKt.m147213d(this, new StringBuilder(256))).toString();
        Intrinsics.m151743i(string, "appendTo(StringBuilder(256)).toString()");
        return string;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEncodedFragment() {
        return this.encodedFragment;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ParametersBuilder getEncodedParameters() {
        return this.encodedParameters;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getEncodedPassword() {
        return this.encodedPassword;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getEncodedPathSegments() {
        return this.encodedPathSegments;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getEncodedUser() {
        return this.encodedUser;
    }

    /* JADX INFO: renamed from: i */
    public final String m147191i() {
        return CodecsKt.m146851k(this.encodedFragment, 0, 0, false, null, 15, null);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final ParametersBuilder getParameters() {
        return this.parameters;
    }

    /* JADX INFO: renamed from: l */
    public final String m147194l() {
        String str = this.encodedPassword;
        if (str != null) {
            return CodecsKt.m146849i(str, 0, 0, null, 7, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final List m147195m() {
        List list = this.encodedPathSegments;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.m146849i((String) it.next(), 0, 0, null, 7, null));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final URLProtocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getTrailingQuery() {
        return this.trailingQuery;
    }

    /* JADX INFO: renamed from: q */
    public final String m147199q() {
        String str = this.encodedUser;
        if (str != null) {
            return CodecsKt.m146849i(str, 0, 0, null, 7, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final void m147200r(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.encodedFragment = str;
    }

    /* JADX INFO: renamed from: s */
    public final void m147201s(ParametersBuilder value) {
        Intrinsics.m151744j(value, "value");
        this.encodedParameters = value;
        this.parameters = new UrlDecodedParametersBuilder(value);
    }

    /* JADX INFO: renamed from: t */
    public final void m147202t(String str) {
        this.encodedPassword = str;
    }

    /* JADX INFO: renamed from: u */
    public final void m147203u(List list) {
        Intrinsics.m151744j(list, "<set-?>");
        this.encodedPathSegments = list;
    }

    /* JADX INFO: renamed from: v */
    public final void m147204v(String str) {
        this.encodedUser = str;
    }

    /* JADX INFO: renamed from: w */
    public final void m147205w(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.host = str;
    }

    /* JADX INFO: renamed from: x */
    public final void m147206x(int i3) {
        this.port = i3;
    }

    /* JADX INFO: renamed from: y */
    public final void m147207y(URLProtocol uRLProtocol) {
        Intrinsics.m151744j(uRLProtocol, "<set-?>");
        this.protocol = uRLProtocol;
    }

    /* JADX INFO: renamed from: z */
    public final void m147208z(boolean z2) {
        this.trailingQuery = z2;
    }
}
