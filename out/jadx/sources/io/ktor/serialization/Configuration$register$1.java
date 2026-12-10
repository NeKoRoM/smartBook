package io.ktor.serialization;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Lio/ktor/serialization/ContentConverter;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/serialization/ContentConverter;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class Configuration$register$1 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: g */
    public static final Configuration$register$1 f169072g = new Configuration$register$1();

    Configuration$register$1() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m148034b(ContentConverter contentConverter) {
        Intrinsics.m151744j(contentConverter, "$this$null");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m148034b((ContentConverter) obj);
        return Unit.f175455a;
    }
}
