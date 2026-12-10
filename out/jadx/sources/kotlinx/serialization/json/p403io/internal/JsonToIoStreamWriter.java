package kotlinx.serialization.json.p403io.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.p402io.Sink;
import kotlinx.p402io.Utf8Kt;
import kotlinx.serialization.json.internal.InternalJsonWriter;
import kotlinx.serialization.json.internal.StringOpsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lkotlinx/serialization/json/io/internal/JsonToIoStreamWriter;", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "", "value", "", "writeLong", "(J)V", "", "char", "a", "(C)V", "", "text", "c", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/io/Sink;", "Lkotlinx/io/Sink;", "sink", "kotlinx-serialization-json-io"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class JsonToIoStreamWriter implements InternalJsonWriter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Sink sink;

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    /* JADX INFO: renamed from: a */
    public void mo160623a(char c3) {
        Utf8Kt.m159805d(this.sink, c3);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    /* JADX INFO: renamed from: b */
    public void mo160624b(String text) {
        Intrinsics.m151744j(text, "text");
        Utf8Kt.m159805d(this.sink, 34);
        int length = text.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = text.charAt(i4);
            if (cCharAt < StringOpsKt.m160733b().length && StringOpsKt.m160733b()[cCharAt] != null) {
                Utf8Kt.m159806e(this.sink, text, i3, i4);
                String str = StringOpsKt.m160733b()[cCharAt];
                Intrinsics.m151741g(str);
                Utf8Kt.m159806e(this.sink, str, 0, str.length());
                i3 = i4 + 1;
            }
        }
        Utf8Kt.m159806e(this.sink, text, i3, text.length());
        Utf8Kt.m159805d(this.sink, 34);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    /* JADX INFO: renamed from: c */
    public void mo160625c(String text) {
        Intrinsics.m151744j(text, "text");
        Utf8Kt.m159807f(this.sink, text, 0, 0, 6, null);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void writeLong(long value) {
        mo160625c(String.valueOf(value));
    }
}
