package com.kursx.smartbook.settings.translators.comparing.view;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$1$4$1$invoke$$inlined$itemsIndexed$default$1 */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "index", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/lang/Object;", "androidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$2"}, m150672k = 3, m150673mv = {2, 0, 0})
public final class C15575x31422df6 extends Lambda implements Function1<Integer, Object> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function2 f116818g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ List f116819h;

    /* JADX INFO: renamed from: b */
    public final Object m107898b(int i3) {
        return this.f116818g.invoke(Integer.valueOf(i3), this.f116819h.get(i3));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m107898b(((Number) obj).intValue());
    }
}
