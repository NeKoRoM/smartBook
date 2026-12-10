package com.kursx.smartbook.server.p220ai.gpt;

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
import com.kursx.smartbook.server.p220ai.open.router.OpenRouterResponse;
import com.kursx.smartbook.server.text.TextTranslationResponse;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001f\u0010 JJ\u0010'\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010%\u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010!H\u0096@¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/gpt/ChatGptTextTranslator;", "Lcom/kursx/smartbook/server/AutomaticTextTranslator;", "Lcom/kursx/smartbook/server/ai/gpt/ChatGptApi;", "api", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/common/Analytics;", "analytics", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "textTranslationRepository", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "<init>", "(Lcom/kursx/smartbook/server/ai/gpt/ChatGptApi;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/common/Analytics;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/database/repository/TextTranslationRepository;Lcom/kursx/smartbook/shared/LanguageStorage;)V", "Lcom/kursx/smartbook/entities/TextTranslator;", "i", "()Lcom/kursx/smartbook/entities/TextTranslator;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "Lretrofit2/HttpException;", "e", "Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "f", "(Lretrofit2/HttpException;)Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "", "token", "model", "text", "book", "context", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/ai/gpt/ChatGptApi;", "j", "Lcom/kursx/smartbook/shared/EncrDataImpl;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/common/Analytics;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChatGptTextTranslator extends AutomaticTextTranslator {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ChatGptApi api;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Analytics analytics;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatGptTextTranslator(ChatGptApi api, EncrDataImpl encrData, Analytics analytics, NetworkManager networkManager, Preferences prefs, PurchasesChecker purchasesChecker, TextTranslationRepository textTranslationRepository, LanguageStorage languageStorage) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // com.kursx.smartbook.server.AutomaticTextTranslator
    /* JADX INFO: renamed from: c */
    public Object mo106016c(String str, String str2, String str3, Direction direction, String str4, String str5, Continuation continuation) {
        ChatGptTextTranslator$call$1 chatGptTextTranslator$call$1;
        OpenRouterResponse.Choice choice;
        OpenRouterResponse.Choice.Message message;
        String content;
        if (continuation instanceof ChatGptTextTranslator$call$1) {
            chatGptTextTranslator$call$1 = (ChatGptTextTranslator$call$1) continuation;
            int i3 = chatGptTextTranslator$call$1.f114712n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                chatGptTextTranslator$call$1.f114712n = i3 - Integer.MIN_VALUE;
            } else {
                chatGptTextTranslator$call$1 = new ChatGptTextTranslator$call$1(this, continuation);
            }
        } else {
            chatGptTextTranslator$call$1 = new ChatGptTextTranslator$call$1(this, continuation);
        }
        Object objM106185a = chatGptTextTranslator$call$1.f114710l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = chatGptTextTranslator$call$1.f114712n;
        if (i4 == 0) {
            ResultKt.m150695b(objM106185a);
            if (str == null || str2 == null) {
                this.encrData.m108250e(null);
                return null;
            }
            this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "https://api.openai.com/v1/chat/completions"));
            Map mapO = MapsKt.m151210o(TuplesKt.m150704a("model", str2), TuplesKt.m150704a("temperature", Boxing.m151437e(0)), TuplesKt.m150704a("messages", new Map[]{MapsKt.m151210o(TuplesKt.m150704a("role", "system"), TuplesKt.m150704a("content", m106020g(direction))), MapsKt.m151210o(TuplesKt.m150704a("role", "user"), TuplesKt.m150704a("content", str3))}));
            chatGptTextTranslator$call$1.f114712n = 1;
            objM106185a = ChatGptApi.DefaultImpls.m106185a(this.api, "Bearer " + str, null, mapO, chatGptTextTranslator$call$1, 2, null);
            if (objM106185a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM106185a);
        }
        List choices = ((OpenRouterResponse) objM106185a).getChoices();
        if (choices == null || (choice = (OpenRouterResponse.Choice) CollectionsKt.m151152w0(choices)) == null || (message = choice.getMessage()) == null || (content = message.getContent()) == null) {
            return null;
        }
        return StringsKt.m158044o1(content).toString();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:137:0x021e  */
    /* JADX WARN: Code duplicated, block: B:36:0x007c  */
    @Override // com.kursx.smartbook.server.AutomaticTextTranslator
    /* JADX INFO: renamed from: f */
    protected TextTranslationResponse mo106019f(HttpException e3) {
        ResponseBody responseBodyM165520d;
        String strString;
        JsonElement jsonElementM87131o;
        JsonObject jsonObjectM87124e;
        ResponseBody responseBodyM165520d2;
        String strString2;
        JsonElement jsonElementM87131o2;
        JsonObject jsonObjectM87124e2;
        ResponseBody responseBodyM165520d3;
        String strString3;
        JsonElement jsonElementM87131o3;
        JsonObject jsonObjectM87124e3;
        ResponseBody responseBodyM165520d4;
        String strString4;
        String strMo87119h;
        Response responseM165457d;
        ResponseBody responseBodyM165520d5;
        String strString5;
        JsonElement jsonElementM87131o4;
        JsonObject jsonObjectM87124e4;
        Intrinsics.m151744j(e3, "e");
        int iM165455a = e3.m165455a();
        if (iM165455a == 400) {
            Response responseM165457d2 = e3.m165457d();
            if (responseM165457d2 == null || (responseBodyM165520d = responseM165457d2.m165520d()) == null || (strString = responseBodyM165520d.string()) == null || (jsonElementM87131o = ((JsonObject) new Gson().m87082m(strString, JsonObject.class)).m87131o("error")) == null || (jsonObjectM87124e = jsonElementM87131o.m87124e()) == null) {
                return null;
            }
            JsonElement jsonElementM87131o5 = jsonObjectM87124e.m87131o("type");
            if (!Intrinsics.m151739e(jsonElementM87131o5 != null ? jsonElementM87131o5.mo87119h() : null, "invalid_request_error") || jsonObjectM87124e.m87131o("code") != null) {
                jsonObjectM87124e = null;
            }
            if (jsonObjectM87124e == null) {
                return null;
            }
            JsonElement jsonElementM87131o6 = jsonObjectM87124e.m87131o(PglCryptUtils.KEY_MESSAGE);
            String strMo87119h2 = jsonElementM87131o6 != null ? jsonElementM87131o6.mo87119h() : null;
            if (strMo87119h2 != null) {
                return new TextTranslationResponse(strMo87119h2, getTranslator());
            }
            return null;
        }
        if (iM165455a == 401) {
            Response responseM165457d3 = e3.m165457d();
            if (responseM165457d3 == null || (responseBodyM165520d2 = responseM165457d3.m165520d()) == null || (strString2 = responseBodyM165520d2.string()) == null || (jsonElementM87131o2 = ((JsonObject) new Gson().m87082m(strString2, JsonObject.class)).m87131o("error")) == null || (jsonObjectM87124e2 = jsonElementM87131o2.m87124e()) == null) {
                return null;
            }
            JsonElement jsonElementM87131o7 = jsonObjectM87124e2.m87131o("type");
            if (Intrinsics.m151739e(jsonElementM87131o7 != null ? jsonElementM87131o7.mo87119h() : null, "invalid_request_error")) {
                JsonElement jsonElementM87131o8 = jsonObjectM87124e2.m87131o("code");
                if (!Intrinsics.m151739e(jsonElementM87131o8 != null ? jsonElementM87131o8.mo87119h() : null, "invalid_api_key")) {
                    jsonObjectM87124e2 = null;
                }
            } else {
                jsonObjectM87124e2 = null;
            }
            if (jsonObjectM87124e2 == null) {
                return null;
            }
            JsonElement jsonElementM87131o9 = jsonObjectM87124e2.m87131o(PglCryptUtils.KEY_MESSAGE);
            String strMo87119h3 = jsonElementM87131o9 != null ? jsonElementM87131o9.mo87119h() : null;
            if (strMo87119h3 != null) {
                return new TextTranslationResponse(strMo87119h3, getTranslator());
            }
            return null;
        }
        if (iM165455a == 403) {
            Response responseM165457d4 = e3.m165457d();
            if (responseM165457d4 == null || (responseBodyM165520d3 = responseM165457d4.m165520d()) == null || (strString3 = responseBodyM165520d3.string()) == null || (jsonElementM87131o3 = ((JsonObject) new Gson().m87082m(strString3, JsonObject.class)).m87131o("error")) == null || (jsonObjectM87124e3 = jsonElementM87131o3.m87124e()) == null) {
                return null;
            }
            JsonElement jsonElementM87131o10 = jsonObjectM87124e3.m87131o("type");
            if (Intrinsics.m151739e(jsonElementM87131o10 != null ? jsonElementM87131o10.mo87119h() : null, "request_forbidden")) {
                JsonElement jsonElementM87131o11 = jsonObjectM87124e3.m87131o("code");
                if (!Intrinsics.m151739e(jsonElementM87131o11 != null ? jsonElementM87131o11.mo87119h() : null, "unsupported_country_region_territory")) {
                    jsonObjectM87124e3 = null;
                }
            } else {
                jsonObjectM87124e3 = null;
            }
            if (jsonObjectM87124e3 == null) {
                return null;
            }
            JsonElement jsonElementM87131o12 = jsonObjectM87124e3.m87131o(PglCryptUtils.KEY_MESSAGE);
            String strMo87119h4 = jsonElementM87131o12 != null ? jsonElementM87131o12.mo87119h() : null;
            if (strMo87119h4 != null) {
                return new TextTranslationResponse(strMo87119h4, getTranslator());
            }
            return null;
        }
        if (iM165455a != 404) {
            if (iM165455a != 429 || (responseM165457d = e3.m165457d()) == null || (responseBodyM165520d5 = responseM165457d.m165520d()) == null || (strString5 = responseBodyM165520d5.string()) == null || (jsonElementM87131o4 = ((JsonObject) new Gson().m87082m(strString5, JsonObject.class)).m87131o("error")) == null || (jsonObjectM87124e4 = jsonElementM87131o4.m87124e()) == null) {
                return null;
            }
            JsonElement jsonElementM87131o13 = jsonObjectM87124e4.m87131o("type");
            if (Intrinsics.m151739e(jsonElementM87131o13 != null ? jsonElementM87131o13.mo87119h() : null, "insufficient_quota")) {
                JsonElement jsonElementM87131o14 = jsonObjectM87124e4.m87131o("code");
                if (!Intrinsics.m151739e(jsonElementM87131o14 != null ? jsonElementM87131o14.mo87119h() : null, "insufficient_quota")) {
                    jsonObjectM87124e4 = null;
                }
            } else {
                jsonObjectM87124e4 = null;
            }
            if (jsonObjectM87124e4 == null) {
                return null;
            }
            JsonElement jsonElementM87131o15 = jsonObjectM87124e4.m87131o(PglCryptUtils.KEY_MESSAGE);
            String strMo87119h5 = jsonElementM87131o15 != null ? jsonElementM87131o15.mo87119h() : null;
            if (strMo87119h5 != null) {
                return new TextTranslationResponse(strMo87119h5, getTranslator());
            }
            return null;
        }
        Response responseM165457d5 = e3.m165457d();
        if (responseM165457d5 == null || (responseBodyM165520d4 = responseM165457d5.m165520d()) == null || (strString4 = responseBodyM165520d4.string()) == null) {
            return null;
        }
        JsonObject jsonObject = (JsonObject) new Gson().m87082m(strString4, JsonObject.class);
        JsonElement jsonElementM87131o16 = jsonObject.m87131o("type");
        if (Intrinsics.m151739e(jsonElementM87131o16 != null ? jsonElementM87131o16.mo87119h() : null, "invalid_request_error")) {
            JsonElement jsonElementM87131o17 = jsonObject.m87131o("code");
            if (Intrinsics.m151739e(jsonElementM87131o17 != null ? jsonElementM87131o17.mo87119h() : null, "model_not_found")) {
                JsonElement jsonElementM87131o18 = jsonObject.m87131o(PglCryptUtils.KEY_MESSAGE);
                if ((jsonElementM87131o18 != null ? jsonElementM87131o18.mo87119h() : null) != null) {
                    JsonElement jsonElementM87131o19 = jsonObject.m87131o(PglCryptUtils.KEY_MESSAGE);
                    Intrinsics.m151741g(jsonElementM87131o19);
                    return new TextTranslationResponse(jsonElementM87131o19.mo87119h() + "\nMake sure you have added a payment method here:\nhttps://platform.openai.com/settings/organization/billing/overview", getTranslator());
                }
            }
        }
        JsonElement jsonElementM87131o20 = jsonObject.m87131o("type");
        if (!Intrinsics.m151739e(jsonElementM87131o20 != null ? jsonElementM87131o20.mo87119h() : null, "invalid_request_error")) {
            return null;
        }
        JsonElement jsonElementM87131o21 = jsonObject.m87131o(PglCryptUtils.KEY_MESSAGE);
        if (!KotlinExtensionsKt.m108754i((jsonElementM87131o21 == null || (strMo87119h = jsonElementM87131o21.mo87119h()) == null) ? null : Boolean.valueOf(StringsKt.m157971R(strMo87119h, "You have insufficient permissions for this operation.", false, 2, null)))) {
            return null;
        }
        JsonElement jsonElementM87131o22 = jsonObject.m87131o(PglCryptUtils.KEY_MESSAGE);
        Intrinsics.m151741g(jsonElementM87131o22);
        String strMo87119h6 = jsonElementM87131o22.mo87119h();
        Intrinsics.m151741g(strMo87119h6);
        return new TextTranslationResponse(strMo87119h6, getTranslator());
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public TextTranslator getTranslator() {
        return TextTranslator.ChatGpt;
    }
}
