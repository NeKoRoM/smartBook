package com.kursx.smartbook.offline;

import com.kursx.smartbook.p211db.repository.EmphasisRepository;
import com.kursx.smartbook.p211db.table.EmphasisEntity;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.api.MorpherApi;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/db/table/EmphasisEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.EmphasisManager$convertEmphasis$2", m151441f = "EmphasisManager.kt", m151442l = {145, 153, 168}, m151443m = "invokeSuspend")
final class EmphasisManager$convertEmphasis$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EmphasisEntity>, Object> {

    /* JADX INFO: renamed from: l */
    Object f111548l;

    /* JADX INFO: renamed from: m */
    int f111549m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ EmphasisManager f111550n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f111551o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ boolean f111552p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EmphasisManager$convertEmphasis$2(EmphasisManager emphasisManager, String str, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f111550n = emphasisManager;
        this.f111551o = str;
        this.f111552p = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EmphasisManager$convertEmphasis$2(this.f111550n, this.f111551o, this.f111552p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EmphasisManager$convertEmphasis$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws EmphasisManager.EmphasisException {
        String str;
        EmphasisEntity emphasisEntity;
        EmphasisEntity emphasisEntity2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111549m;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EmphasisRepository emphasisRepository = this.f111550n.emphasisRepository;
                String strM108766e = StringExtensionsKt.m108766e(this.f111551o);
                this.f111549m = 1;
                obj = emphasisRepository.m101583d(strM108766e, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    if (i3 == 2) {
                        emphasisEntity2 = (EmphasisEntity) this.f111548l;
                        ResultKt.m150695b(obj);
                    }
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    emphasisEntity = (EmphasisEntity) this.f111548l;
                    ResultKt.m150695b(obj);
                }
                ResultKt.m150695b(obj);
            }
            EmphasisEntity emphasisEntity3 = (EmphasisEntity) obj;
            if (emphasisEntity3 != null) {
                return emphasisEntity3;
            }
            this.f111550n.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "emphasis"));
            Response responseExecute = Api.DefaultImpls.m106217b(this.f111550n.api, StringExtensionsKt.m108766e(this.f111551o), null, 2, null).execute();
            ResponseBody responseBody = (ResponseBody) responseExecute.m165518a();
            String strString = responseBody != null ? responseBody.string() : null;
            if (responseExecute.m165521e() && strString != null) {
                emphasisEntity2 = new EmphasisEntity(StringExtensionsKt.m108766e(this.f111551o), strString);
                EmphasisRepository emphasisRepository2 = this.f111550n.emphasisRepository;
                this.f111548l = emphasisEntity2;
                this.f111549m = 2;
                return emphasisRepository2.m101585f(emphasisEntity2, this) == objF ? objF : emphasisEntity2;
            }
            MorpherApi morpherApi = (MorpherApi) new Retrofit.Builder().m165536c("https://ws3.morpher.ru").m165535b(ScalarsConverterFactory.m165586a()).m165538e().m165526b(MorpherApi.class);
            String str2 = this.f111551o;
            EmphasisManager emphasisManager = this.f111550n;
            Response responseExecute2 = morpherApi.m106219a(str2, emphasisManager.m104185A(emphasisManager.prefs)).execute();
            ResponseBody responseBody2 = (ResponseBody) responseExecute2.m165518a();
            String strString2 = responseBody2 != null ? responseBody2.string() : null;
            if (responseExecute2.m165521e() && strString2 != null) {
                String strW1 = StringsKt.m158078w1(StringsKt.m158077v1(strString2, 1), 1);
                this.f111550n.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "emphasis/add"));
                Api.DefaultImpls.m106216a(this.f111550n.api, StringExtensionsKt.m108766e(this.f111551o), strW1, null, 4, null).execute();
                emphasisEntity = new EmphasisEntity(StringExtensionsKt.m108766e(this.f111551o), strW1);
                EmphasisRepository emphasisRepository3 = this.f111550n.emphasisRepository;
                this.f111548l = emphasisEntity;
                this.f111549m = 3;
                return emphasisRepository3.m101585f(emphasisEntity, this) == objF ? objF : emphasisEntity;
            }
            int iM165519b = responseExecute2.m165519b();
            if (iM165519b == 402) {
                str = "\nMorpher.ru: Введите свой оплаченный токен";
            } else if (iM165519b == 403) {
                str = "\nMorpher.ru: IP заблокирован";
            } else if (iM165519b != 500) {
                switch (iM165519b) {
                    case 496:
                        str = "\nMorpher.ru: Не найдено русских слов";
                        break;
                    case 497:
                        str = "\nMorpher.ru: Неверный формат токена";
                        break;
                    case 498:
                        str = "\nMorpher.ru: Данный token не найден";
                        break;
                    default:
                        str = "";
                        break;
                }
            } else {
                str = "\nMorpher.ru: Ошибка сервера";
            }
            if (!this.f111552p) {
                throw new EmphasisManager.EmphasisException(str);
            }
            return new EmphasisEntity("", this.f111551o + str);
        } catch (IOException e3) {
            if (this.f111552p) {
                e3.printStackTrace();
                return new EmphasisEntity(StringExtensionsKt.m108766e(this.f111551o), this.f111551o);
            }
            String message = e3.getMessage();
            if (message == null) {
                message = "Check internet connection";
            }
            throw new EmphasisManager.EmphasisException(message);
        }
    }
}
