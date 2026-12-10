package com.kursx.smartbook.cards;

import android.widget.ImageView;
import android.widget.ProgressBar;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.shared.dto.CardCreatorContractDto;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.dto.TranslationVariantDto;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.translation.TranslationManager;
import com.kursx.smartbook.translation.TranslationType;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.cards.WordCardManagerButtonControllerImpl$updateButton$2$1$1", m151441f = "WordCardManagerButtonControllerImpl.kt", m151442l = {173, 185, 198}, m151443m = "invokeSuspend")
final class WordCardManagerButtonControllerImpl$updateButton$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f106453l;

    /* JADX INFO: renamed from: m */
    Object f106454m;

    /* JADX INFO: renamed from: n */
    Object f106455n;

    /* JADX INFO: renamed from: o */
    Object f106456o;

    /* JADX INFO: renamed from: p */
    Object f106457p;

    /* JADX INFO: renamed from: q */
    int f106458q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ WordCardManagerButtonControllerImpl f106459r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ String f106460s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ ProgressBar f106461t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ ImageView f106462u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ Ref.ObjectRef f106463v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ Function1 f106464w;

    /* JADX INFO: renamed from: x */
    final /* synthetic */ String f106465x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordCardManagerButtonControllerImpl$updateButton$2$1$1(WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl, String str, ProgressBar progressBar, ImageView imageView, Ref.ObjectRef objectRef, Function1 function1, String str2, Continuation continuation) {
        super(2, continuation);
        this.f106459r = wordCardManagerButtonControllerImpl;
        this.f106460s = str;
        this.f106461t = progressBar;
        this.f106462u = imageView;
        this.f106463v = objectRef;
        this.f106464w = function1;
        this.f106465x = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordCardManagerButtonControllerImpl$updateButton$2$1$1(this.f106459r, this.f106460s, this.f106461t, this.f106462u, this.f106463v, this.f106464w, this.f106465x, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordCardManagerButtonControllerImpl$updateButton$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:36:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM110144I;
        TranslationResponse translationResponseM106111b;
        String str;
        Ref.ObjectRef objectRef;
        Iterator it;
        String str2;
        WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl;
        Object objMo101658g;
        TranslationVariantDto translationVariantDto;
        CardCreatorContractDto cardCreatorContractDto;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106458q;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
                objM110144I = obj;
            } else if (i3 == 2) {
                it = (Iterator) this.f106457p;
                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) this.f106456o;
                wordCardManagerButtonControllerImpl = (WordCardManagerButtonControllerImpl) this.f106455n;
                str2 = (String) this.f106454m;
                String str3 = (String) this.f106453l;
                ResultKt.m150695b(obj);
                objectRef = objectRef2;
                str = str3;
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.m151743i(next, "next(...)");
                    translationVariantDto = (TranslationVariantDto) next;
                    if (str2 != null || Intrinsics.m151739e(translationVariantDto.getPartOfSpeech(), str2)) {
                        cardCreatorContractDto = new CardCreatorContractDto(translationVariantDto.getText(), wordCardManagerButtonControllerImpl.language, null, wordCardManagerButtonControllerImpl.wordContext, wordCardManagerButtonControllerImpl.bookName, wordCardManagerButtonControllerImpl.chapterName, translationVariantDto, null, 128, null);
                        this.f106453l = str;
                        this.f106454m = str2;
                        this.f106455n = wordCardManagerButtonControllerImpl;
                        this.f106456o = objectRef;
                        this.f106457p = it;
                        this.f106458q = 2;
                        if (wordCardManagerButtonControllerImpl.m100605B(cardCreatorContractDto, this) == objF) {
                            return objF;
                        }
                    }
                }
                WordsRepository wordsRepository = wordCardManagerButtonControllerImpl.wordsRepository;
                String str4 = wordCardManagerButtonControllerImpl.language;
                this.f106453l = objectRef;
                this.f106454m = null;
                this.f106455n = null;
                this.f106456o = null;
                this.f106457p = null;
                this.f106458q = 3;
                objMo101658g = wordsRepository.mo101658g(str4, str, this);
                if (objMo101658g == objF) {
                    return objF;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ref.ObjectRef objectRef3 = (Ref.ObjectRef) this.f106453l;
                ResultKt.m150695b(obj);
                objectRef = objectRef3;
                objMo101658g = obj;
            }
            objectRef.f175969b = objMo101658g;
            ViewExtensionsKt.m108795p(this.f106461t);
            this.f106459r.m100604A(this.f106462u, (List) this.f106463v.f175969b);
            this.f106464w.invoke(this.f106460s);
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        TranslationManager translationManager = this.f106459r.translationManager;
        String str5 = this.f106460s;
        Direction direction = new Direction(this.f106459r.language, this.f106459r.prefs.m104959v());
        String str6 = this.f106459r.wordContext;
        TranslationType translationType = StringUtil.f107087a.m101065h(this.f106460s) ? TranslationType.Word : TranslationType.Phrase;
        this.f106458q = 1;
        objM110144I = translationManager.m110144I(str5, direction, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? null : null, (4 & 16) != 0 ? null : str6, translationType, this);
        if (objM110144I == objF) {
            return objF;
        }
        ServerTranslation serverTranslation = (ServerTranslation) objM110144I;
        if (serverTranslation != null && (translationResponseM106111b = serverTranslation.m106111b()) != null) {
            str = this.f106460s;
            String str7 = this.f106465x;
            WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl2 = this.f106459r;
            objectRef = this.f106463v;
            it = translationResponseM106111b.mo106153d(str).iterator();
            Intrinsics.m151743i(it, "iterator(...)");
            str2 = str7;
            wordCardManagerButtonControllerImpl = wordCardManagerButtonControllerImpl2;
            while (it.hasNext()) {
                Object next2 = it.next();
                Intrinsics.m151743i(next2, "next(...)");
                translationVariantDto = (TranslationVariantDto) next2;
                if (str2 != null) {
                }
                cardCreatorContractDto = new CardCreatorContractDto(translationVariantDto.getText(), wordCardManagerButtonControllerImpl.language, null, wordCardManagerButtonControllerImpl.wordContext, wordCardManagerButtonControllerImpl.bookName, wordCardManagerButtonControllerImpl.chapterName, translationVariantDto, null, 128, null);
                this.f106453l = str;
                this.f106454m = str2;
                this.f106455n = wordCardManagerButtonControllerImpl;
                this.f106456o = objectRef;
                this.f106457p = it;
                this.f106458q = 2;
                if (wordCardManagerButtonControllerImpl.m100605B(cardCreatorContractDto, this) == objF) {
                    return objF;
                }
            }
            WordsRepository wordsRepository2 = wordCardManagerButtonControllerImpl.wordsRepository;
            String str8 = wordCardManagerButtonControllerImpl.language;
            this.f106453l = objectRef;
            this.f106454m = null;
            this.f106455n = null;
            this.f106456o = null;
            this.f106457p = null;
            this.f106458q = 3;
            objMo101658g = wordsRepository2.mo101658g(str8, str, this);
            if (objMo101658g == objF) {
                return objF;
            }
            objectRef.f175969b = objMo101658g;
        }
        ViewExtensionsKt.m108795p(this.f106461t);
        this.f106459r.m100604A(this.f106462u, (List) this.f106463v.f175969b);
        this.f106464w.invoke(this.f106460s);
        return Unit.f175455a;
    }
}
