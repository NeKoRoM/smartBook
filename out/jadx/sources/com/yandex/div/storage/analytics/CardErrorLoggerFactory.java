package com.yandex.div.storage.analytics;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.storage.templates.TemplatesContainer;
import com.yandex.div.storage.util.CardErrorTransformer;
import com.yandex.div.storage.util.LazyProvider;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0010\u0018\u00002\u00020\u0001B)\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u00058\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\b\u001a\u00020\u00078\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lcom/yandex/div/storage/analytics/CardErrorLoggerFactory;", "", "Ljavax/inject/Provider;", "Lcom/yandex/div/storage/util/CardErrorTransformer;", "externalErrorTransformer", "Lcom/yandex/div/storage/templates/TemplatesContainer;", "templateContainer", "Lcom/yandex/div/json/ParsingErrorLogger;", "parsingErrorLogger", "<init>", "(Ljavax/inject/Provider;Lcom/yandex/div/storage/templates/TemplatesContainer;Lcom/yandex/div/json/ParsingErrorLogger;)V", "a", "Lcom/yandex/div/storage/templates/TemplatesContainer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/ParsingErrorLogger;", "c", "Ljavax/inject/Provider;", "errorTransformer", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class CardErrorLoggerFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TemplatesContainer templateContainer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ParsingErrorLogger parsingErrorLogger;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Provider errorTransformer;

    public CardErrorLoggerFactory(final Provider provider, TemplatesContainer templateContainer, ParsingErrorLogger parsingErrorLogger) {
        Intrinsics.m151744j(templateContainer, "templateContainer");
        Intrinsics.m151744j(parsingErrorLogger, "parsingErrorLogger");
        this.templateContainer = templateContainer;
        this.parsingErrorLogger = parsingErrorLogger;
        this.errorTransformer = new LazyProvider(new Function0<CardErrorTransformer>() { // from class: com.yandex.div.storage.analytics.CardErrorLoggerFactory$errorTransformer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CardErrorTransformer invoke() {
                Provider provider2 = provider;
                if (provider2 == null) {
                    return new TemplateCardErrorTransformer(this.templateContainer, this.parsingErrorLogger);
                }
                Object obj = provider2.get();
                Intrinsics.m151743i(obj, "externalErrorTransformer.get()");
                return new CardErrorTransformer.Composite(obj, new TemplateCardErrorTransformer(this.templateContainer, this.parsingErrorLogger));
            }
        });
    }
}
