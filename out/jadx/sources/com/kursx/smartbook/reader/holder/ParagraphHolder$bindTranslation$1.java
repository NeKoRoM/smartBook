package com.kursx.smartbook.reader.holder;

import androidx.appcompat.widget.AppCompatImageView;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.translation.TranslationType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.ParagraphHolder$bindTranslation$1", m151441f = "ParagraphHolder.kt", m151442l = {523}, m151443m = "invokeSuspend")
final class ParagraphHolder$bindTranslation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113434l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f113435m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ParagraphHolder f113436n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Object f113437o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f113438p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ boolean f113439q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ParagraphHolder$bindTranslation$1(ParagraphHolder paragraphHolder, Object obj, int i3, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f113436n = paragraphHolder;
        this.f113437o = obj;
        this.f113438p = i3;
        this.f113439q = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ParagraphHolder$bindTranslation$1 paragraphHolder$bindTranslation$1 = new ParagraphHolder$bindTranslation$1(this.f113436n, this.f113437o, this.f113438p, this.f113439q, continuation);
        paragraphHolder$bindTranslation$1.f113435m = obj;
        return paragraphHolder$bindTranslation$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ParagraphHolder$bindTranslation$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f113434l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.f113435m;
            ViewExtensionsKt.m108797r(this.f113436n.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String());
            this.f113436n.m105498j0();
            String strMo105242a = this.f113436n.getChapterTextProvider().getBinder().mo105242a(this.f113437o);
            ChapterTranslationProvider chapterTranslationProvider = this.f113436n.getChapterTranslationProvider();
            AppCompatImageView translator = this.f113436n.getTranslator();
            BookEntity bookEntity = this.f113436n.getReaderUIState().getChapterModel().getBookEntity();
            ChapterTextProvider chapterTextProvider = this.f113436n.getChapterTextProvider();
            int i4 = this.f113438p;
            TranslationType translationType = this.f113439q ? TranslationType.Auto : TranslationType.Text;
            Direction directionM105659c = this.f113436n.getReaderUIState().m105659c();
            this.f113435m = coroutineScope2;
            this.f113434l = 1;
            Object objMo105866c = chapterTranslationProvider.mo105866c(translator, bookEntity, strMo105242a, chapterTextProvider, i4, translationType, directionM105659c, this);
            if (objMo105866c == objF) {
                return objF;
            }
            coroutineScope = coroutineScope2;
            obj = objMo105866c;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.f113435m;
            ResultKt.m150695b(obj);
        }
        String string = (String) obj;
        if (string == null) {
            string = this.f113436n.itemView.getContext().getString(R.string.f117894v7);
            Intrinsics.m151743i(string, "getString(...)");
        }
        if (CoroutineScopeKt.m158415i(coroutineScope)) {
            this.f113436n.m105509v0(string);
            ViewExtensionsKt.m108795p(this.f113436n.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String());
            this.f113436n.m105507u0();
        }
        return Unit.f175455a;
    }
}
