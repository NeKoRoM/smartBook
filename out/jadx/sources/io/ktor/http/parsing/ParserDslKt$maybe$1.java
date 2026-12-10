package io.ktor.http.parsing;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lio/ktor/http/parsing/Grammar;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/http/parsing/Grammar;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class ParserDslKt$maybe$1 extends Lambda implements Function0<Grammar> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f168369g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Grammar invoke() {
        GrammarBuilder grammarBuilder = new GrammarBuilder();
        this.f168369g.invoke(grammarBuilder);
        return ParserDslKt.m147500b(grammarBuilder.m147495a());
    }
}
