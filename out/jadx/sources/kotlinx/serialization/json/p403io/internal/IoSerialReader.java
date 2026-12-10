package kotlinx.serialization.json.p403io.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlinx.p402io.Source;
import kotlinx.p402io.Utf8Kt;
import kotlinx.serialization.json.internal.InternalJsonReaderCodePointImpl;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lkotlinx/serialization/json/io/internal/IoSerialReader;", "Lkotlinx/serialization/json/internal/InternalJsonReaderCodePointImpl;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "", "c", "()I", "Lkotlinx/io/Source;", "Lkotlinx/io/Source;", "source", "kotlinx-serialization-json-io"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class IoSerialReader extends InternalJsonReaderCodePointImpl {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Source source;

    @Override // kotlinx.serialization.json.internal.InternalJsonReaderCodePointImpl
    /* JADX INFO: renamed from: b */
    public boolean mo160621b() {
        return this.source.exhausted();
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonReaderCodePointImpl
    /* JADX INFO: renamed from: c */
    public int mo160622c() {
        return Utf8Kt.m159804c(this.source);
    }
}
