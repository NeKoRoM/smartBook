package com.kursx.smartbook.reader.provider.translation;

import androidx.appcompat.widget.AppCompatImageView;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.provider.translation.XmlOfflineTranslationProvider$getTextTranslation$2", m151441f = "XmlOfflineTranslationProvider.kt", m151442l = {58}, m151443m = "invokeSuspend")
final class XmlOfflineTranslationProvider$getTextTranslation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f114073l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ XmlOfflineTranslationProvider f114074m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f114075n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AppCompatImageView f114076o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ TranslationType f114077p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Direction f114078q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ BookEntity f114079r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    XmlOfflineTranslationProvider$getTextTranslation$2(XmlOfflineTranslationProvider xmlOfflineTranslationProvider, String str, AppCompatImageView appCompatImageView, TranslationType translationType, Direction direction, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f114074m = xmlOfflineTranslationProvider;
        this.f114075n = str;
        this.f114076o = appCompatImageView;
        this.f114077p = translationType;
        this.f114078q = direction;
        this.f114079r = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new XmlOfflineTranslationProvider$getTextTranslation$2(this.f114074m, this.f114075n, this.f114076o, this.f114077p, this.f114078q, this.f114079r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((XmlOfflineTranslationProvider$getTextTranslation$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f114073l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            String strM105881f = this.f114074m.xmlOfflineTranslator.m105881f(this.f114075n);
            String str = null;
            if (strM105881f != null) {
                ServerTranslation serverTranslation = new ServerTranslation(this.f114075n, TextTranslator.Text.getId(), new TextTranslationResponse(strM105881f));
                String strM110471a = TranslationResponseHandler.DefaultImpls.m110471a(TranslationResponseHandlerKt.m110472a(Translator.INSTANCE.m102627a(serverTranslation.getTranslator())), serverTranslation, null, 2, null);
                if (strM110471a == null) {
                    strM110471a = StringResKt.m109984b(StringRes.translation_not_found, new Object[0]);
                }
                str = strM110471a;
            }
            if (str != null) {
                return str;
            }
            XmlOfflineTranslationProvider xmlOfflineTranslationProvider = this.f114074m;
            AppCompatImageView appCompatImageView = this.f114076o;
            String str2 = this.f114075n;
            TranslationType translationType = this.f114077p;
            Direction direction = this.f114078q;
            BookEntity bookEntity = this.f114079r;
            this.f114073l = 1;
            obj = xmlOfflineTranslationProvider.m105868e(appCompatImageView, str2, translationType, direction, bookEntity, this);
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
