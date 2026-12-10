package com.kursx.smartbook.server.p220ai.claude;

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
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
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
import kotlin.text.StringsKt;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001f\u0010 JJ\u0010'\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010%\u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010!H\u0096@¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/claude/ClaudeTextTranslator;", "Lcom/kursx/smartbook/server/AutomaticTextTranslator;", "Lcom/kursx/smartbook/server/ai/claude/ClaudeApi;", "api", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/common/Analytics;", "analytics", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "textTranslationRepository", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "<init>", "(Lcom/kursx/smartbook/server/ai/claude/ClaudeApi;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/common/Analytics;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/database/repository/TextTranslationRepository;Lcom/kursx/smartbook/shared/LanguageStorage;)V", "Lcom/kursx/smartbook/entities/TextTranslator;", "i", "()Lcom/kursx/smartbook/entities/TextTranslator;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "Lretrofit2/HttpException;", "e", "Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "f", "(Lretrofit2/HttpException;)Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "", "token", "model", "text", "book", "context", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/ai/claude/ClaudeApi;", "j", "Lcom/kursx/smartbook/shared/EncrDataImpl;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/common/Analytics;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ClaudeTextTranslator extends AutomaticTextTranslator {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ClaudeApi api;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Analytics analytics;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClaudeTextTranslator(ClaudeApi api, EncrDataImpl encrData, Analytics analytics, NetworkManager networkManager, Preferences prefs, PurchasesChecker purchasesChecker, TextTranslationRepository textTranslationRepository, LanguageStorage languageStorage) {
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
        return ExtensionsKt.m106055b(type()).mo106362a(direction);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // com.kursx.smartbook.server.AutomaticTextTranslator
    /* JADX INFO: renamed from: c */
    public Object mo106016c(String str, String str2, String str3, Direction direction, String str4, String str5, Continuation continuation) {
        ClaudeTextTranslator$call$1 claudeTextTranslator$call$1;
        String text;
        if (continuation instanceof ClaudeTextTranslator$call$1) {
            claudeTextTranslator$call$1 = (ClaudeTextTranslator$call$1) continuation;
            int i3 = claudeTextTranslator$call$1.f114698n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                claudeTextTranslator$call$1.f114698n = i3 - Integer.MIN_VALUE;
            } else {
                claudeTextTranslator$call$1 = new ClaudeTextTranslator$call$1(this, continuation);
            }
        } else {
            claudeTextTranslator$call$1 = new ClaudeTextTranslator$call$1(this, continuation);
        }
        ClaudeTextTranslator$call$1 claudeTextTranslator$call$2 = claudeTextTranslator$call$1;
        Object objM106178a = claudeTextTranslator$call$2.f114696l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = claudeTextTranslator$call$2.f114698n;
        if (i4 == 0) {
            ResultKt.m150695b(objM106178a);
            if (str == null || str2 == null) {
                this.encrData.m108250e(null);
                return null;
            }
            this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "https://api.anthropic.com/v1/messages"));
            ClaudeApi claudeApi = this.api;
            Map mapO = MapsKt.m151210o(TuplesKt.m150704a("max_tokens", Boxing.m151437e(4096)), TuplesKt.m150704a("system", m106020g(direction)), TuplesKt.m150704a("model", str2), TuplesKt.m150704a("messages", new Map[]{MapsKt.m151210o(TuplesKt.m150704a("role", "user"), TuplesKt.m150704a("content", str3))}), TuplesKt.m150704a("temperature", Boxing.m151437e(0)));
            claudeTextTranslator$call$2.f114698n = 1;
            objM106178a = ClaudeApi.DefaultImpls.m106178a(claudeApi, str, null, null, mapO, claudeTextTranslator$call$2, 6, null);
            if (objM106178a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM106178a);
        }
        ClaudeResponse.Content content = (ClaudeResponse.Content) CollectionsKt.m151152w0(((ClaudeResponse) objM106178a).getContent());
        if (content == null || (text = content.getText()) == null) {
            return null;
        }
        return StringsKt.m158044o1(text).toString();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    @Override // com.kursx.smartbook.server.AutomaticTextTranslator
    /* JADX INFO: renamed from: f */
    protected TextTranslationResponse mo106019f(HttpException e3) {
        ResponseBody responseBodyM165520d;
        String strString;
        JsonElement jsonElementM87131o;
        JsonObject jsonObjectM87124e;
        JsonElement jsonElementM87131o2;
        String strMo87119h;
        JsonObject jsonObjectM87124e2;
        JsonElement jsonElementM87131o3;
        Response responseM165457d;
        ResponseBody responseBodyM165520d2;
        String strString2;
        Boolean boolValueOf;
        JsonObject jsonObjectM87124e3;
        boolean z2;
        Intrinsics.m151744j(e3, "e");
        int iM165455a = e3.m165455a();
        if (iM165455a == 400) {
            Response responseM165457d2 = e3.m165457d();
            if (responseM165457d2 == null || (responseBodyM165520d = responseM165457d2.m165520d()) == null || (strString = responseBodyM165520d.string()) == null) {
                return null;
            }
            JsonObject jsonObject = (JsonObject) new Gson().m87082m(strString, JsonObject.class);
            JsonElement jsonElementM87131o4 = jsonObject.m87131o("type");
            if (!Intrinsics.m151739e(jsonElementM87131o4 != null ? jsonElementM87131o4.mo87119h() : null, "error")) {
                return null;
            }
            JsonElement jsonElementM87131o5 = jsonObject.m87131o("error");
            if (!Intrinsics.m151739e((jsonElementM87131o5 == null || (jsonObjectM87124e2 = jsonElementM87131o5.m87124e()) == null || (jsonElementM87131o3 = jsonObjectM87124e2.m87131o("type")) == null) ? null : jsonElementM87131o3.mo87119h(), "invalid_request_error") || (jsonElementM87131o = jsonObject.m87131o("error")) == null || (jsonObjectM87124e = jsonElementM87131o.m87124e()) == null || (jsonElementM87131o2 = jsonObjectM87124e.m87131o(PglCryptUtils.KEY_MESSAGE)) == null || (strMo87119h = jsonElementM87131o2.mo87119h()) == null) {
                return null;
            }
            return new TextTranslationResponse(strMo87119h, type());
        }
        if (iM165455a != 401 || (responseM165457d = e3.m165457d()) == null || (responseBodyM165520d2 = responseM165457d.m165520d()) == null || (strString2 = responseBodyM165520d2.string()) == null) {
            return null;
        }
        JsonObject jsonObject2 = (JsonObject) new Gson().m87082m(strString2, JsonObject.class);
        JsonElement jsonElementM87131o6 = jsonObject2.m87131o("type");
        if (!Intrinsics.m151739e(jsonElementM87131o6 != null ? jsonElementM87131o6.mo87119h() : null, "error")) {
            return null;
        }
        JsonElement jsonElementM87131o7 = jsonObject2.m87131o("error");
        if (jsonElementM87131o7 == null || (jsonObjectM87124e3 = jsonElementM87131o7.m87124e()) == null) {
            boolValueOf = null;
        } else {
            JsonElement jsonElementM87131o8 = jsonObjectM87124e3.m87131o("type");
            if (Intrinsics.m151739e(jsonElementM87131o8 != null ? jsonElementM87131o8.mo87119h() : null, "authentication_error")) {
                JsonElement jsonElementM87131o9 = jsonObjectM87124e3.m87131o(PglCryptUtils.KEY_MESSAGE);
                if (Intrinsics.m151739e(jsonElementM87131o9 != null ? jsonElementM87131o9.mo87119h() : null, "invalid x-api-key")) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            boolValueOf = Boolean.valueOf(z2);
        }
        if (KotlinExtensionsKt.m108754i(boolValueOf)) {
            return new TextTranslationResponse("Invalid API key entered", type());
        }
        return null;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public TextTranslator type() {
        return TextTranslator.Claude;
    }
}
