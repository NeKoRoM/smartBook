package com.kursx.smartbook.cards;

import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.cards.WordCreatingActivity$save$1", m151441f = "WordCreatingActivity.kt", m151442l = {288}, m151443m = "invokeSuspend")
final class WordCreatingActivity$save$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f106506l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCreatingActivity f106507m;

    /* JADX INFO: renamed from: com.kursx.smartbook.cards.WordCreatingActivity$save$1$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.cards.WordCreatingActivity$save$1$1", m151441f = "WordCreatingActivity.kt", m151442l = {300}, m151443m = "invokeSuspend")
    static final class C144871 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f106508l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ WordCreatingActivity f106509m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C144871(WordCreatingActivity wordCreatingActivity, Continuation continuation) {
            super(2, continuation);
            this.f106509m = wordCreatingActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C144871(this.f106509m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Function1 function1, Continuation continuation) {
            return ((C144871) create(function1, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f106508l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                WordCreatingPresenter wordCreatingPresenterM100668R0 = this.f106509m.m100668R0();
                String strM108775H = ViewExtensionsKt.m108775H(this.f106509m.m100673Y0());
                int selectedItemPosition = this.f106509m.m100670U0().getSelectedItemPosition();
                String transcription = this.f106509m.getTranscription();
                String strM100665N0 = this.f106509m.m100665N0();
                String str = this.f106509m.bookExtra;
                String str2 = this.f106509m.chapterExtra;
                this.f106508l = 1;
                if (wordCreatingPresenterM100668R0.m100721I(strM108775H, selectedItemPosition, transcription, strM100665N0, str, str2, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordCreatingActivity$save$1(WordCreatingActivity wordCreatingActivity, Continuation continuation) {
        super(2, continuation);
        this.f106507m = wordCreatingActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m100684i(WordCreatingActivity wordCreatingActivity, Unit unit) {
        wordCreatingActivity.setResult(-1, wordCreatingActivity.getIntent());
        wordCreatingActivity.finish();
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordCreatingActivity$save$1(this.f106507m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordCreatingActivity$save$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106506l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WordCreatingPresenter wordCreatingPresenterM100668R0 = this.f106507m.m100668R0();
            String strM100665N0 = this.f106507m.m100665N0();
            String text = this.f106507m.m100668R0().mo100710j().getText();
            int selectedItemPosition = this.f106507m.m100670U0().getSelectedItemPosition();
            this.f106506l = 1;
            obj = wordCreatingPresenterM100668R0.m100720H(strM100665N0, text, selectedItemPosition, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            this.f106507m.mo102079B(com.kursx.smartbook.shared.R.string.f117460A0);
            return Unit.f175455a;
        }
        if (this.f106507m.m100681k1()) {
            WordCreatingActivity wordCreatingActivity = this.f106507m;
            C144871 c144871 = new C144871(wordCreatingActivity, null);
            final WordCreatingActivity wordCreatingActivity2 = this.f106507m;
            wordCreatingActivity.mo102095j(c144871, new Function1() { // from class: com.kursx.smartbook.cards.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WordCreatingActivity$save$1.m100684i(wordCreatingActivity2, (Unit) obj2);
                }
            }, true);
        } else {
            this.f106507m.mo102079B(com.kursx.smartbook.shared.R.string.f117593O7);
        }
        return Unit.f175455a;
    }
}
