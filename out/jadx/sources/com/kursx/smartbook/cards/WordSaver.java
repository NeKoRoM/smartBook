package com.kursx.smartbook.cards;

import android.content.Context;
import com.json.C12918ad;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.dto.WordCard;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J^\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u0012H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/cards/WordSaver;", "", "<init>", "()V", "Lcom/kursx/smartbook/cards/WordCreatingKit;", "wordKit", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "wordsRepository", "Lcom/kursx/smartbook/db/dao/WordSelector;", "wordSelector", "Landroid/content/Context;", "context", "", "word", "", "partOfSpeechIndex", "transcription", C12918ad.f95477p, "", "tags", "Lcom/kursx/smartbook/shared/dto/WordCard;", "a", "(Lcom/kursx/smartbook/cards/WordCreatingKit;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/db/dao/WordSelector;Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cards_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WordSaver {

    /* JADX INFO: renamed from: a */
    public static final WordSaver f106566a = new WordSaver();

    private WordSaver() {
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:38:0x00de  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX INFO: renamed from: a */
    public final Object m100743a(WordCreatingKit wordCreatingKit, WordsRepository wordsRepository, WordSelector wordSelector, Context context, String str, int i3, String str2, String str3, List list, Continuation continuation) {
        WordSaver$save$1 wordSaver$save$1;
        WordCard wordCard;
        Object objMo101654c;
        Context context2;
        Object obj;
        WordCard wordCard2;
        Throwable thM150688e;
        String message;
        MainCoroutineDispatcher mainCoroutineDispatcherM158455c;
        WordSaver$save$3$2$1 wordSaver$save$3$2$1;
        if (continuation instanceof WordSaver$save$1) {
            wordSaver$save$1 = (WordSaver$save$1) continuation;
            int i4 = wordSaver$save$1.f106572q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                wordSaver$save$1.f106572q = i4 - Integer.MIN_VALUE;
            } else {
                wordSaver$save$1 = new WordSaver$save$1(this, continuation);
            }
        } else {
            wordSaver$save$1 = new WordSaver$save$1(this, continuation);
        }
        Object obj2 = wordSaver$save$1.f106570o;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = wordSaver$save$1.f106572q;
        if (i5 == 0) {
            ResultKt.m150695b(obj2);
            List<WordEditingAdapter.TranslationItem> listM100702b = wordCreatingKit.m100702b();
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM100702b, 10));
            for (WordEditingAdapter.TranslationItem translationItem : listM100702b) {
                arrayList.add(new WordCard.Translation(translationItem.getText(), translationItem.getContext()));
            }
            wordCard = new WordCard(str, str3, i3, str2, arrayList);
            objMo101654c = wordsRepository.mo101654c(wordCard, list);
            if (!Result.m150691i(objMo101654c) || ((Boolean) objMo101654c).booleanValue()) {
                context2 = context;
            } else {
                MainCoroutineDispatcher mainCoroutineDispatcherM158455c2 = Dispatchers.m158455c();
                WordSaver$save$3$1$1 wordSaver$save$3$1$1 = new WordSaver$save$3$1$1(context, null);
                wordSaver$save$1.f106567l = context;
                wordSaver$save$1.f106568m = wordCard;
                wordSaver$save$1.f106569n = objMo101654c;
                wordSaver$save$1.f106572q = 1;
                if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c2, wordSaver$save$3$1$1, wordSaver$save$1) == objF) {
                    return objF;
                }
                context2 = context;
                obj = objMo101654c;
            }
            wordCard2 = wordCard;
            thM150688e = Result.m150688e(objMo101654c);
            if (thM150688e != null) {
                return wordCard2;
            }
            message = thM150688e.getMessage();
            if (message != null || !StringsKt.m157971R(message, "Reword app for ", false, 2, null)) {
                LoggerKt.m108356c(thM150688e, null, 2, null);
            }
            mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
            wordSaver$save$3$2$1 = new WordSaver$save$3$2$1(context2, thM150688e, null);
            wordSaver$save$1.f106567l = wordCard2;
            wordSaver$save$1.f106568m = objMo101654c;
            wordSaver$save$1.f106569n = null;
            wordSaver$save$1.f106572q = 2;
            if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, wordSaver$save$3$2$1, wordSaver$save$1) == objF) {
                return objF;
            }
            return wordCard2;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            WordCard wordCard3 = (WordCard) wordSaver$save$1.f106567l;
            ResultKt.m150695b(obj2);
            return wordCard3;
        }
        obj = wordSaver$save$1.f106569n;
        wordCard = (WordCard) wordSaver$save$1.f106568m;
        context2 = (Context) wordSaver$save$1.f106567l;
        ResultKt.m150695b(obj2);
        objMo101654c = obj;
        wordCard2 = wordCard;
        thM150688e = Result.m150688e(objMo101654c);
        if (thM150688e != null) {
            return wordCard2;
        }
        message = thM150688e.getMessage();
        if (message != null) {
            LoggerKt.m108356c(thM150688e, null, 2, null);
        } else {
            LoggerKt.m108356c(thM150688e, null, 2, null);
        }
        mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
        wordSaver$save$3$2$1 = new WordSaver$save$3$2$1(context2, thM150688e, null);
        wordSaver$save$1.f106567l = wordCard2;
        wordSaver$save$1.f106568m = objMo101654c;
        wordSaver$save$1.f106569n = null;
        wordSaver$save$1.f106572q = 2;
        if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, wordSaver$save$3$2$1, wordSaver$save$1) == objF) {
            return objF;
        }
        return wordCard2;
    }
}
