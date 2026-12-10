package com.kursx.smartbook.settings.translators.comparing;

import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.server.usecase.GetTranslationsUseCase;
import com.kursx.smartbook.shared.LoggerKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.translators.comparing.ComparingViewModel$getTranslations$1", m151441f = "ComparingViewModel.kt", m151442l = {175}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ComparingViewModel$getTranslations$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f116738l;

    /* JADX INFO: renamed from: m */
    Object f116739m;

    /* JADX INFO: renamed from: n */
    int f116740n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ComparingViewModel f116741o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComparingViewModel$getTranslations$1(ComparingViewModel comparingViewModel, Continuation continuation) {
        super(2, continuation);
        this.f116741o = comparingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ComparingViewModel$getTranslations$1(this.f116741o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ComparingViewModel$getTranslations$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        int i3;
        Object value;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = this.f116740n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (this.f116741o.getSource().isEmpty()) {
                return Unit.f175455a;
            }
            this.f116741o.translations.setValue(this.f116741o.m107840F());
            int iM107839E = this.f116741o.m107839E();
            str = (String) CollectionsKt.m151154x0(this.f116741o.getSource(), iM107839E);
            if (str == null) {
                this.f116741o.translations.setValue(new ComparingState(0, this.f116741o.testingFinished, false, CollectionsKt.m151042n(), this.f116741o.m107854u()));
                return Unit.f175455a;
            }
            GetTranslationsUseCase getTranslationsUseCase = this.f116741o.getTranslationsUseCase;
            String str2 = (String) this.f116741o.getLanguage().getValue();
            this.f116739m = str;
            this.f116738l = iM107839E;
            this.f116740n = 1;
            Object objM106575c = getTranslationsUseCase.m106575c(str, str2, this);
            if (objM106575c == objF) {
                return objF;
            }
            i3 = iM107839E;
            value = objM106575c;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = this.f116738l;
            str = (String) this.f116739m;
            ResultKt.m150695b(obj);
            value = ((Result) obj).getValue();
            i3 = i5;
        }
        String str3 = str;
        ComparingViewModel comparingViewModel = this.f116741o;
        if (Result.m150691i(value)) {
            MutableStateFlow mutableStateFlow = comparingViewModel.translations;
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ((Map) value).entrySet()) {
                Object[] objArr = (Object[]) entry.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : objArr) {
                    Translator translatorM102628b = Translator.INSTANCE.m102628b((String) obj2);
                    if (CollectionsKt.m151126j0(comparingViewModel.m107855w(), translatorM102628b)) {
                        translatorM102628b = null;
                    }
                    if (translatorM102628b != null) {
                        arrayList2.add(translatorM102628b);
                    }
                }
                ComparingState.Translation translation = !arrayList2.isEmpty() ? new ComparingState.Translation((String) entry.getKey(), arrayList2) : null;
                if (translation != null) {
                    arrayList.add(translation);
                }
            }
            mutableStateFlow.setValue(new ComparingState(i3, str3, false, arrayList, comparingViewModel.m107854u()));
        }
        ComparingViewModel comparingViewModel2 = this.f116741o;
        Throwable thM150688e = Result.m150688e(value);
        if (thM150688e != null) {
            String message = thM150688e.getMessage();
            if (message == null) {
                message = "Error";
            }
            if (thM150688e instanceof HttpException) {
                LoggerKt.m108356c(new SmartBookHttpException((HttpException) thM150688e, "ComparingViewModel " + comparingViewModel2.getLanguage().getValue() + " " + i3), null, 2, null);
            } else if (thM150688e instanceof IOException) {
                thM150688e.printStackTrace();
                message = IOExtensionsKt.m106298u((IOException) thM150688e, comparingViewModel2.stringResource, comparingViewModel2.networkManager, comparingViewModel2.remoteConfig);
            } else {
                LoggerKt.m108356c(new Exception(thM150688e), null, 2, null);
            }
            comparingViewModel2.translations.setValue(new ComparingState(0, message, false, CollectionsKt.m151042n(), comparingViewModel2.m107854u()));
        }
        return Unit.f175455a;
    }
}
