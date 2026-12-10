package io.ktor.http.parsing;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\f\n\u0002\b\u0004\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001c\u0010\u0005\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u001c\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004H\u0080\u0004¢\u0006\u0004\b\n\u0010\u000b\u001a\u001c\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\u0004¢\u0006\u0004\b\f\u0010\b\u001a\u001c\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004H\u0080\u0004¢\u0006\u0004\b\r\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u0003\u001a\u001c\u0010\u0011\u001a\u00020\u0000*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0080\u0004¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lio/ktor/http/parsing/Grammar;", "grammar", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/parsing/Grammar;)Lio/ktor/http/parsing/Grammar;", "", "g", "(Ljava/lang/String;Lio/ktor/http/parsing/Grammar;)Lio/ktor/http/parsing/Grammar;", "e", "(Lio/ktor/http/parsing/Grammar;Lio/ktor/http/parsing/Grammar;)Lio/ktor/http/parsing/Grammar;", "value", "f", "(Lio/ktor/http/parsing/Grammar;Ljava/lang/String;)Lio/ktor/http/parsing/Grammar;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "", "other", "h", "(CC)Lio/ktor/http/parsing/Grammar;", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ParserDslKt {
    /* JADX INFO: renamed from: a */
    public static final Grammar m147499a(Grammar grammar) {
        Intrinsics.m151744j(grammar, "grammar");
        return new AtLeastOne(grammar);
    }

    /* JADX INFO: renamed from: b */
    public static final Grammar m147500b(Grammar grammar) {
        Intrinsics.m151744j(grammar, "grammar");
        return new MaybeGrammar(grammar);
    }

    /* JADX INFO: renamed from: c */
    public static final Grammar m147501c(Grammar grammar, Grammar grammar2) {
        Intrinsics.m151744j(grammar, "<this>");
        Intrinsics.m151744j(grammar2, "grammar");
        return new OrGrammar(CollectionsKt.m151045q(grammar, grammar2));
    }

    /* JADX INFO: renamed from: d */
    public static final Grammar m147502d(Grammar grammar, String value) {
        Intrinsics.m151744j(grammar, "<this>");
        Intrinsics.m151744j(value, "value");
        return m147501c(grammar, new StringGrammar(value));
    }

    /* JADX INFO: renamed from: e */
    public static final Grammar m147503e(Grammar grammar, Grammar grammar2) {
        Intrinsics.m151744j(grammar, "<this>");
        Intrinsics.m151744j(grammar2, "grammar");
        return new SequenceGrammar(CollectionsKt.m151045q(grammar, grammar2));
    }

    /* JADX INFO: renamed from: f */
    public static final Grammar m147504f(Grammar grammar, String value) {
        Intrinsics.m151744j(grammar, "<this>");
        Intrinsics.m151744j(value, "value");
        return m147503e(grammar, new StringGrammar(value));
    }

    /* JADX INFO: renamed from: g */
    public static final Grammar m147505g(String str, Grammar grammar) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(grammar, "grammar");
        return m147503e(new StringGrammar(str), grammar);
    }

    /* JADX INFO: renamed from: h */
    public static final Grammar m147506h(char c3, char c4) {
        return new RangeGrammar(c3, c4);
    }
}
