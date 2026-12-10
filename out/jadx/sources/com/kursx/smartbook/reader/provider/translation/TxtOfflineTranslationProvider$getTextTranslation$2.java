package com.kursx.smartbook.reader.provider.translation;

import androidx.appcompat.widget.AppCompatImageView;
import com.json.C13864o6;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.text.TextTranslationResponse;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.kursx.smartbook.translation.TranslationType;
import com.kursx.smartbook.translation.handler.TranslationResponseHandler;
import com.kursx.smartbook.translation.handler.TranslationResponseHandlerKt;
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

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.provider.translation.TxtOfflineTranslationProvider$getTextTranslation$2", m151441f = "TxtOfflineTranslationProvider.kt", m151442l = {C13864o6.f102389f}, m151443m = "invokeSuspend")
final class TxtOfflineTranslationProvider$getTextTranslation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f114058l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TxtOfflineTranslationProvider f114059m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f114060n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f114061o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AppCompatImageView f114062p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ TranslationType f114063q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Direction f114064r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ BookEntity f114065s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TxtOfflineTranslationProvider$getTextTranslation$2(TxtOfflineTranslationProvider txtOfflineTranslationProvider, int i3, String str, AppCompatImageView appCompatImageView, TranslationType translationType, Direction direction, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f114059m = txtOfflineTranslationProvider;
        this.f114060n = i3;
        this.f114061o = str;
        this.f114062p = appCompatImageView;
        this.f114063q = translationType;
        this.f114064r = direction;
        this.f114065s = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TxtOfflineTranslationProvider$getTextTranslation$2(this.f114059m, this.f114060n, this.f114061o, this.f114062p, this.f114063q, this.f114064r, this.f114065s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TxtOfflineTranslationProvider$getTextTranslation$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f114058l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (this.f114059m.getTxtOfflineTranslator().getOfflineExists() && this.f114060n < this.f114059m.getTxtOfflineTranslator().getParagraphs().size()) {
                String str = this.f114061o;
                String id = TextTranslator.Text.getId();
                Object obj2 = this.f114059m.getTxtOfflineTranslator().getParagraphs().get(this.f114060n);
                Intrinsics.m151743i(obj2, "get(...)");
                ServerTranslation serverTranslation = new ServerTranslation(str, id, new TextTranslationResponse((String) obj2));
                String strM110471a = TranslationResponseHandler.DefaultImpls.m110471a(TranslationResponseHandlerKt.m110472a(Translator.INSTANCE.m102627a(serverTranslation.getTranslator())), serverTranslation, null, 2, null);
                return strM110471a == null ? StringResKt.m109984b(StringRes.translation_not_found, new Object[0]) : strM110471a;
            }
            TxtOfflineTranslationProvider txtOfflineTranslationProvider = this.f114059m;
            AppCompatImageView appCompatImageView = this.f114062p;
            String str2 = this.f114061o;
            TranslationType translationType = this.f114063q;
            Direction direction = this.f114064r;
            BookEntity bookEntity = this.f114065s;
            this.f114058l = 1;
            obj = txtOfflineTranslationProvider.m105868e(appCompatImageView, str2, translationType, direction, bookEntity, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return (String) obj;
    }
}
