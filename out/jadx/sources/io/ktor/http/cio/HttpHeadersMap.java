package io.ktor.http.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0015\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00152\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010'\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010)¨\u0006+"}, m150671d2 = {"Lio/ktor/http/cio/HttpHeadersMap;", "", "Lio/ktor/http/cio/internals/CharArrayBuilder;", "builder", "<init>", "(Lio/ktor/http/cio/internals/CharArrayBuilder;)V", "", "nameHash", "valueHash", "nameStartIndex", "nameEndIndex", "valueStartIndex", "valueEndIndex", "", "g", "(IIIIII)V", "", "name", "", "c", "(Ljava/lang/String;)Ljava/lang/CharSequence;", "Lkotlin/sequences/Sequence;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Lkotlin/sequences/Sequence;", "idx", "f", "(I)Ljava/lang/CharSequence;", "i", "h", "()V", "toString", "()Ljava/lang/String;", "a", "Lio/ktor/http/cio/internals/CharArrayBuilder;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "e", "()I", "size", "", "[I", "indexes", "ktor-http-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpHeadersMap {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CharArrayBuilder builder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int[] indexes;

    public HttpHeadersMap(CharArrayBuilder builder) {
        Intrinsics.m151744j(builder, "builder");
        this.builder = builder;
        this.indexes = (int[]) HttpHeadersMapKt.f168157b.mo147450E1();
    }

    /* JADX INFO: renamed from: c */
    public final CharSequence m147346c(String name) {
        Intrinsics.m151744j(name, "name");
        int iM147457e = CharsKt.m147457e(name, 0, 0, 3, null);
        int i3 = this.size;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * 8;
            int[] iArr = this.indexes;
            if (iArr[i5] == iM147457e) {
                return this.builder.subSequence(iArr[i5 + 4], iArr[i5 + 5]);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final Sequence m147347d(String name) {
        Intrinsics.m151744j(name, "name");
        final int iM147457e = CharsKt.m147457e(name, 0, 0, 3, null);
        return SequencesKt.m157796D(SequencesKt.m157815r(SequencesKt.m157796D(SequencesKt.m157785i(0, new Function1<Integer, Integer>() { // from class: io.ktor.http.cio.HttpHeadersMap$getAll$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Integer m147353b(int i3) {
                int i4 = i3 + 1;
                if (i4 >= this.f168151g.getSize()) {
                    return null;
                }
                return Integer.valueOf(i4);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m147353b(((Number) obj).intValue());
            }
        }), new Function1<Integer, Integer>() { // from class: io.ktor.http.cio.HttpHeadersMap$getAll$2
            /* JADX INFO: renamed from: b */
            public final Integer m147354b(int i3) {
                return Integer.valueOf(i3 * 8);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m147354b(((Number) obj).intValue());
            }
        }), new Function1<Integer, Boolean>() { // from class: io.ktor.http.cio.HttpHeadersMap$getAll$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Boolean m147355b(int i3) {
                return Boolean.valueOf(this.f168153g.indexes[i3] == iM147457e);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m147355b(((Number) obj).intValue());
            }
        }), new Function1<Integer, CharSequence>() { // from class: io.ktor.http.cio.HttpHeadersMap$getAll$4
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final CharSequence m147356b(int i3) {
                return this.f168155g.builder.subSequence(this.f168155g.indexes[i3 + 4], this.f168155g.indexes[i3 + 5]);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m147356b(((Number) obj).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: f */
    public final CharSequence m147349f(int idx) {
        if (idx < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (idx >= this.size) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i3 = idx * 8;
        int[] iArr = this.indexes;
        return this.builder.subSequence(iArr[i3 + 2], iArr[i3 + 3]);
    }

    /* JADX INFO: renamed from: g */
    public final void m147350g(int nameHash, int valueHash, int nameStartIndex, int nameEndIndex, int valueStartIndex, int valueEndIndex) {
        int i3 = this.size;
        int i4 = i3 * 8;
        int[] iArr = this.indexes;
        if (i4 >= iArr.length) {
            throw new NotImplementedError("An operation is not implemented: Implement headers overflow");
        }
        iArr[i4] = nameHash;
        iArr[i4 + 1] = valueHash;
        iArr[i4 + 2] = nameStartIndex;
        iArr[i4 + 3] = nameEndIndex;
        iArr[i4 + 4] = valueStartIndex;
        iArr[i4 + 5] = valueEndIndex;
        iArr[i4 + 6] = -1;
        iArr[i4 + 7] = -1;
        this.size = i3 + 1;
    }

    /* JADX INFO: renamed from: h */
    public final void m147351h() {
        this.size = 0;
        int[] iArr = this.indexes;
        this.indexes = HttpHeadersMapKt.f168156a;
        if (iArr != HttpHeadersMapKt.f168156a) {
            HttpHeadersMapKt.f168157b.mo148996J0(iArr);
        }
    }

    /* JADX INFO: renamed from: i */
    public final CharSequence m147352i(int idx) {
        if (idx < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (idx >= this.size) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i3 = idx * 8;
        int[] iArr = this.indexes;
        return this.builder.subSequence(iArr[i3 + 4], iArr[i3 + 5]);
    }

    public String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        HttpHeadersMapKt.m147359c(this, "", sb);
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
