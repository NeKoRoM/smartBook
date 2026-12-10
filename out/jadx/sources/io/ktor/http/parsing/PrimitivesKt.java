package io.ktor.http.parsing;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u0014\u0010\u0003\u001a\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, m150671d2 = {"Lio/ktor/http/parsing/RawGrammar;", "a", "()Lio/ktor/http/parsing/RawGrammar;", "digit", "Lio/ktor/http/parsing/Grammar;", "c", "()Lio/ktor/http/parsing/Grammar;", "hex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "digits", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PrimitivesKt {
    /* JADX INFO: renamed from: a */
    public static final RawGrammar m147508a() {
        return new RawGrammar("\\d");
    }

    /* JADX INFO: renamed from: b */
    public static final Grammar m147509b() {
        return ParserDslKt.m147499a(m147508a());
    }

    /* JADX INFO: renamed from: c */
    public static final Grammar m147510c() {
        return ParserDslKt.m147501c(ParserDslKt.m147501c(m147508a(), ParserDslKt.m147506h('A', 'F')), ParserDslKt.m147506h('a', 'f'));
    }
}
