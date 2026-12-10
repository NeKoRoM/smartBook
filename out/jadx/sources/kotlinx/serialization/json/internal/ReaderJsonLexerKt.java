package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lkotlinx/serialization/json/Json;", "json", "Lkotlinx/serialization/json/internal/InternalJsonReader;", "reader", "", "buffer", "Lkotlinx/serialization/json/internal/ReaderJsonLexer;", "a", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/internal/InternalJsonReader;[C)Lkotlinx/serialization/json/internal/ReaderJsonLexer;", "kotlinx-serialization-json"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ReaderJsonLexerKt {
    /* JADX INFO: renamed from: a */
    public static final ReaderJsonLexer m160714a(Json json, InternalJsonReader reader, char[] buffer) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(reader, "reader");
        Intrinsics.m151744j(buffer, "buffer");
        return !json.getConfiguration().getAllowComments() ? new ReaderJsonLexer(reader, buffer) : new ReaderJsonLexerWithComments(reader, buffer);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ReaderJsonLexer m160715b(Json json, InternalJsonReader internalJsonReader, char[] cArr, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            cArr = CharArrayPoolBatchSize.f182916c.m160586d();
        }
        return m160714a(json, internalJsonReader, cArr);
    }
}
