package com.kursx.smartbook.translation.handler;

import android.content.Context;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.translation.handler.TextResponseHandler;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/translation/handler/TextResponseHandler;", "Lcom/kursx/smartbook/translation/handler/TranslationResponseHandler;", "<init>", "()V", "Lcom/kursx/smartbook/server/ServerTranslation;", "serverTranslation", "Landroid/content/Context;", "context", "", "Lcom/kursx/smartbook/translation/GenController$Gender;", "e", "(Lcom/kursx/smartbook/server/ServerTranslation;Landroid/content/Context;)Ljava/util/List;", "", "h", "(Lcom/kursx/smartbook/server/ServerTranslation;)Ljava/lang/Void;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/server/ServerTranslation;)Ljava/lang/String;", "Lcom/kursx/smartbook/translation/context/ContextItem;", "c", "(Lcom/kursx/smartbook/server/ServerTranslation;)Ljava/util/List;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "text", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Lcom/kursx/smartbook/shared/LanguageStorage;)V", "excludedWords", "f", "(Lcom/kursx/smartbook/server/ServerTranslation;Ljava/util/List;)Ljava/lang/String;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class TextResponseHandler implements TranslationResponseHandler {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final CharSequence m110469i(ArrayList it) {
        Intrinsics.m151744j(it, "it");
        return StringExtensionsKt.m108767f(CollectionsKt.m151091E0(it, ". ", null, null, 0, null, null, 62, null));
    }

    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ String mo110456a(ServerTranslation serverTranslation) {
        return (String) m110470h(serverTranslation);
    }

    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: b */
    public String mo110457b(ServerTranslation serverTranslation) {
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        return null;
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
        List listMo106150a;
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        Intrinsics.m151744j(excludedWords, "excludedWords");
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        if (translationResponseM106111b == null || (listMo106150a = translationResponseM106111b.mo106150a()) == null) {
            return null;
        }
        return CollectionsKt.m151091E0(listMo106150a, ". ", null, null, 0, null, new Function1() { // from class: f1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextResponseHandler.m110469i((ArrayList) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: renamed from: h */
    public Void m110470h(ServerTranslation serverTranslation) {
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        return null;
    }
}
