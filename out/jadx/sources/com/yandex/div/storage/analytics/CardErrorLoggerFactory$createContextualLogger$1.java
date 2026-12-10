package com.yandex.div.storage.analytics;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.storage.util.CardErrorTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\n\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"com/yandex/div/storage/analytics/CardErrorLoggerFactory$createContextualLogger$1", "Lcom/yandex/div/json/ParsingErrorLogger;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "a", "(Ljava/lang/Exception;)V", "", "templateId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Exception;Ljava/lang/String;)V", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class CardErrorLoggerFactory$createContextualLogger$1 implements ParsingErrorLogger {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ String f136525c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ String f136526d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ JSONObject f136527e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ CardErrorLoggerFactory f136528f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ParsingErrorLogger f136529g;

    @Override // com.yandex.div.json.ParsingErrorLogger
    /* JADX INFO: renamed from: a */
    public void mo123477a(Exception e3) {
        Intrinsics.m151744j(e3, "e");
        CardErrorTransformer.CardDetailedErrorException cardDetailedErrorException = new CardErrorTransformer.CardDetailedErrorException(this.f136525c, e3.getMessage(), e3, null, null, this.f136526d, this.f136527e, 24, null);
        if (((CardErrorTransformer) this.f136528f.errorTransformer.get()).mo124347a(cardDetailedErrorException)) {
            return;
        }
        this.f136529g.mo123477a(cardDetailedErrorException);
    }

    @Override // com.yandex.div.json.ParsingErrorLogger
    /* JADX INFO: renamed from: b */
    public void mo123478b(Exception e3, String templateId) {
        Intrinsics.m151744j(e3, "e");
        Intrinsics.m151744j(templateId, "templateId");
        CardErrorTransformer.CardDetailedErrorException cardDetailedErrorException = new CardErrorTransformer.CardDetailedErrorException(this.f136525c, e3.getMessage(), e3, templateId, null, this.f136526d, this.f136527e, 16, null);
        if (((CardErrorTransformer) this.f136528f.errorTransformer.get()).mo124347a(cardDetailedErrorException)) {
            return;
        }
        this.f136529g.mo123478b(cardDetailedErrorException, templateId);
    }
}
