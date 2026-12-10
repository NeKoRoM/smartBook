package com.kursx.smartbook.translation.usecase;

import com.google.gson.Gson;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslationEntity;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.server.text.TextTranslationResponse;
import com.kursx.smartbook.server.usecase.OfflineTranslationResponseUseCase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0096B¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/translation/usecase/OfflineTranslationResponseUseCaseImpl;", "Lcom/kursx/smartbook/server/usecase/OfflineTranslationResponseUseCase;", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "offlineTranslationRepository", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "textTranslationRepository", "<init>", "(Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;Lcom/kursx/smartbook/database/repository/TextTranslationRepository;)V", "", "text", "Lcom/kursx/smartbook/entities/Direction;", "direction", "Lcom/kursx/smartbook/entities/Translator;", "translator", "Lcom/kursx/smartbook/server/text/TextTranslationResponse;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lcom/kursx/smartbook/entities/Translator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "c", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OfflineTranslationResponseUseCaseImpl implements OfflineTranslationResponseUseCase {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final OfflineTranslationRepository offlineTranslationRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TextTranslationRepository textTranslationRepository;

    public OfflineTranslationResponseUseCaseImpl(OfflineTranslationRepository offlineTranslationRepository, TextTranslationRepository textTranslationRepository) {
        Intrinsics.m151744j(offlineTranslationRepository, "offlineTranslationRepository");
        Intrinsics.m151744j(textTranslationRepository, "textTranslationRepository");
        this.offlineTranslationRepository = offlineTranslationRepository;
        this.textTranslationRepository = textTranslationRepository;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object mo2346z(String str, Direction direction, Translator translator, Continuation continuation) throws NoSuchAlgorithmException {
        OfflineTranslationResponseUseCaseImpl$invoke$1 offlineTranslationResponseUseCaseImpl$invoke$1;
        String str2;
        TextTranslationEntity textTranslationEntity;
        if (continuation instanceof OfflineTranslationResponseUseCaseImpl$invoke$1) {
            offlineTranslationResponseUseCaseImpl$invoke$1 = (OfflineTranslationResponseUseCaseImpl$invoke$1) continuation;
            int i3 = offlineTranslationResponseUseCaseImpl$invoke$1.f120958n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                offlineTranslationResponseUseCaseImpl$invoke$1.f120958n = i3 - Integer.MIN_VALUE;
            } else {
                offlineTranslationResponseUseCaseImpl$invoke$1 = new OfflineTranslationResponseUseCaseImpl$invoke$1(this, continuation);
            }
        } else {
            offlineTranslationResponseUseCaseImpl$invoke$1 = new OfflineTranslationResponseUseCaseImpl$invoke$1(this, continuation);
        }
        Object objM101330c = offlineTranslationResponseUseCaseImpl$invoke$1.f120956l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = offlineTranslationResponseUseCaseImpl$invoke$1.f120958n;
        if (i4 != 0) {
            if (i4 == 1) {
                ResultKt.m150695b(objM101330c);
                str2 = (String) objM101330c;
                if (str2 != null) {
                    return (TextTranslationResponse) new Gson().m87082m(str2, TextTranslationResponse.class);
                }
                return null;
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM101330c);
            textTranslationEntity = (TextTranslationEntity) objM101330c;
            if (textTranslationEntity != null) {
                return null;
            }
            String translation = textTranslationEntity.getTranslation();
            Translator translatorM102627a = Translator.INSTANCE.m102627a(textTranslationEntity.getTranslator());
            Intrinsics.m151742h(translatorM102627a, "null cannot be cast to non-null type com.kursx.smartbook.entities.TextTranslator");
            return new TextTranslationResponse(translation, (TextTranslator) translatorM102627a);
        }
        ResultKt.m150695b(objM101330c);
        if (StringUtil.f107087a.m101065h(str)) {
            OfflineTranslationRepository offlineTranslationRepository = this.offlineTranslationRepository;
            String value = direction.getValue();
            offlineTranslationResponseUseCaseImpl$invoke$1.f120958n = 1;
            objM101330c = offlineTranslationRepository.m101322i(str, value, offlineTranslationResponseUseCaseImpl$invoke$1);
            if (objM101330c == objF) {
                return objF;
            }
            str2 = (String) objM101330c;
            if (str2 != null) {
                return (TextTranslationResponse) new Gson().m87082m(str2, TextTranslationResponse.class);
            }
            return null;
        }
        TextTranslationRepository textTranslationRepository = this.textTranslationRepository;
        String id = translator.getId();
        offlineTranslationResponseUseCaseImpl$invoke$1.f120958n = 2;
        objM101330c = textTranslationRepository.m101330c(str, direction, id, offlineTranslationResponseUseCaseImpl$invoke$1);
        if (objM101330c == objF) {
            return objF;
        }
        textTranslationEntity = (TextTranslationEntity) objM101330c;
        if (textTranslationEntity != null) {
            return null;
        }
        String translation2 = textTranslationEntity.getTranslation();
        Translator translatorM102627a2 = Translator.INSTANCE.m102627a(textTranslationEntity.getTranslator());
        Intrinsics.m151742h(translatorM102627a2, "null cannot be cast to non-null type com.kursx.smartbook.entities.TextTranslator");
        return new TextTranslationResponse(translation2, (TextTranslator) translatorM102627a2);
    }
}
