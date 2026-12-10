package com.kursx.smartbook.reader.holder.fb2;

import android.view.ViewGroup;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.holder.ParagraphsCommonData;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 '*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001(Ba\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J8\u0010!\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b!\u0010\"R\u0017\u0010&\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u0001\u0010#\u001a\u0004\b$\u0010%¨\u0006)"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/fb2/TitleHolder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/kursx/smartbook/reader/holder/fb2/PHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "adapter", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "model", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "chapterTextProvider", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "chapterTranslationProvider", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "wordSelector", "Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;", "paragraphsCommonData", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "paragraphConfigurator", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;)V", "", "src", "", C14170v8.h.f104147L, "item", "", "binding", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "", "m0", "(Ljava/lang/String;ILjava/lang/Object;ZLkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "getTextSize", "()I", "textSize", "U", "Companion", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TitleHolder<T> extends PHolder<T> {

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private final int textSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleHolder(ViewGroup parent, ReaderAdapter adapter, ReaderUIState model, ChapterTextProvider chapterTextProvider, ChapterTranslationProvider chapterTranslationProvider, Preferences prefs, WordsRepository wordSelector, ParagraphsCommonData paragraphsCommonData, ParagraphConfigurator paragraphConfigurator) {
        super(parent, adapter, model, chapterTextProvider, chapterTranslationProvider, prefs, wordSelector, paragraphsCommonData, paragraphConfigurator);
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(model, "model");
        Intrinsics.m151744j(chapterTextProvider, "chapterTextProvider");
        Intrinsics.m151744j(chapterTranslationProvider, "chapterTranslationProvider");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(wordSelector, "wordSelector");
        Intrinsics.m151744j(paragraphsCommonData, "paragraphsCommonData");
        Intrinsics.m151744j(paragraphConfigurator, "paragraphConfigurator");
        int iM108127j = model.getSettings().m108127j(model.getChapterModel().mo101403e());
        this.textSize = iM108127j;
        getEn().setTextSize(iM108127j * 1.3f);
        getEn().setGravity(1);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.kursx.smartbook.reader.holder.fb2.PHolder, com.kursx.smartbook.reader.holder.ParagraphHolder
    /* JADX INFO: renamed from: m0 */
    public Object mo105526m0(String str, int i3, Object obj, boolean z2, CoroutineScope coroutineScope, Continuation continuation) {
        TitleHolder$initText$1 titleHolder$initText$1;
        TitleHolder<T> titleHolder;
        if (continuation instanceof TitleHolder$initText$1) {
            titleHolder$initText$1 = (TitleHolder$initText$1) continuation;
            int i4 = titleHolder$initText$1.f113589o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                titleHolder$initText$1.f113589o = i4 - Integer.MIN_VALUE;
            } else {
                titleHolder$initText$1 = new TitleHolder$initText$1(this, continuation);
            }
        } else {
            titleHolder$initText$1 = new TitleHolder$initText$1(this, continuation);
        }
        TitleHolder$initText$1 titleHolder$initText$2 = titleHolder$initText$1;
        Object obj2 = titleHolder$initText$2.f113587m;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = titleHolder$initText$2.f113589o;
        if (i5 == 0) {
            ResultKt.m150695b(obj2);
            titleHolder$initText$2.f113586l = this;
            titleHolder$initText$2.f113589o = 1;
            if (super.mo105526m0(str, i3, obj, z2, coroutineScope, titleHolder$initText$2) == objF) {
                return objF;
            }
            titleHolder = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            titleHolder = (TitleHolder) titleHolder$initText$2.f113586l;
            ResultKt.m150695b(obj2);
        }
        titleHolder.getEn().setTextSize(titleHolder.textSize * 1.3f);
        return Unit.f175455a;
    }
}
