package com.kursx.smartbook.server.exception;

import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.json.C13371cr;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.google.GoogleWordResponse;
import com.kursx.smartbook.server.oxford.OxfordTranslator;
import com.kursx.smartbook.server.reverso.ReversoTranslator;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a,\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\b\u0010\t\u001a$\u0010\n\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "Lcom/kursx/smartbook/server/ServerTranslation;", C13371cr.f99728n, "Lcom/kursx/smartbook/entities/Direction;", "direction", "Lcom/kursx/smartbook/entities/Translator;", "translator", "", "a", "(Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;Lcom/kursx/smartbook/server/ServerTranslation;Lcom/kursx/smartbook/entities/Direction;Lcom/kursx/smartbook/entities/Translator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;Lcom/kursx/smartbook/server/ServerTranslation;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "server_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RepositoryExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final Object m106300a(OfflineTranslationRepository offlineTranslationRepository, ServerTranslation serverTranslation, Direction direction, Translator translator, Continuation continuation) {
        String strM87090v;
        Object obj;
        if (!offlineTranslationRepository.m101325m(serverTranslation.getTranslator())) {
            return Unit.f175455a;
        }
        if (Intrinsics.m151739e(serverTranslation.getTranslator(), WordTranslator.GoogleWord.getId()) && !(serverTranslation.getTranslation() instanceof GoogleWordResponse)) {
            Object translation = serverTranslation.getTranslation();
            LinkedTreeMap linkedTreeMap = translation instanceof LinkedTreeMap ? (LinkedTreeMap) translation : null;
            if (linkedTreeMap == null || (obj = linkedTreeMap.get(C13371cr.f99728n)) == null || (strM87090v = new Gson().m87090v(obj)) == null) {
                strM87090v = "";
            }
        } else if (Intrinsics.m151739e(serverTranslation.getTranslator(), WordTranslator.Reverso.getId())) {
            strM87090v = ReversoTranslator.INSTANCE.m106495b().m87090v(serverTranslation.getTranslation());
        } else {
            strM87090v = (!Intrinsics.m151739e(serverTranslation.getTranslator(), WordTranslator.YandexWord.getId()) && Intrinsics.m151739e(serverTranslation.getTranslator(), WordTranslator.Oxford.getId())) ? OxfordTranslator.INSTANCE.m106414a().m87090v(serverTranslation.getTranslation()) : new Gson().m87090v(serverTranslation.getTranslation());
        }
        String str = strM87090v;
        String strM108765d = StringExtensionsKt.m108765d(serverTranslation.getText());
        String id = translator.getId();
        String value = direction.getValue();
        Intrinsics.m151741g(str);
        Object objM101324k = offlineTranslationRepository.m101324k(strM108765d, id, value, str, (16 & 16) != 0 ? 1 : 0, continuation);
        return objM101324k == IntrinsicsKt.m151432f() ? objM101324k : Unit.f175455a;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m106301b(OfflineTranslationRepository offlineTranslationRepository, ServerTranslation serverTranslation, Direction direction, Continuation continuation) {
        Object objM106300a = m106300a(offlineTranslationRepository, serverTranslation, direction, Translator.INSTANCE.m102627a(serverTranslation.getTranslator()), continuation);
        return objM106300a == IntrinsicsKt.m151432f() ? objM106300a : Unit.f175455a;
    }
}
