package com.kursx.smartbook.translation.handler;

import android.content.Context;
import com.json.C14170v8;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.translation.handler.WordResponseHandler;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\bJ'\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/translation/handler/WordResponseHandler;", "Lcom/kursx/smartbook/translation/handler/TranslationResponseHandler;", "<init>", "()V", "Lcom/kursx/smartbook/server/ServerTranslation;", "serverTranslation", "", "a", "(Lcom/kursx/smartbook/server/ServerTranslation;)Ljava/lang/String;", "Landroid/content/Context;", "context", "", "Lcom/kursx/smartbook/translation/GenController$Gender;", "e", "(Lcom/kursx/smartbook/server/ServerTranslation;Landroid/content/Context;)Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "excludedWords", "f", "(Lcom/kursx/smartbook/server/ServerTranslation;Ljava/util/List;)Ljava/lang/String;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class WordResponseHandler implements TranslationResponseHandler {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final CharSequence m110474h(ArrayList translations) {
        Intrinsics.m151744j(translations, "translations");
        return StringExtensionsKt.m108767f(CollectionsKt.m151091E0(translations, ", ", null, null, 0, null, null, 62, null));
    }

    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: a */
    public String mo110456a(ServerTranslation serverTranslation) {
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        return null;
    }

    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: b */
    public String mo110457b(ServerTranslation serverTranslation) {
        Set setMo106152c;
        String strE0;
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        if (translationResponseM106111b != null && (setMo106152c = translationResponseM106111b.mo106152c()) != null) {
            Set set = setMo106152c;
            if (set.isEmpty()) {
                set = null;
            }
            Set set2 = set;
            if (set2 != null && (strE0 = CollectionsKt.m151091E0(set2, "], [", C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, null, 56, null)) != null) {
                return strE0;
            }
        }
        return null;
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
        String strE0;
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        Intrinsics.m151744j(excludedWords, "excludedWords");
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        if (translationResponseM106111b == null || (listMo106150a = translationResponseM106111b.mo106150a()) == null) {
            return null;
        }
        List list = listMo106150a;
        if (list.isEmpty()) {
            list = null;
        }
        List list2 = list;
        if (list2 == null || (strE0 = CollectionsKt.m151091E0(list2, ". ", null, null, 0, null, new Function1() { // from class: f1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WordResponseHandler.m110474h((ArrayList) obj);
            }
        }, 30, null)) == null) {
            return null;
        }
        return StringExtensionsKt.m108767f(strE0);
    }
}
