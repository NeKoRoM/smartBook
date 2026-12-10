package com.kursx.smartbook.translation;

import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import com.kursx.smartbook.shared.dto.WordCard;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "Lcom/kursx/smartbook/shared/dto/WordCard;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.ShortTranslationController$showData$translationsFromDB$1", m151441f = "ShortTranslationController.kt", m151442l = {263}, m151443m = "invokeSuspend")
final class ShortTranslationController$showData$translationsFromDB$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends WordCard>>, Object> {

    /* JADX INFO: renamed from: l */
    int f119913l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ShortTranslationController f119914m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BottomTranslationLayout f119915n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f119916o;

    /* JADX INFO: renamed from: com.kursx.smartbook.translation.ShortTranslationController$showData$translationsFromDB$1$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    /* synthetic */ class C159011 extends FunctionReferenceImpl implements Function0<Unit> {
        C159011(Object obj) {
            super(0, obj, BottomTranslationLayout.class, "hideWithoutAnimation", "hideWithoutAnimation()V", 0);
        }

        /* JADX INFO: renamed from: M */
        public final void m110081M() {
            ((BottomTranslationLayout) this.receiver).mo110030b();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m110081M();
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ShortTranslationController$showData$translationsFromDB$1(ShortTranslationController shortTranslationController, BottomTranslationLayout bottomTranslationLayout, String str, Continuation continuation) {
        super(2, continuation);
        this.f119914m = shortTranslationController;
        this.f119915n = bottomTranslationLayout;
        this.f119916o = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShortTranslationController$showData$translationsFromDB$1(this.f119914m, this.f119915n, this.f119916o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ShortTranslationController$showData$translationsFromDB$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f119913l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WordCardManagerButtonController wordCardManagerButtonController = this.f119914m.wordCardManagerButtonController;
            AppCompatImageView appCompatImageView = this.f119914m.addButton;
            ProgressBar progressBar = this.f119914m.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String();
            ViewGroup translationLayout = this.f119914m.getTranslationLayout();
            Function1 function1 = this.f119914m.refreshHoldersWithWord;
            C159011 c159011 = new C159011(this.f119915n);
            String str = this.f119916o;
            this.f119913l = 1;
            obj = wordCardManagerButtonController.mo100632a(true, str, null, progressBar, appCompatImageView, translationLayout, function1, c159011, true, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
