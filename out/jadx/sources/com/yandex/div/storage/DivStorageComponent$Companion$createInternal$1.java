package com.yandex.div.storage;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.histogram.DivParsingHistogramReporter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/yandex/div/histogram/DivParsingHistogramReporter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/histogram/DivParsingHistogramReporter;"}, m150672k = 3, m150673mv = {1, 5, 1})
final class DivStorageComponent$Companion$createInternal$1 extends Lambda implements Function0<DivParsingHistogramReporter> {

    /* JADX INFO: renamed from: g */
    public static final DivStorageComponent$Companion$createInternal$1 f136458g = new DivStorageComponent$Companion$createInternal$1();

    DivStorageComponent$Companion$createInternal$1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final DivParsingHistogramReporter invoke() {
        return DivParsingHistogramReporter.INSTANCE.m123161a();
    }
}
