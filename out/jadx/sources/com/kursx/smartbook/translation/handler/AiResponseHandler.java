package com.kursx.smartbook.translation.handler;

import android.content.Context;
import com.json.C14170v8;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.p220ai.AiResponse;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/translation/handler/AiResponseHandler;", "Lcom/kursx/smartbook/translation/handler/TranslationResponseHandler;", "<init>", "()V", "Lcom/kursx/smartbook/server/ServerTranslation;", "serverTranslation", "Landroid/content/Context;", "context", "", "Lcom/kursx/smartbook/translation/GenController$Gender;", "e", "(Lcom/kursx/smartbook/server/ServerTranslation;Landroid/content/Context;)Ljava/util/List;", "", "a", "(Lcom/kursx/smartbook/server/ServerTranslation;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/translation/context/ContextItem;", "c", "(Lcom/kursx/smartbook/server/ServerTranslation;)Ljava/util/List;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "text", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Lcom/kursx/smartbook/shared/LanguageStorage;)V", "excludedWords", "f", "(Lcom/kursx/smartbook/server/ServerTranslation;Ljava/util/List;)Ljava/lang/String;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class AiResponseHandler implements TranslationResponseHandler {
    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: a */
    public String mo110456a(ServerTranslation serverTranslation) {
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        AiResponse aiResponse = translationResponseM106111b instanceof AiResponse ? (AiResponse) translationResponseM106111b : null;
        if (aiResponse != null) {
            return aiResponse.getInitial();
        }
        return null;
    }

    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: b */
    public String mo110457b(ServerTranslation serverTranslation) {
        Set transcriptions;
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        AiResponse aiResponse = translationResponseM106111b instanceof AiResponse ? (AiResponse) translationResponseM106111b : null;
        if (aiResponse == null || (transcriptions = aiResponse.getTranscriptions()) == null) {
            return null;
        }
        return CollectionsKt.m151091E0(transcriptions, "], [", C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, null, 56, null);
    }

    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: c */
    public List mo110458c(ServerTranslation serverTranslation) {
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: d */
    public void mo110459d(Context context, Direction direction, String text, LanguageStorage languageStorage) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(languageStorage, "languageStorage");
    }

    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: e */
    public List mo110460e(ServerTranslation serverTranslation, Context context) {
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        Intrinsics.m151744j(context, "context");
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: f */
    public String mo110461f(ServerTranslation serverTranslation, List excludedWords) {
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        Intrinsics.m151744j(excludedWords, "excludedWords");
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        AiResponse aiResponse = translationResponseM106111b instanceof AiResponse ? (AiResponse) translationResponseM106111b : null;
        if (aiResponse != null) {
            return aiResponse.getTranslation();
        }
        return null;
    }
}
