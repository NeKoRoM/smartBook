package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class RangesSpecifier$isValid$1 extends Lambda implements Function1<String, Boolean> {

    /* JADX INFO: renamed from: g */
    public static final RangesSpecifier$isValid$1 f167991g = new RangesSpecifier$isValid$1();

    RangesSpecifier$isValid$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(String it) {
        Intrinsics.m151744j(it, "it");
        return Boolean.valueOf(Intrinsics.m151739e(it, RangeUnits.Bytes.getUnitToken()));
    }
}
