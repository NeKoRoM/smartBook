package com.yandex.div.storage.analytics;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.ParsingException;
import com.yandex.div.json.ParsingExceptionReason;
import com.yandex.div.storage.templates.TemplatesContainer;
import com.yandex.div.storage.util.CardErrorTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0010\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/yandex/div/storage/analytics/TemplateCardErrorTransformer;", "Lcom/yandex/div/storage/util/CardErrorTransformer;", "Lcom/yandex/div/storage/templates/TemplatesContainer;", "templateContainer", "Lcom/yandex/div/json/ParsingErrorLogger;", "internalLogger", "<init>", "(Lcom/yandex/div/storage/templates/TemplatesContainer;Lcom/yandex/div/json/ParsingErrorLogger;)V", "Lcom/yandex/div/storage/util/CardErrorTransformer$CardDetailedErrorException;", "cardError", "", "a", "(Lcom/yandex/div/storage/util/CardErrorTransformer$CardDetailedErrorException;)Z", "Lcom/yandex/div/storage/templates/TemplatesContainer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/ParsingErrorLogger;", "c", "Companion", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class TemplateCardErrorTransformer implements CardErrorTransformer {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TemplatesContainer templateContainer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ParsingErrorLogger internalLogger;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/yandex/div/storage/analytics/TemplateCardErrorTransformer$Companion;", "", "<init>", "()V", "", "cardError", "Lcom/yandex/div/json/ParsingException;", "a", "(Ljava/lang/Throwable;)Lcom/yandex/div/json/ParsingException;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ParsingException m124348a(Throwable cardError) {
            Intrinsics.m151744j(cardError, "cardError");
            if (!(cardError instanceof ParsingException)) {
                Throwable cause = cardError.getCause();
                if (cause == null) {
                    return null;
                }
                return m124348a(cause);
            }
            ParsingException parsingException = (ParsingException) cardError;
            if (parsingException.getReason() == ParsingExceptionReason.MISSING_TEMPLATE) {
                return parsingException;
            }
            Throwable cause2 = cardError.getCause();
            if (cause2 == null) {
                return null;
            }
            return m124348a(cause2);
        }
    }

    public TemplateCardErrorTransformer(TemplatesContainer templateContainer, ParsingErrorLogger internalLogger) {
        Intrinsics.m151744j(templateContainer, "templateContainer");
        Intrinsics.m151744j(internalLogger, "internalLogger");
        this.templateContainer = templateContainer;
        this.internalLogger = internalLogger;
    }

    @Override // com.yandex.div.storage.util.CardErrorTransformer
    /* JADX INFO: renamed from: a */
    public boolean mo124347a(CardErrorTransformer.CardDetailedErrorException cardError) {
        Intrinsics.m151744j(cardError, "cardError");
        ParsingException parsingExceptionM124348a = INSTANCE.m124348a(cardError);
        if (parsingExceptionM124348a == null) {
            return false;
        }
        String strM124350b = TemplateCardErrorTransformerKt.m124350b(parsingExceptionM124348a);
        if (strM124350b == null) {
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("Failed to parse template name from '" + parsingExceptionM124348a.getMessage() + '\'');
            }
            return false;
        }
        String cardId = cardError.getCardId();
        ErrorExplanation errorExplanationM124438b = this.templateContainer.m124438b(cardId, cardError.getGroupId(), strM124350b);
        this.internalLogger.mo123477a(new CardErrorTransformer.CardDetailedErrorException(cardId, "missing template = " + strM124350b + ", reason = " + errorExplanationM124438b.getShortReason(), cardError, cardId, errorExplanationM124438b.m124345a(), cardError.getGroupId(), cardError.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String()));
        return true;
    }
}
