package io.ktor.http.content;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.InputJvmKt;
import io.ktor.utils.p391io.core.Input;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Ljava/io/InputStream;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/io/InputStream;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class MultipartJvmKt$streamProvider$1 extends Lambda implements Function0<InputStream> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ PartData.FileItem f168306g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InputStream invoke() {
        return InputJvmKt.m148122a((Input) this.f168306g.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_PROVIDER java.lang.String().invoke());
    }
}
