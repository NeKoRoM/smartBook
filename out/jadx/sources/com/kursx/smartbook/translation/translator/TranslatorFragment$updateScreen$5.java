package com.kursx.smartbook.translation.translator;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.exception.TranslationException;
import com.kursx.smartbook.server.google.GoogleWordResponse;
import com.kursx.smartbook.server.google.GoogleWordTranslator;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.translator.TranslatorFragment$updateScreen$5", m151441f = "TranslatorFragment.kt", m151442l = {507}, m151443m = "invokeSuspend")
final class TranslatorFragment$updateScreen$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f120879l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ String f120880m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TranslatorFragment f120881n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ServerTranslation f120882o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Direction f120883p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslatorFragment$updateScreen$5(String str, TranslatorFragment translatorFragment, ServerTranslation serverTranslation, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f120880m = str;
        this.f120881n = translatorFragment;
        this.f120882o = serverTranslation;
        this.f120883p = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TranslatorFragment$updateScreen$5(this.f120880m, this.f120881n, this.f120882o, this.f120883p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TranslatorFragment$updateScreen$5) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f120879l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                if (this.f120880m.length() == 0) {
                    GoogleWordTranslator googleWordTranslator = (GoogleWordTranslator) this.f120881n.m110747L0().get();
                    String strM108765d = StringExtensionsKt.m108765d(this.f120882o.getText());
                    Direction direction = this.f120883p;
                    this.f120879l = 1;
                    obj = googleWordTranslator.m106354i(strM108765d, direction, this);
                    if (obj == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            GoogleWordResponse googleWordResponse = (GoogleWordResponse) obj;
            if (googleWordResponse != null) {
                this.f120881n.m110720m1(googleWordResponse.getTranscription());
            }
        } catch (Throwable th) {
            if ((th instanceof CancellationException) || (th instanceof IOException) || (th instanceof TranslationException)) {
                th.printStackTrace();
            } else {
                LoggerKt.m108356c(th, null, 2, null);
            }
        }
        return Unit.f175455a;
    }
}
