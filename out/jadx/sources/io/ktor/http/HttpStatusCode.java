package io.ktor.http;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\t¨\u0006\u0018"}, m150671d2 = {"Lio/ktor/http/HttpStatusCode;", "", "", "value", "", "description", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "I", "b0", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "a0", "c", "Companion", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class HttpStatusCode {

    /* JADX INFO: renamed from: d0 */
    private static final List f167943d0;

    /* JADX INFO: renamed from: e0 */
    private static final Map f167945e0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String description;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final HttpStatusCode f167942d = new HttpStatusCode(100, "Continue");

    /* JADX INFO: renamed from: e */
    private static final HttpStatusCode f167944e = new HttpStatusCode(101, "Switching Protocols");

    /* JADX INFO: renamed from: f */
    private static final HttpStatusCode f167946f = new HttpStatusCode(102, "Processing");

    /* JADX INFO: renamed from: g */
    private static final HttpStatusCode f167947g = new HttpStatusCode(200, "OK");

    /* JADX INFO: renamed from: h */
    private static final HttpStatusCode f167948h = new HttpStatusCode(InterfaceC13347c3.c.b.f99503b, "Created");

    /* JADX INFO: renamed from: i */
    private static final HttpStatusCode f167949i = new HttpStatusCode(InterfaceC13347c3.c.b.f99504c, "Accepted");

    /* JADX INFO: renamed from: j */
    private static final HttpStatusCode f167950j = new HttpStatusCode(InterfaceC13347c3.c.b.f99505d, "Non-Authoritative Information");

    /* JADX INFO: renamed from: k */
    private static final HttpStatusCode f167951k = new HttpStatusCode(204, "No Content");

    /* JADX INFO: renamed from: l */
    private static final HttpStatusCode f167952l = new HttpStatusCode(InterfaceC13347c3.c.b.f99507f, "Reset Content");

    /* JADX INFO: renamed from: m */
    private static final HttpStatusCode f167953m = new HttpStatusCode(InterfaceC13347c3.c.b.f99508g, "Partial Content");

    /* JADX INFO: renamed from: n */
    private static final HttpStatusCode f167954n = new HttpStatusCode(207, "Multi-Status");

    /* JADX INFO: renamed from: o */
    private static final HttpStatusCode f167955o = new HttpStatusCode(300, "Multiple Choices");

    /* JADX INFO: renamed from: p */
    private static final HttpStatusCode f167956p = new HttpStatusCode(301, "Moved Permanently");

    /* JADX INFO: renamed from: q */
    private static final HttpStatusCode f167957q = new HttpStatusCode(302, "Found");

    /* JADX INFO: renamed from: r */
    private static final HttpStatusCode f167958r = new HttpStatusCode(303, "See Other");

    /* JADX INFO: renamed from: s */
    private static final HttpStatusCode f167959s = new HttpStatusCode(304, "Not Modified");

    /* JADX INFO: renamed from: t */
    private static final HttpStatusCode f167960t = new HttpStatusCode(305, "Use Proxy");

    /* JADX INFO: renamed from: u */
    private static final HttpStatusCode f167961u = new HttpStatusCode(306, "Switch Proxy");

    /* JADX INFO: renamed from: v */
    private static final HttpStatusCode f167962v = new HttpStatusCode(307, "Temporary Redirect");

    /* JADX INFO: renamed from: w */
    private static final HttpStatusCode f167963w = new HttpStatusCode(308, "Permanent Redirect");

    /* JADX INFO: renamed from: x */
    private static final HttpStatusCode f167964x = new HttpStatusCode(CommonGatewayClient.CODE_400, "Bad Request");

    /* JADX INFO: renamed from: y */
    private static final HttpStatusCode f167965y = new HttpStatusCode(401, "Unauthorized");

    /* JADX INFO: renamed from: z */
    private static final HttpStatusCode f167966z = new HttpStatusCode(402, "Payment Required");

    /* JADX INFO: renamed from: A */
    private static final HttpStatusCode f167912A = new HttpStatusCode(403, "Forbidden");

    /* JADX INFO: renamed from: B */
    private static final HttpStatusCode f167913B = new HttpStatusCode(404, "Not Found");

    /* JADX INFO: renamed from: C */
    private static final HttpStatusCode f167914C = new HttpStatusCode(405, "Method Not Allowed");

    /* JADX INFO: renamed from: D */
    private static final HttpStatusCode f167915D = new HttpStatusCode(406, "Not Acceptable");

    /* JADX INFO: renamed from: E */
    private static final HttpStatusCode f167916E = new HttpStatusCode(407, "Proxy Authentication Required");

    /* JADX INFO: renamed from: F */
    private static final HttpStatusCode f167917F = new HttpStatusCode(408, "Request Timeout");

    /* JADX INFO: renamed from: G */
    private static final HttpStatusCode f167918G = new HttpStatusCode(409, "Conflict");

    /* JADX INFO: renamed from: H */
    private static final HttpStatusCode f167919H = new HttpStatusCode(410, "Gone");

    /* JADX INFO: renamed from: I */
    private static final HttpStatusCode f167920I = new HttpStatusCode(411, "Length Required");

    /* JADX INFO: renamed from: J */
    private static final HttpStatusCode f167921J = new HttpStatusCode(TTAdConstant.IMAGE_URL_CODE, "Precondition Failed");

    /* JADX INFO: renamed from: K */
    private static final HttpStatusCode f167922K = new HttpStatusCode(TTAdConstant.VIDEO_INFO_CODE, "Payload Too Large");

    /* JADX INFO: renamed from: L */
    private static final HttpStatusCode f167923L = new HttpStatusCode(TTAdConstant.VIDEO_URL_CODE, "Request-URI Too Long");

    /* JADX INFO: renamed from: M */
    private static final HttpStatusCode f167924M = new HttpStatusCode(TTAdConstant.VIDEO_COVER_URL_CODE, "Unsupported Media Type");

    /* JADX INFO: renamed from: N */
    private static final HttpStatusCode f167925N = new HttpStatusCode(TTAdConstant.PACKAGE_NAME_CODE, "Requested Range Not Satisfiable");

    /* JADX INFO: renamed from: O */
    private static final HttpStatusCode f167926O = new HttpStatusCode(TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, "Expectation Failed");

    /* JADX INFO: renamed from: P */
    private static final HttpStatusCode f167927P = new HttpStatusCode(422, "Unprocessable Entity");

    /* JADX INFO: renamed from: Q */
    private static final HttpStatusCode f167928Q = new HttpStatusCode(423, "Locked");

    /* JADX INFO: renamed from: R */
    private static final HttpStatusCode f167929R = new HttpStatusCode(424, "Failed Dependency");

    /* JADX INFO: renamed from: S */
    private static final HttpStatusCode f167930S = new HttpStatusCode(426, "Upgrade Required");

    /* JADX INFO: renamed from: T */
    private static final HttpStatusCode f167931T = new HttpStatusCode(429, "Too Many Requests");

    /* JADX INFO: renamed from: U */
    private static final HttpStatusCode f167932U = new HttpStatusCode(431, "Request Header Fields Too Large");

    /* JADX INFO: renamed from: V */
    private static final HttpStatusCode f167933V = new HttpStatusCode(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, "Internal Server Error");

    /* JADX INFO: renamed from: W */
    private static final HttpStatusCode f167934W = new HttpStatusCode(501, "Not Implemented");

    /* JADX INFO: renamed from: X */
    private static final HttpStatusCode f167935X = new HttpStatusCode(502, "Bad Gateway");

    /* JADX INFO: renamed from: Y */
    private static final HttpStatusCode f167936Y = new HttpStatusCode(PglCryptUtils.COMPRESS_FAILED, "Service Unavailable");

    /* JADX INFO: renamed from: Z */
    private static final HttpStatusCode f167937Z = new HttpStatusCode(PglCryptUtils.BASE64_FAILED, "Gateway Timeout");

    /* JADX INFO: renamed from: a0 */
    private static final HttpStatusCode f167938a0 = new HttpStatusCode(505, "HTTP Version Not Supported");

    /* JADX INFO: renamed from: b0 */
    private static final HttpStatusCode f167939b0 = new HttpStatusCode(506, "Variant Also Negotiates");

    /* JADX INFO: renamed from: c0 */
    private static final HttpStatusCode f167941c0 = new HttpStatusCode(507, "Insufficient Storage");

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bj\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b4\u0010\bR\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b6\u0010\bR\u0017\u00107\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b:\u0010\bR\u0017\u0010;\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b<\u0010\bR\u0017\u0010=\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b?\u0010\u0006\u001a\u0004\b@\u0010\bR\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\u0006\u001a\u0004\bB\u0010\bR\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\u0006\u001a\u0004\bF\u0010\bR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bG\u0010\u0006\u001a\u0004\bH\u0010\bR\u0017\u0010I\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\u0006\u001a\u0004\bJ\u0010\bR\u0017\u0010K\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\bL\u0010\bR\u0017\u0010M\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bM\u0010\u0006\u001a\u0004\bN\u0010\bR\u0017\u0010O\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\bP\u0010\bR\u0017\u0010Q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\u0006\u001a\u0004\bR\u0010\bR\u0017\u0010S\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\u0006\u001a\u0004\bT\u0010\bR\u0017\u0010U\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010\u0006\u001a\u0004\bV\u0010\bR\u0017\u0010W\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bW\u0010\u0006\u001a\u0004\bX\u0010\bR\u0017\u0010Y\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bY\u0010\u0006\u001a\u0004\bZ\u0010\bR\u0017\u0010[\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\b\\\u0010\bR\u0017\u0010]\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b]\u0010\u0006\u001a\u0004\b^\u0010\bR\u0017\u0010_\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b_\u0010\u0006\u001a\u0004\b`\u0010\bR\u0017\u0010a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\bb\u0010\bR\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bc\u0010\u0006\u001a\u0004\bd\u0010\bR\u0017\u0010e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\be\u0010\u0006\u001a\u0004\bf\u0010\bR\u0017\u0010g\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bg\u0010\u0006\u001a\u0004\bh\u0010\bR\u0017\u0010i\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bi\u0010\u0006\u001a\u0004\bj\u0010\bR\u0017\u0010k\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bk\u0010\u0006\u001a\u0004\bl\u0010\bR\u0017\u0010m\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bm\u0010\u0006\u001a\u0004\bn\u0010\bR \u0010q\u001a\u000e\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u00020\u00040o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010r¨\u0006s"}, m150671d2 = {"Lio/ktor/http/HttpStatusCode$Companion;", "", "<init>", "()V", "Lio/ktor/http/HttpStatusCode;", "Continue", "Lio/ktor/http/HttpStatusCode;", "e", "()Lio/ktor/http/HttpStatusCode;", "SwitchingProtocols", "Q", "Processing", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "OK", "A", "Created", "f", "Accepted", "a", "NonAuthoritativeInformation", "v", "NoContent", "u", "ResetContent", "M", "PartialContent", "B", "MultiStatus", "s", "MultipleChoices", "t", "MovedPermanently", "r", "Found", "j", "SeeOther", "N", "NotModified", "z", "UseProxy", "X", "SwitchProxy", "P", "TemporaryRedirect", "R", "PermanentRedirect", "E", "BadRequest", "c", "Unauthorized", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "PaymentRequired", "D", "Forbidden", "i", "NotFound", "x", "MethodNotAllowed", CampaignEx.JSON_KEY_AD_Q, "NotAcceptable", "w", "ProxyAuthenticationRequired", "H", "RequestTimeout", "J", "Conflict", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Gone", "l", "LengthRequired", "o", "PreconditionFailed", "F", "PayloadTooLarge", "C", "RequestURITooLong", "K", "UnsupportedMediaType", "V", "RequestedRangeNotSatisfiable", "L", "ExpectationFailed", "g", "UnprocessableEntity", "U", "Locked", TtmlNode.TAG_P, "FailedDependency", "h", "UpgradeRequired", "W", "TooManyRequests", "S", "RequestHeaderFieldTooLarge", "I", "InternalServerError", C13832nb.f102296q, "NotImplemented", "y", "BadGateway", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ServiceUnavailable", "O", "GatewayTimeout", CampaignEx.JSON_KEY_AD_K, "VersionNotSupported", "Z", "VariantAlsoNegotiates", "Y", "InsufficientStorage", "m", "", "", "statusCodesMap", "Ljava/util/Map;", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: A */
        public final HttpStatusCode m147103A() {
            return HttpStatusCode.f167947g;
        }

        /* JADX INFO: renamed from: B */
        public final HttpStatusCode m147104B() {
            return HttpStatusCode.f167953m;
        }

        /* JADX INFO: renamed from: C */
        public final HttpStatusCode m147105C() {
            return HttpStatusCode.f167922K;
        }

        /* JADX INFO: renamed from: D */
        public final HttpStatusCode m147106D() {
            return HttpStatusCode.f167966z;
        }

        /* JADX INFO: renamed from: E */
        public final HttpStatusCode m147107E() {
            return HttpStatusCode.f167963w;
        }

        /* JADX INFO: renamed from: F */
        public final HttpStatusCode m147108F() {
            return HttpStatusCode.f167921J;
        }

        /* JADX INFO: renamed from: G */
        public final HttpStatusCode m147109G() {
            return HttpStatusCode.f167946f;
        }

        /* JADX INFO: renamed from: H */
        public final HttpStatusCode m147110H() {
            return HttpStatusCode.f167916E;
        }

        /* JADX INFO: renamed from: I */
        public final HttpStatusCode m147111I() {
            return HttpStatusCode.f167932U;
        }

        /* JADX INFO: renamed from: J */
        public final HttpStatusCode m147112J() {
            return HttpStatusCode.f167917F;
        }

        /* JADX INFO: renamed from: K */
        public final HttpStatusCode m147113K() {
            return HttpStatusCode.f167923L;
        }

        /* JADX INFO: renamed from: L */
        public final HttpStatusCode m147114L() {
            return HttpStatusCode.f167925N;
        }

        /* JADX INFO: renamed from: M */
        public final HttpStatusCode m147115M() {
            return HttpStatusCode.f167952l;
        }

        /* JADX INFO: renamed from: N */
        public final HttpStatusCode m147116N() {
            return HttpStatusCode.f167958r;
        }

        /* JADX INFO: renamed from: O */
        public final HttpStatusCode m147117O() {
            return HttpStatusCode.f167936Y;
        }

        /* JADX INFO: renamed from: P */
        public final HttpStatusCode m147118P() {
            return HttpStatusCode.f167961u;
        }

        /* JADX INFO: renamed from: Q */
        public final HttpStatusCode m147119Q() {
            return HttpStatusCode.f167944e;
        }

        /* JADX INFO: renamed from: R */
        public final HttpStatusCode m147120R() {
            return HttpStatusCode.f167962v;
        }

        /* JADX INFO: renamed from: S */
        public final HttpStatusCode m147121S() {
            return HttpStatusCode.f167931T;
        }

        /* JADX INFO: renamed from: T */
        public final HttpStatusCode m147122T() {
            return HttpStatusCode.f167965y;
        }

        /* JADX INFO: renamed from: U */
        public final HttpStatusCode m147123U() {
            return HttpStatusCode.f167927P;
        }

        /* JADX INFO: renamed from: V */
        public final HttpStatusCode m147124V() {
            return HttpStatusCode.f167924M;
        }

        /* JADX INFO: renamed from: W */
        public final HttpStatusCode m147125W() {
            return HttpStatusCode.f167930S;
        }

        /* JADX INFO: renamed from: X */
        public final HttpStatusCode m147126X() {
            return HttpStatusCode.f167960t;
        }

        /* JADX INFO: renamed from: Y */
        public final HttpStatusCode m147127Y() {
            return HttpStatusCode.f167939b0;
        }

        /* JADX INFO: renamed from: Z */
        public final HttpStatusCode m147128Z() {
            return HttpStatusCode.f167938a0;
        }

        /* JADX INFO: renamed from: a */
        public final HttpStatusCode m147129a() {
            return HttpStatusCode.f167949i;
        }

        /* JADX INFO: renamed from: b */
        public final HttpStatusCode m147130b() {
            return HttpStatusCode.f167935X;
        }

        /* JADX INFO: renamed from: c */
        public final HttpStatusCode m147131c() {
            return HttpStatusCode.f167964x;
        }

        /* JADX INFO: renamed from: d */
        public final HttpStatusCode m147132d() {
            return HttpStatusCode.f167918G;
        }

        /* JADX INFO: renamed from: e */
        public final HttpStatusCode m147133e() {
            return HttpStatusCode.f167942d;
        }

        /* JADX INFO: renamed from: f */
        public final HttpStatusCode m147134f() {
            return HttpStatusCode.f167948h;
        }

        /* JADX INFO: renamed from: g */
        public final HttpStatusCode m147135g() {
            return HttpStatusCode.f167926O;
        }

        /* JADX INFO: renamed from: h */
        public final HttpStatusCode m147136h() {
            return HttpStatusCode.f167929R;
        }

        /* JADX INFO: renamed from: i */
        public final HttpStatusCode m147137i() {
            return HttpStatusCode.f167912A;
        }

        /* JADX INFO: renamed from: j */
        public final HttpStatusCode m147138j() {
            return HttpStatusCode.f167957q;
        }

        /* JADX INFO: renamed from: k */
        public final HttpStatusCode m147139k() {
            return HttpStatusCode.f167937Z;
        }

        /* JADX INFO: renamed from: l */
        public final HttpStatusCode m147140l() {
            return HttpStatusCode.f167919H;
        }

        /* JADX INFO: renamed from: m */
        public final HttpStatusCode m147141m() {
            return HttpStatusCode.f167941c0;
        }

        /* JADX INFO: renamed from: n */
        public final HttpStatusCode m147142n() {
            return HttpStatusCode.f167933V;
        }

        /* JADX INFO: renamed from: o */
        public final HttpStatusCode m147143o() {
            return HttpStatusCode.f167920I;
        }

        /* JADX INFO: renamed from: p */
        public final HttpStatusCode m147144p() {
            return HttpStatusCode.f167928Q;
        }

        /* JADX INFO: renamed from: q */
        public final HttpStatusCode m147145q() {
            return HttpStatusCode.f167914C;
        }

        /* JADX INFO: renamed from: r */
        public final HttpStatusCode m147146r() {
            return HttpStatusCode.f167956p;
        }

        /* JADX INFO: renamed from: s */
        public final HttpStatusCode m147147s() {
            return HttpStatusCode.f167954n;
        }

        /* JADX INFO: renamed from: t */
        public final HttpStatusCode m147148t() {
            return HttpStatusCode.f167955o;
        }

        /* JADX INFO: renamed from: u */
        public final HttpStatusCode m147149u() {
            return HttpStatusCode.f167951k;
        }

        /* JADX INFO: renamed from: v */
        public final HttpStatusCode m147150v() {
            return HttpStatusCode.f167950j;
        }

        /* JADX INFO: renamed from: w */
        public final HttpStatusCode m147151w() {
            return HttpStatusCode.f167915D;
        }

        /* JADX INFO: renamed from: x */
        public final HttpStatusCode m147152x() {
            return HttpStatusCode.f167913B;
        }

        /* JADX INFO: renamed from: y */
        public final HttpStatusCode m147153y() {
            return HttpStatusCode.f167934W;
        }

        /* JADX INFO: renamed from: z */
        public final HttpStatusCode m147154z() {
            return HttpStatusCode.f167959s;
        }
    }

    static {
        List listM147155a = HttpStatusCodeKt.m147155a();
        f167943d0 = listM147155a;
        List list = listM147155a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(Integer.valueOf(((HttpStatusCode) obj).value), obj);
        }
        f167945e0 = linkedHashMap;
    }

    public HttpStatusCode(int i3, String description) {
        Intrinsics.m151744j(description, "description");
        this.value = i3;
        this.description = description;
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        return (other instanceof HttpStatusCode) && ((HttpStatusCode) other).value == this.value;
    }

    public int hashCode() {
        return this.value;
    }

    public String toString() {
        return this.value + ' ' + this.description;
    }
}
