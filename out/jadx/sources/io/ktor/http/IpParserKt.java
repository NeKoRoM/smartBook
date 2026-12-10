package io.ktor.http;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.ktor.http.parsing.Grammar;
import io.ktor.http.parsing.Parser;
import io.ktor.http.parsing.ParserDslKt;
import io.ktor.http.parsing.PrimitivesKt;
import io.ktor.http.parsing.regex.RegexParserGeneratorKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"", "host", "", "a", "(Ljava/lang/String;)Z", "Lio/ktor/http/parsing/Grammar;", "Lio/ktor/http/parsing/Grammar;", "IPv4address", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "IPv6address", "Lio/ktor/http/parsing/Parser;", "c", "Lio/ktor/http/parsing/Parser;", "IP_PARSER", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class IpParserKt {

    /* JADX INFO: renamed from: a */
    private static final Grammar f167974a;

    /* JADX INFO: renamed from: b */
    private static final Grammar f167975b;

    /* JADX INFO: renamed from: c */
    private static final Parser f167976c;

    static {
        Grammar grammarM147503e = ParserDslKt.m147503e(ParserDslKt.m147504f(ParserDslKt.m147503e(ParserDslKt.m147504f(ParserDslKt.m147503e(ParserDslKt.m147504f(PrimitivesKt.m147509b(), "."), PrimitivesKt.m147509b()), "."), PrimitivesKt.m147509b()), "."), PrimitivesKt.m147509b());
        f167974a = grammarM147503e;
        Grammar grammarM147504f = ParserDslKt.m147504f(ParserDslKt.m147505g(C14170v8.i.f104246d, ParserDslKt.m147499a(ParserDslKt.m147502d(PrimitivesKt.m147510c(), StringUtils.PROCESS_POSTFIX_DELIMITER))), C14170v8.i.f104248e);
        f167975b = grammarM147504f;
        f167976c = RegexParserGeneratorKt.m147518b(ParserDslKt.m147501c(grammarM147503e, grammarM147504f));
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m147158a(String host) {
        Intrinsics.m151744j(host, "host");
        return f167976c.mo147498a(host);
    }
}
