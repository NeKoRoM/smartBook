package com.yandex.div.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.annotations.PublicApi;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div2.DivData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@PublicApi
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bg\u0018\u0000 \t2\u00020\u0001:\u0001\nJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/DivDataChangeListener;", "", "Lcom/yandex/div/core/view2/Div2View;", "divView", "Lcom/yandex/div2/DivData;", "data", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div2/DivData;)V", "a", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface DivDataChangeListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f131782a;

    /* JADX INFO: renamed from: b */
    public static final DivDataChangeListener f131781b = new DivDataChangeListener() { // from class: com.yandex.div.core.DivDataChangeListener$Companion$STUB$1
        @Override // com.yandex.div.core.DivDataChangeListener
        /* JADX INFO: renamed from: a */
        public void mo120018a(Div2View divView, DivData data) {
            Intrinsics.m151744j(divView, "divView");
            Intrinsics.m151744j(data, "data");
        }

        @Override // com.yandex.div.core.DivDataChangeListener
        /* JADX INFO: renamed from: b */
        public void mo120019b(Div2View divView, DivData data) {
            Intrinsics.m151744j(divView, "divView");
            Intrinsics.m151744j(data, "data");
        }
    };

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/core/DivDataChangeListener$Companion;", "", "()V", "STUB", "Lcom/yandex/div/core/DivDataChangeListener;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f131782a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: a */
    void mo120018a(Div2View divView, DivData data);

    /* JADX INFO: renamed from: b */
    void mo120019b(Div2View divView, DivData data);
}
