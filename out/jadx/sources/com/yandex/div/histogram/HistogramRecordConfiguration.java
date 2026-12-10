package com.yandex.div.histogram;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.annotations.PublicApi;
import javax.inject.Provider;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@PublicApi
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/histogram/HistogramRecordConfiguration;", "", "", "e", "()Z", "isColdRecordingEnabled", "c", "isCoolRecordingEnabled", "i", "isWarmRecordingEnabled", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "isSizeRecordingEnabled", "Ljavax/inject/Provider;", "Lcom/yandex/div/histogram/RenderConfiguration;", "f", "()Ljavax/inject/Provider;", "renderConfiguration", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface HistogramRecordConfiguration {
    /* JADX INFO: renamed from: c */
    boolean mo123174c();

    /* JADX INFO: renamed from: d */
    boolean mo123175d();

    /* JADX INFO: renamed from: e */
    boolean mo123176e();

    /* JADX INFO: renamed from: f */
    Provider mo123177f();

    /* JADX INFO: renamed from: i */
    boolean mo123178i();
}
