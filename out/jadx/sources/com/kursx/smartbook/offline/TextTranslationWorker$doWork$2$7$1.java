package com.kursx.smartbook.offline;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.ServerImplKt;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.SingleShotTranslator;
import com.kursx.smartbook.server.TranslationUseCase;
import com.kursx.smartbook.server.exception.NotSubscribedException;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.LoggerKt;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0004H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/kursx/smartbook/server/ServerTranslation;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.TextTranslationWorker$doWork$2$7$1", m151441f = "TextTranslationWorker.kt", m151442l = {172}, m151443m = "invokeSuspend")
final class TextTranslationWorker$doWork$2$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends ServerTranslation>>, Object> {

    /* JADX INFO: renamed from: l */
    Object f111806l;

    /* JADX INFO: renamed from: m */
    Object f111807m;

    /* JADX INFO: renamed from: n */
    int f111808n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f111809o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ TextTranslationWorker f111810p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Direction f111811q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ TranslationUseCase f111812r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextTranslationWorker$doWork$2$7$1(String str, TextTranslationWorker textTranslationWorker, Direction direction, TranslationUseCase translationUseCase, Continuation continuation) {
        super(2, continuation);
        this.f111809o = str;
        this.f111810p = textTranslationWorker;
        this.f111811q = direction;
        this.f111812r = translationUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextTranslationWorker$doWork$2$7$1(this.f111809o, this.f111810p, this.f111811q, this.f111812r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TextTranslationWorker$doWork$2$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
        String str;
        HttpException e3;
        IOException e4;
        NotSubscribedException e5;
        String str2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111808n;
        ServerTranslation serverTranslation = null;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            String str3 = this.f111809o;
            try {
                SingleShotTranslator singleShotTranslator = this.f111810p.translationManager;
                String str4 = this.f111809o;
                Direction direction = this.f111811q;
                TranslationUseCase translationUseCase = this.f111812r;
                String strM101713r = this.f111810p.m104391M().m101713r();
                this.f111806l = str3;
                this.f111807m = str3;
                this.f111808n = 1;
                Object objM106119a = singleShotTranslator.m106119a(str4, direction, translationUseCase, strM101713r, null, this);
                if (objM106119a == objF) {
                    return objF;
                }
                str2 = str3;
                obj = objM106119a;
                str = str2;
            } catch (NotSubscribedException e6) {
                str = str3;
                e5 = e6;
                e5.printStackTrace();
                str2 = str;
            } catch (IOException e7) {
                str = str3;
                e4 = e7;
                e4.printStackTrace();
                str2 = str;
            } catch (HttpException e8) {
                str = str3;
                e3 = e8;
                if (!ServerImplKt.m106107d(e3)) {
                    LoggerKt.m108356c(new SmartBookHttpException(e3, "TextTranslationWorker"), null, 2, null);
                }
                str2 = str;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) this.f111807m;
            str = (String) this.f111806l;
            try {
                ResultKt.m150695b(obj);
            } catch (NotSubscribedException e9) {
                e5 = e9;
                e5.printStackTrace();
                str2 = str;
            } catch (IOException e10) {
                e4 = e10;
                e4.printStackTrace();
                str2 = str;
            } catch (HttpException e11) {
                e3 = e11;
                if (!ServerImplKt.m106107d(e3)) {
                    LoggerKt.m108356c(new SmartBookHttpException(e3, "TextTranslationWorker"), null, 2, null);
                }
                str2 = str;
            }
        }
        serverTranslation = (ServerTranslation) obj;
        return TuplesKt.m150704a(str2, serverTranslation);
    }
}
