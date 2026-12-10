package com.kursx.smartbook.cards;

import com.afollestad.materialdialogs.MaterialDialog;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.cards.WordEditingActivity$save$1", m151441f = "WordEditingActivity.kt", m151442l = {77, 95}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class WordEditingActivity$save$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f106553l;

    /* JADX INFO: renamed from: m */
    Object f106554m;

    /* JADX INFO: renamed from: n */
    Object f106555n;

    /* JADX INFO: renamed from: o */
    int f106556o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ WordEditingActivity f106557p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordEditingActivity$save$1(WordEditingActivity wordEditingActivity, Continuation continuation) {
        super(2, continuation);
        this.f106557p = wordEditingActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordEditingActivity$save$1(this.f106557p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordEditingActivity$save$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:34:0x0118 A[LOOP:1: B:32:0x0112->B:34:0x0118, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0151 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0152  */
    /* JADX WARN: Code duplicated, block: B:41:0x015b  */
    /* JADX WARN: Code duplicated, block: B:42:0x016d  */
    /* JADX WARN: Code duplicated, block: B:44:0x017d  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ec A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MaterialDialog materialDialogM108703j;
        WordEditingKit wordEditingKit;
        WordCard word;
        WordEditingKit wordEditingKit2;
        ArrayList<WordEditingAdapter.TranslationItem> arrayList;
        ArrayList arrayList2;
        MaterialDialog materialDialog;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106556o;
        if (i3 != 0) {
            if (i3 == 1) {
                word = (WordCard) this.f106555n;
                wordEditingKit2 = (WordEditingKit) this.f106554m;
                materialDialogM108703j = (MaterialDialog) this.f106553l;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                materialDialog = (MaterialDialog) this.f106553l;
                ResultKt.m150695b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                WordEditingActivity wordEditingActivity = this.f106557p;
                wordEditingActivity.setResult(-1, wordEditingActivity.getIntent());
                this.f106557p.mo102079B(com.kursx.smartbook.shared.R.string.f117711b7);
            } else {
                this.f106557p.mo102079B(com.kursx.smartbook.shared.R.string.f117566L7);
            }
            materialDialog.cancel();
            this.f106557p.finish();
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        materialDialogM108703j = ActivityExtensionsKt.m108703j(this.f106557p);
        WordCreatingKit wordCreatingKitMo100710j = this.f106557p.m100668R0().mo100710j();
        Intrinsics.m151742h(wordCreatingKitMo100710j, "null cannot be cast to non-null type com.kursx.smartbook.cards.WordEditingKit");
        wordEditingKit = (WordEditingKit) wordCreatingKitMo100710j;
        word = wordEditingKit.getWord();
        if (!Intrinsics.m151739e(word.getText(), ViewExtensionsKt.m108775H(this.f106557p.m100673Y0())) || word.getPartOfSpeechIndex() != this.f106557p.m100670U0().getSelectedItemPosition()) {
            WordCreatingPresenter wordCreatingPresenterM100668R0 = this.f106557p.m100668R0();
            String strM100665N0 = this.f106557p.m100665N0();
            String strM108775H = ViewExtensionsKt.m108775H(this.f106557p.m100673Y0());
            int selectedItemPosition = this.f106557p.m100670U0().getSelectedItemPosition();
            this.f106553l = materialDialogM108703j;
            this.f106554m = wordEditingKit;
            this.f106555n = word;
            this.f106556o = 1;
            Object objM100720H = wordCreatingPresenterM100668R0.m100720H(strM100665N0, strM108775H, selectedItemPosition, this);
            if (objM100720H == objF) {
                return objF;
            }
            wordEditingKit2 = wordEditingKit;
            obj = objM100720H;
        } else if (this.f106557p.m100681k1()) {
            String strM108775H2 = ViewExtensionsKt.m108775H(this.f106557p.m100673Y0());
            String strM100665N1 = this.f106557p.m100665N0();
            int selectedItemPosition2 = this.f106557p.m100670U0().getSelectedItemPosition();
            String transcription = this.f106557p.getTranscription();
            ArrayList translations = wordEditingKit.getTranslations();
            arrayList = new ArrayList();
            for (Object obj2 : translations) {
                if (((WordEditingAdapter.TranslationItem) obj2).getChecked()) {
                    arrayList.add(obj2);
                }
            }
            arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
            for (WordEditingAdapter.TranslationItem translationItem : arrayList) {
                arrayList2.add(new WordCard.Translation(translationItem.getText(), translationItem.getContext()));
            }
            WordCard wordCard = new WordCard(strM108775H2, strM100665N1, selectedItemPosition2, transcription, arrayList2);
            wordCard.m108689k(word.getId());
            WordCreatingPresenter wordCreatingPresenterM100668R1 = this.f106557p.m100668R0();
            this.f106553l = materialDialogM108703j;
            this.f106554m = null;
            this.f106555n = null;
            this.f106556o = 2;
            obj = wordCreatingPresenterM100668R1.m100722J(wordCard, this);
            if (obj == objF) {
                return objF;
            }
            materialDialog = materialDialogM108703j;
            if (((Boolean) obj).booleanValue()) {
                WordEditingActivity wordEditingActivity2 = this.f106557p;
                wordEditingActivity2.setResult(-1, wordEditingActivity2.getIntent());
                this.f106557p.mo102079B(com.kursx.smartbook.shared.R.string.f117711b7);
            } else {
                this.f106557p.mo102079B(com.kursx.smartbook.shared.R.string.f117566L7);
            }
            materialDialog.cancel();
            this.f106557p.finish();
        } else {
            materialDialogM108703j.cancel();
            this.f106557p.mo102079B(com.kursx.smartbook.shared.R.string.f117593O7);
        }
        return Unit.f175455a;
        if (((Boolean) obj).booleanValue()) {
            this.f106557p.mo102079B(com.kursx.smartbook.shared.R.string.f117460A0);
            return Unit.f175455a;
        }
        wordEditingKit = wordEditingKit2;
        if (this.f106557p.m100681k1()) {
            String strM108775H3 = ViewExtensionsKt.m108775H(this.f106557p.m100673Y0());
            String strM100665N2 = this.f106557p.m100665N0();
            int selectedItemPosition3 = this.f106557p.m100670U0().getSelectedItemPosition();
            String transcription2 = this.f106557p.getTranscription();
            ArrayList translations2 = wordEditingKit.getTranslations();
            arrayList = new ArrayList();
            while (r14.hasNext()) {
                if (((WordEditingAdapter.TranslationItem) obj2).getChecked()) {
                    arrayList.add(obj2);
                }
            }
            arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
            while (r14.hasNext()) {
                arrayList2.add(new WordCard.Translation(translationItem.getText(), translationItem.getContext()));
            }
            WordCard wordCard2 = new WordCard(strM108775H3, strM100665N2, selectedItemPosition3, transcription2, arrayList2);
            wordCard2.m108689k(word.getId());
            WordCreatingPresenter wordCreatingPresenterM100668R2 = this.f106557p.m100668R0();
            this.f106553l = materialDialogM108703j;
            this.f106554m = null;
            this.f106555n = null;
            this.f106556o = 2;
            obj = wordCreatingPresenterM100668R2.m100722J(wordCard2, this);
            if (obj == objF) {
                return objF;
            }
            materialDialog = materialDialogM108703j;
            if (((Boolean) obj).booleanValue()) {
                WordEditingActivity wordEditingActivity3 = this.f106557p;
                wordEditingActivity3.setResult(-1, wordEditingActivity3.getIntent());
                this.f106557p.mo102079B(com.kursx.smartbook.shared.R.string.f117711b7);
            } else {
                this.f106557p.mo102079B(com.kursx.smartbook.shared.R.string.f117566L7);
            }
            materialDialog.cancel();
            this.f106557p.finish();
        } else {
            materialDialogM108703j.cancel();
            this.f106557p.mo102079B(com.kursx.smartbook.shared.R.string.f117593O7);
        }
        return Unit.f175455a;
    }
}
