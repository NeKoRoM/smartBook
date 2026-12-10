package com.kursx.smartbook.translation.handler;

import android.content.Context;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.oxford.OxfordResponse;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.translation.context.ContextItem;
import com.kursx.smartbook.translation.handler.OxfordResponseHandler;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/translation/handler/OxfordResponseHandler;", "Lcom/kursx/smartbook/translation/handler/WordResponseHandler;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "text", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Lcom/kursx/smartbook/shared/LanguageStorage;)V", "Lcom/kursx/smartbook/server/ServerTranslation;", "serverTranslation", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/translation/context/ContextItem;", "Lkotlin/collections/ArrayList;", "j", "(Lcom/kursx/smartbook/server/ServerTranslation;)Ljava/util/ArrayList;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OxfordResponseHandler extends WordResponseHandler {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final CharSequence m110466k(OxfordResponse.Result.LexicalEntry.Entry.Sense.Text it) {
        Intrinsics.m151744j(it, "it");
        return it.getText();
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
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public ArrayList mo110458c(ServerTranslation serverTranslation) {
        String strE0;
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        ArrayList arrayList = new ArrayList();
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        Intrinsics.m151742h(translationResponseM106111b, "null cannot be cast to non-null type com.kursx.smartbook.server.oxford.OxfordResponse");
        List results = ((OxfordResponse) translationResponseM106111b).getResults();
        if (results == null) {
            results = CollectionsKt.m151042n();
        }
        Iterator it = results.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((OxfordResponse.Result) it.next()).getLexicalEntries().iterator();
            Intrinsics.m151743i(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.m151743i(next, "next(...)");
                Iterator it3 = ((OxfordResponse.Result.LexicalEntry) next).getEntries().iterator();
                Intrinsics.m151743i(it3, "iterator(...)");
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    Intrinsics.m151743i(next2, "next(...)");
                    Iterator it4 = ((OxfordResponse.Result.LexicalEntry.Entry) next2).getSenses().iterator();
                    Intrinsics.m151743i(it4, "iterator(...)");
                    while (it4.hasNext()) {
                        Object next3 = it4.next();
                        Intrinsics.m151743i(next3, "next(...)");
                        OxfordResponse.Result.LexicalEntry.Entry.Sense sense = (OxfordResponse.Result.LexicalEntry.Entry.Sense) next3;
                        ArrayList examples = sense.getExamples();
                        if (examples != null && !examples.isEmpty()) {
                            ArrayList translations = sense.getTranslations();
                            if (translations != null && (strE0 = CollectionsKt.m151091E0(translations, ", ", null, null, 0, null, new Function1() { // from class: f1.b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OxfordResponseHandler.m110466k((OxfordResponse.Result.LexicalEntry.Entry.Sense.Text) obj);
                                }
                            }, 30, null)) != null) {
                                arrayList.add(new ContextItem(strE0, "", true));
                            }
                            Iterator it5 = examples.iterator();
                            Intrinsics.m151743i(it5, "iterator(...)");
                            while (it5.hasNext()) {
                                Object next4 = it5.next();
                                Intrinsics.m151743i(next4, "next(...)");
                                OxfordResponse.Result.LexicalEntry.Entry.Sense.Example example = (OxfordResponse.Result.LexicalEntry.Entry.Sense.Example) next4;
                                String strM106402b = example.m106402b();
                                if (strM106402b.length() > 0) {
                                    arrayList.add(new ContextItem(example.getText(), strM106402b, false, 4, null));
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
