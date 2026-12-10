package com.kursx.smartbook.cards;

import com.kursx.smartbook.shared.dto.TranslationDto;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.dto.TranslationVariantDto;
import com.kursx.smartbook.shared.dto.WordCard;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/cards/WordEditingKit;", "Lcom/kursx/smartbook/cards/WordCreatingKit;", "Lcom/kursx/smartbook/shared/dto/WordCard;", "word", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "translationResponse", "Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", "variant", "<init>", "(Lcom/kursx/smartbook/shared/dto/WordCard;Lcom/kursx/smartbook/shared/dto/TranslationResponse;Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "", "c", "()I", "e", "h", "Lcom/kursx/smartbook/shared/dto/WordCard;", "j", "()Lcom/kursx/smartbook/shared/dto/WordCard;", "cards_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WordEditingKit extends WordCreatingKit {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final WordCard word;

    public WordEditingKit(WordCard word, TranslationResponse translationResponse, TranslationVariantDto translationVariantDto) {
        Object next;
        Intrinsics.m151744j(word, "word");
        this.word = word;
        for (WordCard.Translation translation : word.getTranslations()) {
            getTranslations().add(new WordEditingAdapter.TranslationItem(true, translation.getText(), translation.getContext()));
        }
        if (translationResponse != null) {
            ArrayList arrayListMo106153d = translationResponse.mo106153d(this.word.getText());
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListMo106153d) {
                if (StringsKt.m157954A(((TranslationVariantDto) obj).getText(), this.word.getText(), true)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                for (TranslationDto translationDto : ((TranslationVariantDto) it.next()).getTr()) {
                    Iterator it2 = getTranslations().iterator();
                    Intrinsics.m151743i(it2, "iterator(...)");
                    do {
                        if (!it2.hasNext()) {
                            getTranslations().add(new WordEditingAdapter.TranslationItem(false, translationDto.getText(), translationDto.m108655a(", ")));
                            break;
                        } else {
                            next = it2.next();
                            Intrinsics.m151743i(next, "next(...)");
                        }
                    } while (!Intrinsics.m151739e(translationDto.getText(), ((WordEditingAdapter.TranslationItem) next).getText()));
                }
            }
        }
        if (translationVariantDto != null) {
            m100708i(translationVariantDto, null);
        }
        m100707g();
    }

    @Override // com.kursx.smartbook.cards.WordCreatingKit
    /* JADX INFO: renamed from: c */
    public int getPartOfSpeech() {
        return this.word.getPartOfSpeechIndex();
    }

    @Override // com.kursx.smartbook.cards.WordCreatingKit
    /* JADX INFO: renamed from: d */
    public String getText() {
        return this.word.getText();
    }

    @Override // com.kursx.smartbook.cards.WordCreatingKit
    /* JADX INFO: renamed from: e */
    public String getTranscription() {
        return this.word.getTranscription();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final WordCard getWord() {
        return this.word;
    }
}
