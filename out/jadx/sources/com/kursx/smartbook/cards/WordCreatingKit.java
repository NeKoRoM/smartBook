package com.kursx.smartbook.cards;

import android.content.Context;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.shared.dto.CardCreatorContractDto;
import com.kursx.smartbook.shared.dto.TranslationDto;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.dto.TranslationVariantDto;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0001.B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\u0007B#\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\rB5\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\u0010J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u001f\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u001fR\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0016\u0010&\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010%R\u0016\u0010'\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010$R'\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u001b0(j\b\u0012\u0004\u0012\u00020\u001b`)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,¨\u0006/"}, m150671d2 = {"Lcom/kursx/smartbook/cards/WordCreatingKit;", "Ljava/io/Serializable;", "<init>", "()V", "", "word", "wordContext", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", "variant", "checkedTranslation", "(Landroid/content/Context;Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;Ljava/lang/String;)V", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "translationResponse", "(Landroid/content/Context;Ljava/lang/String;Lcom/kursx/smartbook/shared/dto/TranslationResponse;Ljava/lang/String;Ljava/lang/String;)V", "", "checked", "text", "", "a", "(ZLjava/lang/String;Ljava/lang/String;)V", "g", "i", "(Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;Ljava/lang/String;)V", "", "Lcom/kursx/smartbook/cards/WordEditingAdapter$TranslationItem;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "", "c", "()I", "e", "Ljava/lang/String;", "I", "partOfSpeech", "transcription", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "translations", "Companion", "cards_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class WordCreatingKit implements Serializable {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String text;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int partOfSpeech;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String transcription;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ArrayList translations;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/cards/WordCreatingKit$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/shared/dto/CardCreatorContractDto;", "input", "Lcom/kursx/smartbook/cards/WordCreatingKit;", "a", "(Landroid/content/Context;Lcom/kursx/smartbook/shared/dto/CardCreatorContractDto;)Lcom/kursx/smartbook/cards/WordCreatingKit;", "cards_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final WordCreatingKit m100709a(Context context, CardCreatorContractDto input) {
            WordCreatingKit wordCreatingKit;
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(input, "input");
            Object obj = null;
            if (input.getVariant() != null) {
                TranslationVariantDto variant = input.getVariant();
                Intrinsics.m151741g(variant);
                wordCreatingKit = new WordCreatingKit(context, variant, input.getTranslation());
            } else if (input.getTranslationResponse() == null || input.getWord().length() <= 0) {
                wordCreatingKit = input.getWord().length() > 0 ? new WordCreatingKit(input.getWord(), input.getWordContext()) : null;
            } else {
                String word = input.getWord();
                TranslationResponse translationResponse = input.getTranslationResponse();
                Intrinsics.m151741g(translationResponse);
                wordCreatingKit = new WordCreatingKit(context, word, translationResponse, input.getWordContext(), input.getTranslation());
            }
            if (wordCreatingKit == null) {
                return null;
            }
            for (Object obj2 : wordCreatingKit.getTranslations()) {
                if (Intrinsics.m151739e(((WordEditingAdapter.TranslationItem) obj2).getText(), input.getTranslation())) {
                    obj = obj2;
                    break;
                }
            }
            WordEditingAdapter.TranslationItem translationItem = (WordEditingAdapter.TranslationItem) obj;
            if (translationItem != null) {
                translationItem.m100739d(true);
            }
            return wordCreatingKit;
        }
    }

    public WordCreatingKit() {
        this.text = "";
        this.transcription = "";
        this.translations = new ArrayList();
    }

    public WordCreatingKit(Context context, TranslationVariantDto variant, String str) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(variant, "variant");
        this.text = "";
        this.transcription = "";
        this.translations = new ArrayList();
        String text = variant.getText();
        this.text = text;
        this.partOfSpeech = ExtensionsKt.m108734f(StringUtil.f107087a, context, text, variant.getPartOfSpeech());
        String transcription = variant.getTranscription();
        this.transcription = transcription != null ? transcription : "";
        m100708i(variant, str);
        m100707g();
    }

    public WordCreatingKit(Context context, String word, TranslationResponse translationResponse, String str, String str2) {
        int iM108734f;
        Object next;
        String transcription;
        String transcription2;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(translationResponse, "translationResponse");
        String str3 = "";
        this.text = "";
        this.transcription = "";
        this.translations = new ArrayList();
        this.text = StringExtensionsKt.m108765d(word);
        ArrayList arrayListMo106153d = translationResponse.mo106153d(word);
        ArrayList<TranslationVariantDto> arrayList = new ArrayList();
        for (Object obj : arrayListMo106153d) {
            if (StringsKt.m157954A(((TranslationVariantDto) obj).getText(), word, true)) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        do {
            iM108734f = 0;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                transcription2 = ((TranslationVariantDto) next).getTranscription();
            }
        } while (transcription2 == null || transcription2.length() == 0);
        TranslationVariantDto translationVariantDto = (TranslationVariantDto) next;
        if (translationVariantDto != null && (transcription = translationVariantDto.getTranscription()) != null) {
            str3 = transcription;
        }
        this.transcription = str3;
        for (TranslationVariantDto translationVariantDto2 : arrayList) {
            m100708i(translationVariantDto2, str2);
            String partOfSpeech = translationVariantDto2.getPartOfSpeech();
            if (partOfSpeech != null && partOfSpeech.length() != 0) {
                hashSet.add(partOfSpeech);
            }
        }
        if (str != null && this.translations.size() == 1) {
            ((WordEditingAdapter.TranslationItem) CollectionsKt.m151148u0(this.translations)).m100740e(str);
        }
        if (hashSet.size() == 1) {
            iM108734f = ExtensionsKt.m108734f(StringUtil.f107087a, context, this.text, (String) CollectionsKt.m151146t0(hashSet));
        } else if (StringUtil.f107087a.m101065h(this.text)) {
            iM108734f = 13;
        }
        this.partOfSpeech = iM108734f;
        m100707g();
    }

    public WordCreatingKit(String word, String str) {
        Intrinsics.m151744j(word, "word");
        this.text = "";
        this.transcription = "";
        this.translations = new ArrayList();
        this.text = word;
        this.partOfSpeech = StringUtil.f107087a.m101065h(word) ? 13 : 0;
        m100701a(true, "", str == null ? "" : str);
    }

    /* JADX INFO: renamed from: a */
    private final void m100701a(boolean checked, String text, String context) {
        Object next;
        Iterator it = this.translations.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            WordEditingAdapter.TranslationItem translationItem = (WordEditingAdapter.TranslationItem) next;
            if (Intrinsics.m151739e(translationItem.getText(), text) && Intrinsics.m151739e(translationItem.getContext(), context)) {
                break;
            }
        }
        if (next == null) {
            this.translations.add(new WordEditingAdapter.TranslationItem(checked, text, context));
        }
    }

    /* JADX INFO: renamed from: b */
    public final List m100702b() {
        ArrayList arrayList = new ArrayList();
        int size = this.translations.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((WordEditingAdapter.TranslationItem) this.translations.get(i3)).getChecked()) {
                arrayList.add(this.translations.get(i3));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public int getPartOfSpeech() {
        return this.partOfSpeech;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public String getTranscription() {
        return this.transcription;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ArrayList getTranslations() {
        return this.translations;
    }

    /* JADX INFO: renamed from: g */
    public final void m100707g() {
        if (this.translations.size() == 1) {
            ((WordEditingAdapter.TranslationItem) this.translations.get(0)).m100739d(true);
        }
        if (this.translations.size() > 1) {
            ArrayList arrayList = this.translations;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        ((WordEditingAdapter.TranslationItem) this.translations.get(0)).m100739d(true);
                        break;
                    }
                } while (!((WordEditingAdapter.TranslationItem) it.next()).getChecked());
            } else {
                ((WordEditingAdapter.TranslationItem) this.translations.get(0)).m100739d(true);
                break;
            }
        }
        ArrayList arrayList2 = this.translations;
        if (arrayList2.size() > 1) {
            CollectionsKt.m151059D(arrayList2, new Comparator() { // from class: com.kursx.smartbook.cards.WordCreatingKit$initChecked$$inlined$sortByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ComparisonsKt.m151394d(Boolean.valueOf(((WordEditingAdapter.TranslationItem) obj2).getChecked()), Boolean.valueOf(((WordEditingAdapter.TranslationItem) obj).getChecked()));
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m100708i(TranslationVariantDto variant, String checkedTranslation) {
        Intrinsics.m151744j(variant, "variant");
        Set setM108660a = variant.m108660a();
        for (TranslationDto translationDto : variant.getTr()) {
            if (StringsKt.m158007W(translationDto.getText(), "\n", false, 2, null)) {
                for (String str : StringsKt.m157995O0(translationDto.getText(), new String[]{"\n"}, false, 0, 6, null)) {
                    m100701a(Intrinsics.m151739e(checkedTranslation, str), str, translationDto.m108655a(", "));
                }
            } else if (setM108660a.contains(translationDto.getText())) {
                m100701a(true, translationDto.getText(), translationDto.m108655a(", "));
            } else {
                m100701a(Intrinsics.m151739e(checkedTranslation, translationDto.getText()), translationDto.getText(), translationDto.m108655a(", "));
            }
        }
    }
}
