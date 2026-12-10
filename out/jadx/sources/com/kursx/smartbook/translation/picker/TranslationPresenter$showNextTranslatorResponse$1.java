package com.kursx.smartbook.translation.picker;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.translation.TranslationManager;
import com.kursx.smartbook.translation.TranslationType;
import com.kursx.smartbook.translation.screen.BottomTranslatorHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.picker.TranslationPresenter$showNextTranslatorResponse$1", m151441f = "TranslationPresenter.kt", m151442l = {88, 96}, m151443m = "invokeSuspend")
final class TranslationPresenter$showNextTranslatorResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f120612l;

    /* JADX INFO: renamed from: m */
    int f120613m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BottomTranslatorHolder f120614n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TranslationPresenter f120615o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Translator f120616p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f120617q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Direction f120618r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ boolean f120619s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslationPresenter$showNextTranslatorResponse$1(BottomTranslatorHolder bottomTranslatorHolder, TranslationPresenter translationPresenter, Translator translator, String str, Direction direction, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f120614n = bottomTranslatorHolder;
        this.f120615o = translationPresenter;
        this.f120616p = translator;
        this.f120617q = str;
        this.f120618r = direction;
        this.f120619s = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TranslationPresenter$showNextTranslatorResponse$1(this.f120614n, this.f120615o, this.f120616p, this.f120617q, this.f120618r, this.f120619s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TranslationPresenter$showNextTranslatorResponse$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM110116N;
        ServerTranslation serverTranslation;
        BottomTranslatorHolder bottomTranslatorHolder;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f120613m;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
                objM110116N = obj;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                serverTranslation = (ServerTranslation) this.f120612l;
                ResultKt.m150695b(obj);
            }
            bottomTranslatorHolder = this.f120614n;
            if (bottomTranslatorHolder != null) {
                bottomTranslatorHolder.m110612h(serverTranslation == null);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        BottomTranslatorHolder bottomTranslatorHolder2 = this.f120614n;
        if (bottomTranslatorHolder2 != null) {
            bottomTranslatorHolder2.m110611g();
        }
        TranslationManager translationManager = this.f120615o.translationManager;
        List listE = CollectionsKt.m151033e(this.f120616p);
        String str = this.f120617q;
        Direction direction = this.f120618r;
        TranslationType translationType = this.f120616p instanceof WordTranslator ? TranslationType.Word : TranslationType.Text;
        this.f120613m = 1;
        objM110116N = TranslationManager.m110116N(translationManager, listE, str, direction, null, null, translationType, false, null, this, PsExtractor.AUDIO_STREAM, null);
        if (objM110116N == objF) {
            return objF;
        }
        serverTranslation = (ServerTranslation) objM110116N;
        if (serverTranslation != null) {
            TranslationPresenter translationPresenter = this.f120615o;
            boolean z2 = this.f120619s;
            Direction direction2 = this.f120618r;
            this.f120612l = serverTranslation;
            this.f120613m = 2;
            if (translationPresenter.m110543z(serverTranslation, z2, direction2, this) == objF) {
                return objF;
            }
        } else {
            serverTranslation = null;
        }
        bottomTranslatorHolder = this.f120614n;
        if (bottomTranslatorHolder != null) {
            bottomTranslatorHolder.m110612h(serverTranslation == null);
        }
        return Unit.f175455a;
    }
}
