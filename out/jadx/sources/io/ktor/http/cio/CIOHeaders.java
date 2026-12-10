package io.ktor.http.cio;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.Headers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010&\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\r0\u00100\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u0014\u0010\u0019\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u001b"}, m150671d2 = {"Lio/ktor/http/cio/CIOHeaders;", "Lio/ktor/http/Headers;", "Lio/ktor/http/cio/HttpHeadersMap;", "headers", "<init>", "(Lio/ktor/http/cio/HttpHeadersMap;)V", "", "", "names", "()Ljava/util/Set;", "name", "get", "(Ljava/lang/String;)Ljava/lang/String;", "", "a", "(Ljava/lang/String;)Ljava/util/List;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Lio/ktor/http/cio/HttpHeadersMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Lazy;", "f", "", "()Z", "caseInsensitiveName", "Entry", "ktor-http-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CIOHeaders implements Headers {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final HttpHeadersMap headers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy names;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lio/ktor/http/cio/CIOHeaders$Entry;", "", "", "", "", "idx", "<init>", "(Lio/ktor/http/cio/CIOHeaders;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "a", "()Ljava/lang/String;", C14170v8.h.f104159W, "()Ljava/util/List;", "value", "ktor-http-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    private final class Entry implements Map.Entry<String, List<? extends String>>, KMappedMarker {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int idx;

        public Entry(int i3) {
            this.idx = i3;
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String getKey() {
            return CIOHeaders.this.headers.m147349f(this.idx).toString();
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List getValue() {
            return CollectionsKt.m151033e(CIOHeaders.this.headers.m147352i(this.idx).toString());
        }

        @Override // java.util.Map.Entry
        public /* bridge */ /* synthetic */ List<? extends String> setValue(List<? extends String> list) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public CIOHeaders(HttpHeadersMap headers) {
        Intrinsics.m151744j(headers, "headers");
        this.headers = headers;
        this.names = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<LinkedHashSet<String>>() { // from class: io.ktor.http.cio.CIOHeaders.names.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LinkedHashSet invoke() {
                LinkedHashSet linkedHashSet = new LinkedHashSet(CIOHeaders.this.headers.getSize());
                CIOHeaders cIOHeaders = CIOHeaders.this;
                int size = cIOHeaders.headers.getSize();
                for (int i3 = 0; i3 < size; i3++) {
                    linkedHashSet.add(cIOHeaders.headers.m147349f(i3).toString());
                }
                return linkedHashSet;
            }
        });
    }

    /* JADX INFO: renamed from: f */
    private final Set m147301f() {
        return (Set) this.names.getValue();
    }

    @Override // io.ktor.util.StringValues
    /* JADX INFO: renamed from: a */
    public List mo146950a(String name) {
        Intrinsics.m151744j(name, "name");
        List listO = SequencesKt.m157807O(SequencesKt.m157796D(this.headers.m147347d(name), new Function1<CharSequence, String>() { // from class: io.ktor.http.cio.CIOHeaders$getAll$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(CharSequence it) {
                Intrinsics.m151744j(it, "it");
                return it.toString();
            }
        }));
        if (listO.isEmpty()) {
            return null;
        }
        return listO;
    }

    @Override // io.ktor.util.StringValues
    /* JADX INFO: renamed from: b */
    public Set mo146951b() {
        IntRange intRangeU = RangesKt.m151920u(0, this.headers.getSize());
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(intRangeU, 10));
        Iterator<Integer> it = intRangeU.iterator();
        while (it.hasNext()) {
            arrayList.add(new Entry(((IntIterator) it).mo2657a()));
        }
        return CollectionsKt.m151147t1(arrayList);
    }

    @Override // io.ktor.util.StringValues
    /* JADX INFO: renamed from: c */
    public boolean getCaseInsensitiveName() {
        return true;
    }

    @Override // io.ktor.util.StringValues
    public boolean contains(String str) {
        return Headers.DefaultImpls.m146974a(this, str);
    }

    @Override // io.ktor.util.StringValues
    /* JADX INFO: renamed from: d */
    public void mo146953d(Function2 function2) {
        Headers.DefaultImpls.m146975b(this, function2);
    }

    @Override // io.ktor.util.StringValues
    public String get(String name) {
        Intrinsics.m151744j(name, "name");
        CharSequence charSequenceM147346c = this.headers.m147346c(name);
        if (charSequenceM147346c != null) {
            return charSequenceM147346c.toString();
        }
        return null;
    }

    @Override // io.ktor.util.StringValues
    public Set names() {
        return m147301f();
    }
}
