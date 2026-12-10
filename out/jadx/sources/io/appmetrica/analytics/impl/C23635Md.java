package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSink;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Md */
/* JADX INFO: loaded from: classes3.dex */
public final class C23635Md implements Converter {

    /* JADX INFO: renamed from: a */
    public final C24443sa f163577a;

    public C23635Md() {
        this(new C24443sa(CacheDataSink.DEFAULT_BUFFER_SIZE, 100, 1000));
    }

    @VisibleForTesting
    public C23635Md(@NonNull C24443sa c24443sa) {
        this.f163577a = c24443sa;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23806Th fromModel(@NonNull Map<String, String> map) {
        C23548Im c23548ImMo144270a = this.f163577a.mo144270a(map);
        C24207j8 c24207j8 = new C24207j8();
        c24207j8.f165094b = ((C23359B4) c23548ImMo144270a.f163421b).f162990b;
        Map map2 = (Map) c23548ImMo144270a.f163420a;
        if (map2 != null) {
            c24207j8.f165093a = new C24180i8[map2.size()];
            int i3 = 0;
            for (Map.Entry entry : map2.entrySet()) {
                c24207j8.f165093a[i3] = new C24180i8();
                c24207j8.f165093a[i3].f165036a = StringUtils.getUTF8Bytes((String) entry.getKey());
                c24207j8.f165093a[i3].f165037b = StringUtils.getUTF8Bytes((String) entry.getValue());
                i3++;
            }
        }
        InterfaceC24436s3 interfaceC24436s3 = c23548ImMo144270a.f163421b;
        int i4 = ((C23359B4) interfaceC24436s3).f165631a;
        return new C23806Th(c24207j8, interfaceC24436s3);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final Map<String, String> m144387a(@NonNull C23806Th c23806Th) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
