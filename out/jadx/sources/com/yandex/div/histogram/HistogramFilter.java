package com.yandex.div.histogram;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.annotations.PublicApi;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@PublicApi
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bç\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0007J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/histogram/HistogramFilter;", "", "", "componentName", "", "a", "(Ljava/lang/String;)Z", "Companion", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface HistogramFilter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f135432a;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/histogram/HistogramFilter$Companion;", "", "<init>", "()V", "Lcom/yandex/div/histogram/HistogramFilter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/histogram/HistogramFilter;", "f", "()Lcom/yandex/div/histogram/HistogramFilter;", "ON", "c", "e", "OFF", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f135432a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final HistogramFilter ON = new HistogramFilter() { // from class: com.yandex.div.histogram.d
            @Override // com.yandex.div.histogram.HistogramFilter
            /* JADX INFO: renamed from: a */
            public final boolean mo123183a(String str) {
                return HistogramFilter.Companion.m123187d(str);
            }
        };

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final HistogramFilter OFF = new HistogramFilter() { // from class: com.yandex.div.histogram.e
            @Override // com.yandex.div.histogram.HistogramFilter
            /* JADX INFO: renamed from: a */
            public final boolean mo123183a(String str) {
                return HistogramFilter.Companion.m123186c(str);
            }
        };

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final boolean m123186c(String str) {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final boolean m123187d(String str) {
            return true;
        }

        /* JADX INFO: renamed from: e */
        public final HistogramFilter m123188e() {
            return OFF;
        }

        /* JADX INFO: renamed from: f */
        public final HistogramFilter m123189f() {
            return ON;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo123183a(String componentName);
}
