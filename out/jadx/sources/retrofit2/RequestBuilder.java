package retrofit2;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.EOFException;
import java.io.IOException;
import java.util.regex.Pattern;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes8.dex */
final class RequestBuilder {

    /* JADX INFO: renamed from: l */
    private static final char[] f187713l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: m */
    private static final Pattern f187714m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a */
    private final String f187715a;

    /* JADX INFO: renamed from: b */
    private final HttpUrl f187716b;

    /* JADX INFO: renamed from: c */
    private String f187717c;

    /* JADX INFO: renamed from: d */
    private HttpUrl.Builder f187718d;

    /* JADX INFO: renamed from: e */
    private final Request.Builder f187719e = new Request.Builder();

    /* JADX INFO: renamed from: f */
    private final Headers.Builder f187720f;

    /* JADX INFO: renamed from: g */
    private MediaType f187721g;

    /* JADX INFO: renamed from: h */
    private final boolean f187722h;

    /* JADX INFO: renamed from: i */
    private MultipartBody.Builder f187723i;

    /* JADX INFO: renamed from: j */
    private FormBody.Builder f187724j;

    /* JADX INFO: renamed from: k */
    private RequestBody f187725k;

    /* JADX INFO: loaded from: classes13.dex */
    private static class ContentTypeOverridingRequestBody extends RequestBody {

        /* JADX INFO: renamed from: a */
        private final RequestBody f187726a;

        /* JADX INFO: renamed from: b */
        private final MediaType f187727b;

        ContentTypeOverridingRequestBody(RequestBody requestBody, MediaType mediaType) {
            this.f187726a = requestBody;
            this.f187727b = mediaType;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return this.f187726a.contentLength();
        }

        @Override // okhttp3.RequestBody
        /* JADX INFO: renamed from: contentType */
        public MediaType getContentType() {
            return this.f187727b;
        }

        @Override // okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink) throws IOException {
            this.f187726a.writeTo(bufferedSink);
        }
    }

    RequestBuilder(String str, HttpUrl httpUrl, String str2, Headers headers, MediaType mediaType, boolean z2, boolean z3, boolean z4) {
        this.f187715a = str;
        this.f187716b = httpUrl;
        this.f187717c = str2;
        this.f187721g = mediaType;
        this.f187722h = z2;
        if (headers != null) {
            this.f187720f = headers.newBuilder();
        } else {
            this.f187720f = new Headers.Builder();
        }
        if (z3) {
            this.f187724j = new FormBody.Builder();
        } else if (z4) {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.f187723i = builder;
            builder.setType(MultipartBody.FORM);
        }
    }

    /* JADX INFO: renamed from: i */
    private static String m165490i(String str, boolean z2) throws EOFException {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z2 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, 0, iCharCount);
                m165491j(buffer, str, iCharCount, length, z2);
                return buffer.readUtf8();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    /* JADX INFO: renamed from: j */
    private static void m165491j(Buffer buffer, String str, int i3, int i4, boolean z2) throws EOFException {
        Buffer buffer2 = null;
        while (i3 < i4) {
            int iCodePointAt = str.codePointAt(i3);
            if (!z2 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z2 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (buffer2 == null) {
                        buffer2 = new Buffer();
                    }
                    buffer2.writeUtf8CodePoint(iCodePointAt);
                    while (!buffer2.exhausted()) {
                        byte b3 = buffer2.readByte();
                        buffer.writeByte(37);
                        char[] cArr = f187713l;
                        buffer.writeByte((int) cArr[((b3 & 255) >> 4) & 15]);
                        buffer.writeByte((int) cArr[b3 & Ascii.f52489SI]);
                    }
                } else {
                    buffer.writeUtf8CodePoint(iCodePointAt);
                }
            }
            i3 += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: a */
    void m165492a(String str, String str2, boolean z2) {
        if (z2) {
            this.f187724j.addEncoded(str, str2);
        } else {
            this.f187724j.add(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    void m165493b(String str, String str2, boolean z2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            if (z2) {
                this.f187720f.addUnsafeNonAscii(str, str2);
                return;
            } else {
                this.f187720f.add(str, str2);
                return;
            }
        }
        try {
            this.f187721g = MediaType.get(str2);
        } catch (IllegalArgumentException e3) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e3);
        }
    }

    /* JADX INFO: renamed from: c */
    void m165494c(Headers headers) {
        this.f187720f.addAll(headers);
    }

    /* JADX INFO: renamed from: d */
    void m165495d(Headers headers, RequestBody requestBody) {
        this.f187723i.addPart(headers, requestBody);
    }

    /* JADX INFO: renamed from: e */
    void m165496e(MultipartBody.Part part) {
        this.f187723i.addPart(part);
    }

    /* JADX INFO: renamed from: f */
    void m165497f(String str, String str2, boolean z2) {
        if (this.f187717c == null) {
            throw new AssertionError();
        }
        String strM165490i = m165490i(str2, z2);
        String strReplace = this.f187717c.replace("{" + str + "}", strM165490i);
        if (!f187714m.matcher(strReplace).matches()) {
            this.f187717c = strReplace;
            return;
        }
        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
    }

    /* JADX INFO: renamed from: g */
    void m165498g(String str, String str2, boolean z2) {
        String str3 = this.f187717c;
        if (str3 != null) {
            HttpUrl.Builder builderNewBuilder = this.f187716b.newBuilder(str3);
            this.f187718d = builderNewBuilder;
            if (builderNewBuilder == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f187716b + ", Relative: " + this.f187717c);
            }
            this.f187717c = null;
        }
        if (z2) {
            this.f187718d.addEncodedQueryParameter(str, str2);
        } else {
            this.f187718d.addQueryParameter(str, str2);
        }
    }

    /* JADX INFO: renamed from: h */
    void m165499h(Class cls, Object obj) {
        this.f187719e.tag(cls, obj);
    }

    /* JADX INFO: renamed from: k */
    Request.Builder m165500k() {
        HttpUrl httpUrlResolve;
        HttpUrl.Builder builder = this.f187718d;
        if (builder != null) {
            httpUrlResolve = builder.build();
        } else {
            httpUrlResolve = this.f187716b.resolve(this.f187717c);
            if (httpUrlResolve == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f187716b + ", Relative: " + this.f187717c);
            }
        }
        RequestBody contentTypeOverridingRequestBody = this.f187725k;
        if (contentTypeOverridingRequestBody == null) {
            FormBody.Builder builder2 = this.f187724j;
            if (builder2 != null) {
                contentTypeOverridingRequestBody = builder2.build();
            } else {
                MultipartBody.Builder builder3 = this.f187723i;
                if (builder3 != null) {
                    contentTypeOverridingRequestBody = builder3.build();
                } else if (this.f187722h) {
                    contentTypeOverridingRequestBody = RequestBody.create((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = this.f187721g;
        if (mediaType != null) {
            if (contentTypeOverridingRequestBody != null) {
                contentTypeOverridingRequestBody = new ContentTypeOverridingRequestBody(contentTypeOverridingRequestBody, mediaType);
            } else {
                this.f187720f.add("Content-Type", mediaType.getMediaType());
            }
        }
        return this.f187719e.url(httpUrlResolve).headers(this.f187720f.build()).method(this.f187715a, contentTypeOverridingRequestBody);
    }

    /* JADX INFO: renamed from: l */
    void m165501l(RequestBody requestBody) {
        this.f187725k = requestBody;
    }

    /* JADX INFO: renamed from: m */
    void m165502m(Object obj) {
        this.f187717c = obj.toString();
    }
}
