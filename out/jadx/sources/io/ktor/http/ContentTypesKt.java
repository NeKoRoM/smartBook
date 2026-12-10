package io.ktor.http;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.charsets.CharsetJVMKt;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002*\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lio/ktor/http/ContentType;", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", C13832nb.f102271M, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/ContentType;Ljava/nio/charset/Charset;)Lio/ktor/http/ContentType;", "Lio/ktor/http/HeaderValueWithParameters;", "a", "(Lio/ktor/http/HeaderValueWithParameters;)Ljava/nio/charset/Charset;", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ContentTypesKt {
    /* JADX INFO: renamed from: a */
    public static final Charset m146876a(HeaderValueWithParameters headerValueWithParameters) {
        Intrinsics.m151744j(headerValueWithParameters, "<this>");
        String strM146966c = headerValueWithParameters.m146966c(C13832nb.f102271M);
        if (strM146966c == null) {
            return null;
        }
        try {
            return Charset.forName(strM146966c);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final ContentType m146877b(ContentType contentType, Charset charset) {
        Intrinsics.m151744j(contentType, "<this>");
        Intrinsics.m151744j(charset, "charset");
        return contentType.m146871h(C13832nb.f102271M, CharsetJVMKt.m148733i(charset));
    }
}
