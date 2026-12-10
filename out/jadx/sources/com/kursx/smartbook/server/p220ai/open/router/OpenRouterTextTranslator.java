package com.kursx.smartbook.server.p220ai.open.router;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.AutomaticTextTranslator;
import com.kursx.smartbook.server.ExtensionsKt;
import com.kursx.smartbook.server.text.TextTranslationResponse;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001f\u0010 JJ\u0010'\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010%\u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010!H\u0096@¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/open/router/OpenRouterTextTranslator;", "Lcom/kursx/smartbook/server/AutomaticTextTranslator;", "Lcom/kursx/smartbook/server/ai/open/router/OpenRouterApi;", "api", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/common/Analytics;", "analytics", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "textTranslationRepository", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "<init>", "(Lcom/kursx/smartbook/server/ai/open/router/OpenRouterApi;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/common/Analytics;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/database/repository/TextTranslationRepository;Lcom/kursx/smartbook/shared/LanguageStorage;)V", "Lcom/kursx/smartbook/entities/TextTranslator;", "i", "()Lcom/kursx/smartbook/entities/TextTranslator;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "Lretrofit2/HttpException;", "e", "Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "f", "(Lretrofit2/HttpException;)Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "", "token", "model", "text", "book", "context", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/ai/open/router/OpenRouterApi;", "j", "Lcom/kursx/smartbook/shared/EncrDataImpl;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/common/Analytics;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OpenRouterTextTranslator extends AutomaticTextTranslator {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final OpenRouterApi api;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Analytics analytics;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenRouterTextTranslator(OpenRouterApi api, EncrDataImpl encrData, Analytics analytics, NetworkManager networkManager, Preferences prefs, PurchasesChecker purchasesChecker, TextTranslationRepository textTranslationRepository, LanguageStorage languageStorage) {
        super(networkManager, prefs, purchasesChecker, textTranslationRepository, languageStorage, encrData);
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(textTranslationRepository, "textTranslationRepository");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        this.api = api;
        this.encrData = encrData;
        this.analytics = analytics;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: a */
    public boolean mo106149a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return ExtensionsKt.m106055b(getTranslator()).mo106362a(direction);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    @Override // com.kursx.smartbook.server.AutomaticTextTranslator
    /* JADX INFO: renamed from: c */
    public Object mo106016c(String str, String str2, String str3, Direction direction, String str4, String str5, Continuation continuation) {
        OpenRouterTextTranslator$call$1 openRouterTextTranslator$call$1;
        OpenRouterResponse.Choice choice;
        OpenRouterResponse.Choice.Message message;
        String content;
        if (continuation instanceof OpenRouterTextTranslator$call$1) {
            openRouterTextTranslator$call$1 = (OpenRouterTextTranslator$call$1) continuation;
            int i3 = openRouterTextTranslator$call$1.f114726n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                openRouterTextTranslator$call$1.f114726n = i3 - Integer.MIN_VALUE;
            } else {
                openRouterTextTranslator$call$1 = new OpenRouterTextTranslator$call$1(this, continuation);
            }
        } else {
            openRouterTextTranslator$call$1 = new OpenRouterTextTranslator$call$1(this, continuation);
        }
        OpenRouterTextTranslator$call$1 openRouterTextTranslator$call$2 = openRouterTextTranslator$call$1;
        Object objM106190a = openRouterTextTranslator$call$2.f114724l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = openRouterTextTranslator$call$2.f114726n;
        if (i4 == 0) {
            ResultKt.m150695b(objM106190a);
            if (str == null || str2 == null) {
                this.encrData.m108250e(null);
                return null;
            }
            this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "https://openrouter.ai/api/v1/chat/completions"));
            Map mapO = MapsKt.m151210o(TuplesKt.m150704a("model", str2), TuplesKt.m150704a("temperature", Boxing.m151437e(0)), TuplesKt.m150704a("messages", new Map[]{MapsKt.m151210o(TuplesKt.m150704a("role", "system"), TuplesKt.m150704a("content", m106020g(direction))), MapsKt.m151210o(TuplesKt.m150704a("role", "user"), TuplesKt.m150704a("content", str3))}));
            openRouterTextTranslator$call$2.f114726n = 1;
            objM106190a = OpenRouterApi.DefaultImpls.m106190a(this.api, "Bearer " + str, null, null, null, mapO, openRouterTextTranslator$call$2, 14, null);
            if (objM106190a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM106190a);
        }
        List choices = ((OpenRouterResponse) objM106190a).getChoices();
        if (choices == null || (choice = (OpenRouterResponse.Choice) CollectionsKt.m151152w0(choices)) == null || (message = choice.getMessage()) == null || (content = message.getContent()) == null) {
            return null;
        }
        return StringsKt.m158044o1(content).toString();
    }

    @Override // com.kursx.smartbook.server.AutomaticTextTranslator
    /* JADX INFO: renamed from: f */
    protected TextTranslationResponse mo106019f(HttpException e3) {
        ResponseBody responseBodyM165520d;
        String strString;
        JsonElement jsonElementM87131o;
        JsonObject jsonObjectM87124e;
        Intrinsics.m151744j(e3, "e");
        int iM165455a = e3.m165455a();
        if (iM165455a != 404 && iM165455a != 429) {
            switch (iM165455a) {
                case CommonGatewayClient.CODE_400 /* 400 */:
                case 401:
                case 402:
                    break;
                default:
                    return null;
            }
        }
        Response responseM165457d = e3.m165457d();
        if (responseM165457d == null || (responseBodyM165520d = responseM165457d.m165520d()) == null || (strString = responseBodyM165520d.string()) == null || (jsonElementM87131o = ((JsonObject) new Gson().m87082m(strString, JsonObject.class)).m87131o("error")) == null || (jsonObjectM87124e = jsonElementM87131o.m87124e()) == null) {
            return null;
        }
        JsonElement jsonElementM87131o2 = jsonObjectM87124e.m87131o(PglCryptUtils.KEY_MESSAGE);
        String strMo87119h = jsonElementM87131o2 != null ? jsonElementM87131o2.mo87119h() : null;
        if (strMo87119h != null) {
            return new TextTranslationResponse(strMo87119h, getTranslator());
        }
        return null;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public TextTranslator getTranslator() {
        return TextTranslator.OpenRouter;
    }
}
