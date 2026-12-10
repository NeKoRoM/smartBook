package com.yandex.div.core.dagger;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.DivKitConfiguration;
import com.yandex.div.histogram.HistogramRecordConfiguration;
import com.yandex.yatagan.Component;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0001\tJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/dagger/DivKitComponent;", "", "Lcom/yandex/div/core/dagger/Div2Component$Builder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/core/dagger/Div2Component$Builder;", "Lcom/yandex/div/histogram/HistogramRecordConfiguration;", "a", "()Lcom/yandex/div/histogram/HistogramRecordConfiguration;", "histogramRecordConfiguration", "Builder", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@Component
public interface DivKitComponent {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/dagger/DivKitComponent$Builder;", "", "Landroid/content/Context;", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Lcom/yandex/div/core/dagger/DivKitComponent$Builder;", "Lcom/yandex/div/core/DivKitConfiguration;", "configuration", "a", "(Lcom/yandex/div/core/DivKitConfiguration;)Lcom/yandex/div/core/dagger/DivKitComponent$Builder;", "Lcom/yandex/div/core/dagger/DivKitComponent;", "build", "()Lcom/yandex/div/core/dagger/DivKitComponent;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @Component.Builder
    public interface Builder {
        /* JADX INFO: renamed from: a */
        Builder mo120224a(DivKitConfiguration configuration);

        /* JADX INFO: renamed from: b */
        Builder mo120225b(Context context);

        DivKitComponent build();
    }

    /* JADX INFO: renamed from: a */
    HistogramRecordConfiguration mo120222a();

    /* JADX INFO: renamed from: b */
    Div2Component.Builder mo120223b();
}
