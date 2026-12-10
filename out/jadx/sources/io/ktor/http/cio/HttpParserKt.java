package io.ktor.http.cio;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.http.cio.internals.MutableRange;
import io.ktor.http.cio.internals.TokenizerKt;
import io.ktor.utils.p391io.ByteReadChannel;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0001\n\u0002\b\r\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a/\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0080@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001a\u001a\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010#\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b#\u0010$\u001a/\u0010*\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+\u001a\u001f\u0010,\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b,\u0010-\u001a\u001f\u0010.\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b.\u0010/\u001a\u001f\u00100\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b0\u00101\u001a\u0017\u00102\u001a\u00020 2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b2\u00103\u001a\u0017\u00105\u001a\u00020)2\u0006\u00104\u001a\u00020\u000fH\u0002¢\u0006\u0004\b5\u00106\"\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020'078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00108\"\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010<\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006>"}, m150671d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/http/cio/Request;", "l", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/cio/Response;", "m", "Lio/ktor/http/cio/HttpHeadersMap;", "h", "Lio/ktor/http/cio/internals/CharArrayBuilder;", "builder", "Lio/ktor/http/cio/internals/MutableRange;", "range", "g", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/http/cio/internals/CharArrayBuilder;Lio/ktor/http/cio/internals/MutableRange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "host", "", "s", "(Ljava/lang/CharSequence;)V", "text", "Lio/ktor/http/HttpMethod;", "j", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)Lio/ktor/http/HttpMethod;", CampaignEx.JSON_KEY_AD_K, "o", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)Ljava/lang/CharSequence;", TtmlNode.TAG_P, "", C13832nb.f102296q, "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)I", "code", "", CampaignEx.JSON_KEY_AD_Q, "(I)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/http/cio/internals/CharArrayBuilder;Lio/ktor/http/cio/internals/MutableRange;)I", "index", "start", "", "ch", "", "e", "(Lio/ktor/http/cio/internals/CharArrayBuilder;IIC)Ljava/lang/Void;", "f", "(Lio/ktor/http/cio/internals/CharArrayBuilder;Lio/ktor/http/cio/internals/MutableRange;)V", "c", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)Ljava/lang/Void;", "a", "(Ljava/lang/CharSequence;C)Ljava/lang/Void;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(C)Z", "result", "r", "(Ljava/lang/CharSequence;)Ljava/lang/Void;", "", "Ljava/util/Set;", "hostForbiddenSymbols", "Lio/ktor/http/cio/internals/AsciiCharTree;", "", "Lio/ktor/http/cio/internals/AsciiCharTree;", "versions", "ktor-http-cio"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpParserKt {

    /* JADX INFO: renamed from: a */
    private static final Set f168160a = SetsKt.m151246i('/', '?', '#', '@');

    /* JADX INFO: renamed from: b */
    private static final AsciiCharTree f168161b = AsciiCharTree.INSTANCE.m147424a(CollectionsKt.m151045q("HTTP/1.0", "HTTP/1.1"));

    /* JADX INFO: renamed from: a */
    private static final Void m147362a(CharSequence charSequence, char c3) {
        throw new ParserException("Character with code " + (c3 & 255) + " is not allowed in header names, \n" + ((Object) charSequence));
    }

    /* JADX INFO: renamed from: b */
    private static final boolean m147363b(char c3) {
        return Intrinsics.m151746l(c3, 32) <= 0 || StringsKt.m158005V("\"(),/:;<=>?@[\\]{}", c3, false, 2, null);
    }

    /* JADX INFO: renamed from: c */
    private static final Void m147364c(CharSequence charSequence, MutableRange mutableRange) {
        throw new ParserException("No colon in HTTP header in " + charSequence.subSequence(mutableRange.getStart(), mutableRange.getEnd()).toString() + " in builder: \n" + ((Object) charSequence));
    }

    /* JADX INFO: renamed from: d */
    public static final int m147365d(CharArrayBuilder text, MutableRange range) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(range, "range");
        int end = range.getEnd();
        for (int start = range.getStart(); start < end; start++) {
            char cCharAt = text.charAt(start);
            if (cCharAt == ':' && start != range.getStart()) {
                range.m147470d(start + 1);
                return start;
            }
            if (m147363b(cCharAt)) {
                m147366e(text, start, range.getStart(), cCharAt);
                throw new KotlinNothingValueException();
            }
        }
        m147364c(text, range);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: e */
    private static final Void m147366e(CharArrayBuilder charArrayBuilder, int i3, int i4, char c3) {
        if (c3 == ':') {
            throw new ParserException("Empty header names are not allowed as per RFC7230.");
        }
        if (i3 == i4) {
            throw new ParserException("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.");
        }
        m147362a(charArrayBuilder, c3);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: f */
    public static final void m147367f(CharArrayBuilder text, MutableRange range) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(range, "range");
        int start = range.getStart();
        int end = range.getEnd();
        int iM147474d = TokenizerKt.m147474d(text, start, end);
        if (iM147474d >= end) {
            range.m147470d(end);
            return;
        }
        int i3 = iM147474d;
        int i4 = i3;
        while (i3 < end) {
            char cCharAt = text.charAt(i3);
            if (cCharAt != '\t' && cCharAt != ' ') {
                if (cCharAt == '\r' || cCharAt == '\n') {
                    m147362a(text, cCharAt);
                    throw new KotlinNothingValueException();
                }
                i4 = i3;
            }
            i3++;
        }
        range.m147470d(iM147474d);
        range.m147469c(i4 + 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:25:0x0080 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:23:0x0078, B:25:0x0080, B:29:0x0088, B:32:0x009c, B:19:0x0062, B:33:0x00c4, B:34:0x00cb, B:35:0x00cc, B:37:0x00d8), top: B:41:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0088 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:23:0x0078, B:25:0x0080, B:29:0x0088, B:32:0x009c, B:19:0x0062, B:33:0x00c4, B:34:0x00cb, B:35:0x00cc, B:37:0x00d8), top: B:41:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x009c A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:23:0x0078, B:25:0x0080, B:29:0x0088, B:32:0x009c, B:19:0x0062, B:33:0x00c4, B:34:0x00cb, B:35:0x00cc, B:37:0x00d8), top: B:41:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0073 -> B:41:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: g */
    public static final java.lang.Object m147368g(io.ktor.utils.p391io.ByteReadChannel r18, io.ktor.http.cio.internals.CharArrayBuilder r19, io.ktor.http.cio.internals.MutableRange r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HttpParserKt.m147368g(io.ktor.utils.io.ByteReadChannel, io.ktor.http.cio.internals.CharArrayBuilder, io.ktor.http.cio.internals.MutableRange, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: h */
    public static final Object m147369h(ByteReadChannel byteReadChannel, Continuation continuation) {
        HttpParserKt$parseHeaders$1 httpParserKt$parseHeaders$1;
        CharArrayBuilder charArrayBuilder;
        if (continuation instanceof HttpParserKt$parseHeaders$1) {
            httpParserKt$parseHeaders$1 = (HttpParserKt$parseHeaders$1) continuation;
            int i3 = httpParserKt$parseHeaders$1.f168164n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpParserKt$parseHeaders$1.f168164n = i3 - Integer.MIN_VALUE;
            } else {
                httpParserKt$parseHeaders$1 = new HttpParserKt$parseHeaders$1(continuation);
            }
        } else {
            httpParserKt$parseHeaders$1 = new HttpParserKt$parseHeaders$1(continuation);
        }
        HttpParserKt$parseHeaders$1 httpParserKt$parseHeaders$2 = httpParserKt$parseHeaders$1;
        Object obj = httpParserKt$parseHeaders$2.f168163m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpParserKt$parseHeaders$2.f168164n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            CharArrayBuilder charArrayBuilder2 = new CharArrayBuilder(null, 1, null);
            httpParserKt$parseHeaders$2.f168162l = charArrayBuilder2;
            httpParserKt$parseHeaders$2.f168164n = 1;
            Object objM147370i = m147370i(byteReadChannel, charArrayBuilder2, null, httpParserKt$parseHeaders$2, 4, null);
            if (objM147370i == objF) {
                return objF;
            }
            obj = objM147370i;
            charArrayBuilder = charArrayBuilder2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            charArrayBuilder = (CharArrayBuilder) httpParserKt$parseHeaders$2.f168162l;
            ResultKt.m150695b(obj);
        }
        HttpHeadersMap httpHeadersMap = (HttpHeadersMap) obj;
        return httpHeadersMap == null ? new HttpHeadersMap(charArrayBuilder) : httpHeadersMap;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Object m147370i(ByteReadChannel byteReadChannel, CharArrayBuilder charArrayBuilder, MutableRange mutableRange, Continuation continuation, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            mutableRange = new MutableRange(0, 0);
        }
        return m147368g(byteReadChannel, charArrayBuilder, mutableRange, continuation);
    }

    /* JADX INFO: renamed from: j */
    private static final HttpMethod m147371j(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.m147473c(charSequence, mutableRange);
        HttpMethod httpMethod = (HttpMethod) CollectionsKt.m151113a1(AsciiCharTree.m147421b(CharsKt.m147455c(), charSequence, mutableRange.getStart(), mutableRange.getEnd(), false, new Function2<Character, Integer, Boolean>() { // from class: io.ktor.http.cio.HttpParserKt$parseHttpMethod$exact$1
            /* JADX INFO: renamed from: b */
            public final Boolean m147381b(char c3, int i3) {
                return Boolean.valueOf(c3 == ' ');
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m147381b(((Character) obj).charValue(), ((Number) obj2).intValue());
            }
        }, 8, null));
        if (httpMethod == null) {
            return m147372k(charSequence, mutableRange);
        }
        mutableRange.m147470d(mutableRange.getStart() + httpMethod.getValue().length());
        return httpMethod;
    }

    /* JADX INFO: renamed from: k */
    private static final HttpMethod m147372k(CharSequence charSequence, MutableRange mutableRange) {
        return new HttpMethod(TokenizerKt.m147472b(charSequence, mutableRange).toString());
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0093 A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x0039, B:44:0x00de, B:47:0x00e4, B:29:0x008a, B:32:0x0093, B:34:0x00a4, B:36:0x00bd, B:38:0x00c3, B:40:0x00c9, B:49:0x00ec, B:50:0x00f3, B:51:0x00f4, B:52:0x00fb, B:53:0x00fc, B:54:0x0122, B:25:0x0076), top: B:60:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4 A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x0039, B:44:0x00de, B:47:0x00e4, B:29:0x008a, B:32:0x0093, B:34:0x00a4, B:36:0x00bd, B:38:0x00c3, B:40:0x00c9, B:49:0x00ec, B:50:0x00f3, B:51:0x00f4, B:52:0x00fb, B:53:0x00fc, B:54:0x0122, B:25:0x0076), top: B:60:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x0039, B:44:0x00de, B:47:0x00e4, B:29:0x008a, B:32:0x0093, B:34:0x00a4, B:36:0x00bd, B:38:0x00c3, B:40:0x00c9, B:49:0x00ec, B:50:0x00f3, B:51:0x00f4, B:52:0x00fb, B:53:0x00fc, B:54:0x0122, B:25:0x0076), top: B:60:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3 A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x0039, B:44:0x00de, B:47:0x00e4, B:29:0x008a, B:32:0x0093, B:34:0x00a4, B:36:0x00bd, B:38:0x00c3, B:40:0x00c9, B:49:0x00ec, B:50:0x00f3, B:51:0x00f4, B:52:0x00fb, B:53:0x00fc, B:54:0x0122, B:25:0x0076), top: B:60:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9 A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x0039, B:44:0x00de, B:47:0x00e4, B:29:0x008a, B:32:0x0093, B:34:0x00a4, B:36:0x00bd, B:38:0x00c3, B:40:0x00c9, B:49:0x00ec, B:50:0x00f3, B:51:0x00f4, B:52:0x00fb, B:53:0x00fc, B:54:0x0122, B:25:0x0076), top: B:60:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00da  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ec A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x0039, B:44:0x00de, B:47:0x00e4, B:29:0x008a, B:32:0x0093, B:34:0x00a4, B:36:0x00bd, B:38:0x00c3, B:40:0x00c9, B:49:0x00ec, B:50:0x00f3, B:51:0x00f4, B:52:0x00fb, B:53:0x00fc, B:54:0x0122, B:25:0x0076), top: B:60:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f4 A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x0039, B:44:0x00de, B:47:0x00e4, B:29:0x008a, B:32:0x0093, B:34:0x00a4, B:36:0x00bd, B:38:0x00c3, B:40:0x00c9, B:49:0x00ec, B:50:0x00f3, B:51:0x00f4, B:52:0x00fb, B:53:0x00fc, B:54:0x0122, B:25:0x0076), top: B:60:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x0039, B:44:0x00de, B:47:0x00e4, B:29:0x008a, B:32:0x0093, B:34:0x00a4, B:36:0x00bd, B:38:0x00c3, B:40:0x00c9, B:49:0x00ec, B:50:0x00f3, B:51:0x00f4, B:52:0x00fb, B:53:0x00fc, B:54:0x0122, B:25:0x0076), top: B:60:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0123  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [io.ktor.http.cio.HttpParserKt$parseRequest$1] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0087 -> B:29:0x008a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: l */
    public static final java.lang.Object m147373l(io.ktor.utils.p391io.ByteReadChannel r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HttpParserKt.m147373l(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ca A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:13:0x0037, B:36:0x00c6, B:38:0x00ca, B:40:0x00d2), top: B:50:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public static final Object m147374m(ByteReadChannel byteReadChannel, Continuation continuation) throws Throwable {
        HttpParserKt$parseResponse$1 httpParserKt$parseResponse$1;
        CharArrayBuilder charArrayBuilder;
        ByteReadChannel byteReadChannel2;
        MutableRange mutableRange;
        CharArrayBuilder charArrayBuilder2;
        CharSequence charSequence;
        int i3;
        CharSequence charSequence2;
        HttpHeadersMap httpHeadersMap;
        HttpHeadersMap httpHeadersMap2;
        if (continuation instanceof HttpParserKt$parseResponse$1) {
            httpParserKt$parseResponse$1 = (HttpParserKt$parseResponse$1) continuation;
            int i4 = httpParserKt$parseResponse$1.f168183q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                httpParserKt$parseResponse$1.f168183q = i4 - Integer.MIN_VALUE;
            } else {
                httpParserKt$parseResponse$1 = new HttpParserKt$parseResponse$1(continuation);
            }
        } else {
            httpParserKt$parseResponse$1 = new HttpParserKt$parseResponse$1(continuation);
        }
        Object obj = httpParserKt$parseResponse$1.f168182p;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = httpParserKt$parseResponse$1.f168183q;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            CharArrayBuilder charArrayBuilder3 = new CharArrayBuilder(null, 1, null);
            MutableRange mutableRange2 = new MutableRange(0, 0);
            try {
                httpParserKt$parseResponse$1.f168178l = byteReadChannel;
                httpParserKt$parseResponse$1.f168179m = charArrayBuilder3;
                httpParserKt$parseResponse$1.f168180n = mutableRange2;
                httpParserKt$parseResponse$1.f168183q = 1;
                Object objMo148415D = byteReadChannel.mo148415D(charArrayBuilder3, Segment.SIZE, httpParserKt$parseResponse$1);
                if (objMo148415D == objF) {
                    return objF;
                }
                byteReadChannel2 = byteReadChannel;
                mutableRange = mutableRange2;
                charArrayBuilder2 = charArrayBuilder3;
                obj = objMo148415D;
            } catch (Throwable th) {
                th = th;
                charArrayBuilder = charArrayBuilder3;
                charArrayBuilder.m147445o();
                throw th;
            }
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = httpParserKt$parseResponse$1.f168181o;
                CharSequence charSequence3 = (CharSequence) httpParserKt$parseResponse$1.f168180n;
                CharSequence charSequence4 = (CharSequence) httpParserKt$parseResponse$1.f168179m;
                charArrayBuilder = (CharArrayBuilder) httpParserKt$parseResponse$1.f168178l;
                try {
                    ResultKt.m150695b(obj);
                    i3 = i6;
                    charSequence2 = charSequence3;
                    charSequence = charSequence4;
                    httpHeadersMap = (HttpHeadersMap) obj;
                    if (httpHeadersMap == null) {
                        httpHeadersMap2 = new HttpHeadersMap(charArrayBuilder);
                    } else {
                        httpHeadersMap2 = httpHeadersMap;
                    }
                    return new Response(charSequence, i3, charSequence2, httpHeadersMap2, charArrayBuilder);
                } catch (Throwable th2) {
                    th = th2;
                    charArrayBuilder.m147445o();
                    throw th;
                }
            }
            mutableRange = (MutableRange) httpParserKt$parseResponse$1.f168180n;
            charArrayBuilder2 = (CharArrayBuilder) httpParserKt$parseResponse$1.f168179m;
            byteReadChannel2 = (ByteReadChannel) httpParserKt$parseResponse$1.f168178l;
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable th3) {
                th = th3;
                charArrayBuilder = charArrayBuilder2;
                charArrayBuilder.m147445o();
                throw th;
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            return null;
        }
        mutableRange.m147469c(charArrayBuilder2.length());
        CharSequence charSequenceM147377p = m147377p(charArrayBuilder2, mutableRange);
        int iM147375n = m147375n(charArrayBuilder2, mutableRange);
        TokenizerKt.m147473c(charArrayBuilder2, mutableRange);
        CharSequence charSequenceSubSequence = charArrayBuilder2.subSequence(mutableRange.getStart(), mutableRange.getEnd());
        mutableRange.m147470d(mutableRange.getEnd());
        httpParserKt$parseResponse$1.f168178l = charArrayBuilder2;
        httpParserKt$parseResponse$1.f168179m = charSequenceM147377p;
        httpParserKt$parseResponse$1.f168180n = charSequenceSubSequence;
        httpParserKt$parseResponse$1.f168181o = iM147375n;
        httpParserKt$parseResponse$1.f168183q = 2;
        Object objM147368g = m147368g(byteReadChannel2, charArrayBuilder2, mutableRange, httpParserKt$parseResponse$1);
        if (objM147368g == objF) {
            return objF;
        }
        charSequence = charSequenceM147377p;
        charArrayBuilder = charArrayBuilder2;
        i3 = iM147375n;
        charSequence2 = charSequenceSubSequence;
        obj = objM147368g;
        httpHeadersMap = (HttpHeadersMap) obj;
        if (httpHeadersMap == null) {
            httpHeadersMap2 = new HttpHeadersMap(charArrayBuilder);
        } else {
            httpHeadersMap2 = httpHeadersMap;
        }
        return new Response(charSequence, i3, charSequence2, httpHeadersMap2, charArrayBuilder);
    }

    /* JADX INFO: renamed from: n */
    private static final int m147375n(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.m147473c(charSequence, mutableRange);
        int end = mutableRange.getEnd();
        int end2 = mutableRange.getEnd();
        int i3 = 0;
        for (int start = mutableRange.getStart(); start < end2; start++) {
            char cCharAt = charSequence.charAt(start);
            if (cCharAt == ' ') {
                if (!m147378q(i3)) {
                    end = start;
                    break;
                }
                throw new ParserException("Status-code must be 3-digit. Status received: " + i3 + '.');
            }
            if ('0' > cCharAt || cCharAt >= ':') {
                throw new NumberFormatException("Illegal digit " + cCharAt + " in status code " + charSequence.subSequence(mutableRange.getStart(), TokenizerKt.m147471a(charSequence, mutableRange)).toString());
            }
            i3 = (i3 * 10) + (cCharAt - '0');
        }
        mutableRange.m147470d(end);
        return i3;
    }

    /* JADX INFO: renamed from: o */
    private static final CharSequence m147376o(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.m147473c(charSequence, mutableRange);
        int start = mutableRange.getStart();
        int iM147471a = TokenizerKt.m147471a(charSequence, mutableRange);
        int i3 = iM147471a - start;
        if (i3 <= 0) {
            return "";
        }
        if (i3 == 1 && charSequence.charAt(start) == '/') {
            mutableRange.m147470d(iM147471a);
            return UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(start, iM147471a);
        mutableRange.m147470d(iM147471a);
        return charSequenceSubSequence;
    }

    /* JADX INFO: renamed from: p */
    private static final CharSequence m147377p(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.m147473c(charSequence, mutableRange);
        if (mutableRange.getStart() >= mutableRange.getEnd()) {
            throw new IllegalStateException(("Failed to parse version: " + ((Object) charSequence)).toString());
        }
        String str = (String) CollectionsKt.m151113a1(AsciiCharTree.m147421b(f168161b, charSequence, mutableRange.getStart(), mutableRange.getEnd(), false, new Function2<Character, Integer, Boolean>() { // from class: io.ktor.http.cio.HttpParserKt$parseVersion$exact$1
            /* JADX INFO: renamed from: b */
            public final Boolean m147382b(char c3, int i3) {
                return Boolean.valueOf(c3 == ' ');
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m147382b(((Character) obj).charValue(), ((Number) obj2).intValue());
            }
        }, 8, null));
        if (str != null) {
            mutableRange.m147470d(mutableRange.getStart() + str.length());
            return str;
        }
        m147379r(TokenizerKt.m147472b(charSequence, mutableRange));
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: q */
    private static final boolean m147378q(int i3) {
        return i3 < 100 || i3 > 999;
    }

    /* JADX INFO: renamed from: r */
    private static final Void m147379r(CharSequence charSequence) {
        throw new ParserException("Unsupported HTTP version: " + ((Object) charSequence));
    }

    /* JADX INFO: renamed from: s */
    private static final void m147380s(CharSequence charSequence) {
        if (StringsKt.m158017b0(charSequence, StringUtils.PROCESS_POSTFIX_DELIMITER, false, 2, null)) {
            throw new ParserException("Host header with ':' should contains port: " + ((Object) charSequence));
        }
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            char cCharAt = charSequence.charAt(i3);
            Set set = f168160a;
            if (set.contains(Character.valueOf(cCharAt))) {
                throw new ParserException("Host cannot contain any of the following symbols: " + set);
            }
        }
    }
}
