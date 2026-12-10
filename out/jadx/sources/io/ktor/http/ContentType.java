package io.ktor.http;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u001c2\u00020\u0001:\b\u001f !\"#$%&B1\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006'"}, m150671d2 = {"Lio/ktor/http/ContentType;", "Lio/ktor/http/HeaderValueWithParameters;", "", "contentType", "contentSubtype", "existingContent", "", "Lio/ktor/http/HeaderValueParam;", "parameters", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "name", "value", "", "g", "(Ljava/lang/String;Ljava/lang/String;)Z", "h", "(Ljava/lang/String;Ljava/lang/String;)Lio/ktor/http/ContentType;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "f", "()Ljava/lang/String;", "e", "Application", "Audio", "Companion", "Image", "Message", "MultiPart", "Text", "Video", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ContentType extends HeaderValueWithParameters {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    private static final ContentType f167646g = new ContentType("*", "*", null, 4, null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String contentType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String contentSubtype;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bE\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b#\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b/\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b5\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b;\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010B\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\bA\u0010\bR\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010H\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\bG\u0010\b¨\u0006I"}, m150671d2 = {"Lio/ktor/http/ContentType$Application;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "getAtom", "Atom", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getCbor", "Cbor", "e", "getJson", "Json", "f", "getHalJson", "HalJson", "g", "getJavaScript", "JavaScript", "h", "a", "OctetStream", "i", "getFontWoff", "FontWoff", "j", "getRss", "Rss", CampaignEx.JSON_KEY_AD_K, "getXml", "Xml", "l", "getXml_Dtd", "Xml_Dtd", "m", "getZip", "Zip", C13832nb.f102296q, "getGZip", "GZip", "o", "getFormUrlEncoded", "FormUrlEncoded", TtmlNode.TAG_P, "getPdf", "Pdf", CampaignEx.JSON_KEY_AD_Q, "getXlsx", "Xlsx", "r", "getDocx", "Docx", "s", "getPptx", "Pptx", "t", "getProtoBuf", "ProtoBuf", "u", "getWasm", "Wasm", "v", "getProblemJson", "ProblemJson", "w", "getProblemXml", "ProblemXml", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Application {

        /* JADX INFO: renamed from: a */
        public static final Application f167649a = new Application();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final ContentType Any;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final ContentType Atom;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final ContentType Cbor;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final ContentType Json;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private static final ContentType HalJson;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private static final ContentType JavaScript;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private static final ContentType OctetStream;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private static final ContentType FontWoff;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private static final ContentType Rss;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private static final ContentType Xml;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private static final ContentType Xml_Dtd;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private static final ContentType Zip;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private static final ContentType GZip;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private static final ContentType FormUrlEncoded;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        private static final ContentType Pdf;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        private static final ContentType Xlsx;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        private static final ContentType Docx;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        private static final ContentType Pptx;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        private static final ContentType ProtoBuf;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        private static final ContentType Wasm;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        private static final ContentType ProblemJson;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        private static final ContentType ProblemXml;

        static {
            int i3 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
            List list = null;
            Any = new ContentType("application", "*", list, i3, defaultConstructorMarker);
            int i4 = 4;
            DefaultConstructorMarker defaultConstructorMarker2 = null;
            List list2 = null;
            Atom = new ContentType("application", "atom+xml", list2, i4, defaultConstructorMarker2);
            Cbor = new ContentType("application", "cbor", list, i3, defaultConstructorMarker);
            Json = new ContentType("application", "json", list2, i4, defaultConstructorMarker2);
            HalJson = new ContentType("application", "hal+json", list, i3, defaultConstructorMarker);
            JavaScript = new ContentType("application", "javascript", list2, i4, defaultConstructorMarker2);
            OctetStream = new ContentType("application", "octet-stream", list, i3, defaultConstructorMarker);
            FontWoff = new ContentType("application", "font-woff", list2, i4, defaultConstructorMarker2);
            Rss = new ContentType("application", "rss+xml", list, i3, defaultConstructorMarker);
            Xml = new ContentType("application", "xml", list2, i4, defaultConstructorMarker2);
            Xml_Dtd = new ContentType("application", "xml-dtd", list, i3, defaultConstructorMarker);
            Zip = new ContentType("application", "zip", list2, i4, defaultConstructorMarker2);
            GZip = new ContentType("application", "gzip", list, i3, defaultConstructorMarker);
            FormUrlEncoded = new ContentType("application", "x-www-form-urlencoded", list2, i4, defaultConstructorMarker2);
            Pdf = new ContentType("application", "pdf", list, i3, defaultConstructorMarker);
            Xlsx = new ContentType("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet", list2, i4, defaultConstructorMarker2);
            Docx = new ContentType("application", "vnd.openxmlformats-officedocument.wordprocessingml.document", list, i3, defaultConstructorMarker);
            Pptx = new ContentType("application", "vnd.openxmlformats-officedocument.presentationml.presentation", list2, i4, defaultConstructorMarker2);
            ProtoBuf = new ContentType("application", "protobuf", list, i3, defaultConstructorMarker);
            Wasm = new ContentType("application", "wasm", list2, i4, defaultConstructorMarker2);
            ProblemJson = new ContentType("application", "problem+json", list, i3, defaultConstructorMarker);
            ProblemXml = new ContentType("application", "problem+xml", list2, i4, defaultConstructorMarker2);
        }

        private Application() {
        }

        /* JADX INFO: renamed from: a */
        public final ContentType m146872a() {
            return OctetStream;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b¨\u0006\u0013"}, m150671d2 = {"Lio/ktor/http/ContentType$Audio;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "getMP4", "MP4", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getMPEG", "MPEG", "e", "getOGG", "OGG", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Audio {

        /* JADX INFO: renamed from: a */
        public static final Audio f167672a = new Audio();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final ContentType Any;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final ContentType MP4;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final ContentType MPEG;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final ContentType OGG;

        static {
            int i3 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
            List list = null;
            Any = new ContentType("audio", "*", list, i3, defaultConstructorMarker);
            int i4 = 4;
            DefaultConstructorMarker defaultConstructorMarker2 = null;
            List list2 = null;
            MP4 = new ContentType("audio", "mp4", list2, i4, defaultConstructorMarker2);
            MPEG = new ContentType("audio", "mpeg", list, i3, defaultConstructorMarker);
            OGG = new ContentType("audio", "ogg", list2, i4, defaultConstructorMarker2);
        }

        private Audio() {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lio/ktor/http/ContentType$Companion;", "", "<init>", "()V", "", "value", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lio/ktor/http/ContentType;", "Any", "Lio/ktor/http/ContentType;", "a", "()Lio/ktor/http/ContentType;", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ContentType m146873a() {
            return ContentType.f167646g;
        }

        /* JADX INFO: renamed from: b */
        public final ContentType m146874b(String value) throws BadContentTypeFormatException {
            Intrinsics.m151744j(value, "value");
            if (StringsKt.m158041n0(value)) {
                return m146873a();
            }
            HeaderValueWithParameters.Companion companion = HeaderValueWithParameters.INSTANCE;
            HeaderValue headerValue = (HeaderValue) CollectionsKt.m151093G0(HttpHeaderValueParserKt.m146981b(value));
            String value2 = headerValue.getValue();
            List params = headerValue.getParams();
            int iJ0 = StringsKt.m158033j0(value2, '/', 0, false, 6, null);
            if (iJ0 == -1) {
                if (Intrinsics.m151739e(StringsKt.m158044o1(value2).toString(), "*")) {
                    return ContentType.INSTANCE.m146873a();
                }
                throw new BadContentTypeFormatException(value);
            }
            String strSubstring = value2.substring(0, iJ0);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String string = StringsKt.m158044o1(strSubstring).toString();
            if (string.length() == 0) {
                throw new BadContentTypeFormatException(value);
            }
            String strSubstring2 = value2.substring(iJ0 + 1);
            Intrinsics.m151743i(strSubstring2, "this as java.lang.String).substring(startIndex)");
            String string2 = StringsKt.m158044o1(strSubstring2).toString();
            if (StringsKt.m158005V(string, ' ', false, 2, null) || StringsKt.m158005V(string2, ' ', false, 2, null)) {
                throw new BadContentTypeFormatException(value);
            }
            if (string2.length() == 0 || StringsKt.m158005V(string2, '/', false, 2, null)) {
                throw new BadContentTypeFormatException(value);
            }
            return new ContentType(string, string2, params);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\b¨\u0006\u0019"}, m150671d2 = {"Lio/ktor/http/ContentType$Image;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "getGIF", "GIF", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getJPEG", "JPEG", "e", "getPNG", "PNG", "f", "getSVG", "SVG", "g", "getXIcon", "XIcon", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Image {

        /* JADX INFO: renamed from: a */
        public static final Image f167677a = new Image();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final ContentType Any;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final ContentType GIF;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final ContentType JPEG;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final ContentType PNG;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private static final ContentType SVG;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private static final ContentType XIcon;

        static {
            int i3 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
            List list = null;
            Any = new ContentType("image", "*", list, i3, defaultConstructorMarker);
            int i4 = 4;
            DefaultConstructorMarker defaultConstructorMarker2 = null;
            List list2 = null;
            GIF = new ContentType("image", "gif", list2, i4, defaultConstructorMarker2);
            JPEG = new ContentType("image", "jpeg", list, i3, defaultConstructorMarker);
            PNG = new ContentType("image", "png", list2, i4, defaultConstructorMarker2);
            SVG = new ContentType("image", "svg+xml", list, i3, defaultConstructorMarker);
            XIcon = new ContentType("image", "x-icon", list2, i4, defaultConstructorMarker2);
        }

        private Image() {
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, m150671d2 = {"Lio/ktor/http/ContentType$Message;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "getHttp", "Http", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Message {

        /* JADX INFO: renamed from: a */
        public static final Message f167684a = new Message();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final ContentType Any = new ContentType(PglCryptUtils.KEY_MESSAGE, "*", null, 4, null);

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final ContentType Http = new ContentType(PglCryptUtils.KEY_MESSAGE, "http", null, 4, null);

        private Message() {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\b¨\u0006\u001f"}, m150671d2 = {"Lio/ktor/http/ContentType$MultiPart;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "getMixed", "Mixed", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getAlternative", "Alternative", "e", "getRelated", "Related", "f", "getFormData", "FormData", "g", "getSigned", "Signed", "h", "getEncrypted", "Encrypted", "i", "getByteRanges", "ByteRanges", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class MultiPart {

        /* JADX INFO: renamed from: a */
        public static final MultiPart f167687a = new MultiPart();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final ContentType Any;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final ContentType Mixed;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final ContentType Alternative;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final ContentType Related;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private static final ContentType FormData;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private static final ContentType Signed;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private static final ContentType Encrypted;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private static final ContentType ByteRanges;

        static {
            int i3 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
            List list = null;
            Any = new ContentType("multipart", "*", list, i3, defaultConstructorMarker);
            int i4 = 4;
            DefaultConstructorMarker defaultConstructorMarker2 = null;
            List list2 = null;
            Mixed = new ContentType("multipart", "mixed", list2, i4, defaultConstructorMarker2);
            Alternative = new ContentType("multipart", "alternative", list, i3, defaultConstructorMarker);
            Related = new ContentType("multipart", "related", list2, i4, defaultConstructorMarker2);
            FormData = new ContentType("multipart", "form-data", list, i3, defaultConstructorMarker);
            Signed = new ContentType("multipart", "signed", list2, i4, defaultConstructorMarker2);
            Encrypted = new ContentType("multipart", "encrypted", list, i3, defaultConstructorMarker);
            ByteRanges = new ContentType("multipart", "byteranges", list2, i4, defaultConstructorMarker2);
        }

        private MultiPart() {
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\b¨\u0006\""}, m150671d2 = {"Lio/ktor/http/ContentType$Text;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "a", "Plain", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getCSS", "CSS", "e", "getCSV", "CSV", "f", "getHtml", "Html", "g", "getJavaScript", "JavaScript", "h", "getVCard", "VCard", "i", "getXml", "Xml", "j", "getEventStream", "EventStream", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Text {

        /* JADX INFO: renamed from: a */
        public static final Text f167696a = new Text();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final ContentType Any;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final ContentType Plain;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final ContentType CSS;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final ContentType CSV;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private static final ContentType Html;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private static final ContentType JavaScript;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private static final ContentType VCard;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private static final ContentType Xml;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private static final ContentType EventStream;

        static {
            int i3 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
            List list = null;
            Any = new ContentType("text", "*", list, i3, defaultConstructorMarker);
            int i4 = 4;
            DefaultConstructorMarker defaultConstructorMarker2 = null;
            List list2 = null;
            Plain = new ContentType("text", "plain", list2, i4, defaultConstructorMarker2);
            CSS = new ContentType("text", "css", list, i3, defaultConstructorMarker);
            CSV = new ContentType("text", "csv", list2, i4, defaultConstructorMarker2);
            Html = new ContentType("text", "html", list, i3, defaultConstructorMarker);
            JavaScript = new ContentType("text", "javascript", list2, i4, defaultConstructorMarker2);
            VCard = new ContentType("text", "vcard", list, i3, defaultConstructorMarker);
            Xml = new ContentType("text", "xml", list2, i4, defaultConstructorMarker2);
            EventStream = new ContentType("text", "event-stream", list, i3, defaultConstructorMarker);
        }

        private Text() {
        }

        /* JADX INFO: renamed from: a */
        public final ContentType m146875a() {
            return Plain;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/http/ContentType$Video;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "getMPEG", "MPEG", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getMP4", "MP4", "e", "getOGG", "OGG", "f", "getQuickTime", "QuickTime", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Video {

        /* JADX INFO: renamed from: a */
        public static final Video f167706a = new Video();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final ContentType Any;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final ContentType MPEG;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final ContentType MP4;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final ContentType OGG;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private static final ContentType QuickTime;

        static {
            int i3 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
            List list = null;
            Any = new ContentType("video", "*", list, i3, defaultConstructorMarker);
            int i4 = 4;
            DefaultConstructorMarker defaultConstructorMarker2 = null;
            List list2 = null;
            MPEG = new ContentType("video", "mpeg", list2, i4, defaultConstructorMarker2);
            MP4 = new ContentType("video", "mp4", list, i3, defaultConstructorMarker);
            OGG = new ContentType("video", "ogg", list2, i4, defaultConstructorMarker2);
            QuickTime = new ContentType("video", "quicktime", list, i3, defaultConstructorMarker);
        }

        private Video() {
        }
    }

    private ContentType(String str, String str2, String str3, List list) {
        super(str3, list);
        this.contentType = str;
        this.contentSubtype = str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentType(String contentType, String contentSubtype, List parameters) {
        this(contentType, contentSubtype, contentType + '/' + contentSubtype, parameters);
        Intrinsics.m151744j(contentType, "contentType");
        Intrinsics.m151744j(contentSubtype, "contentSubtype");
        Intrinsics.m151744j(parameters, "parameters");
    }

    public /* synthetic */ ContentType(String str, String str2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? CollectionsKt.m151042n() : list);
    }

    /* JADX INFO: renamed from: g */
    private final boolean m146868g(String name, String value) {
        int size = getParameters().size();
        if (size == 0) {
            return false;
        }
        if (size != 1) {
            List<HeaderValueParam> listM146965b = getParameters();
            if ((listM146965b instanceof Collection) && listM146965b.isEmpty()) {
                return false;
            }
            for (HeaderValueParam headerValueParam : listM146965b) {
                if (!StringsKt.m157954A(headerValueParam.getName(), name, true) || !StringsKt.m157954A(headerValueParam.getValue(), value, true)) {
                }
            }
            return false;
        }
        HeaderValueParam headerValueParam2 = (HeaderValueParam) getParameters().get(0);
        if (!StringsKt.m157954A(headerValueParam2.getName(), name, true) || !StringsKt.m157954A(headerValueParam2.getValue(), value, true)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getContentSubtype() {
        return this.contentSubtype;
    }

    public boolean equals(Object other) {
        if (other instanceof ContentType) {
            ContentType contentType = (ContentType) other;
            if (StringsKt.m157954A(this.contentType, contentType.contentType, true) && StringsKt.m157954A(this.contentSubtype, contentType.contentSubtype, true) && Intrinsics.m151739e(getParameters(), contentType.getParameters())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: h */
    public final ContentType m146871h(String name, String value) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(value, "value");
        return m146868g(name, value) ? this : new ContentType(this.contentType, this.contentSubtype, getContent(), CollectionsKt.m151107U0(getParameters(), new HeaderValueParam(name, value)));
    }

    public int hashCode() {
        String str = this.contentType;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.m151743i(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.contentSubtype.toLowerCase(locale);
        Intrinsics.m151743i(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return iHashCode + (iHashCode * 31) + lowerCase2.hashCode() + (getParameters().hashCode() * 31);
    }
}
