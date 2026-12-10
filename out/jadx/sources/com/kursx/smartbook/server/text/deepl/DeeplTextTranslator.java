package com.kursx.smartbook.server.text.deepl;

import com.json.C12918ad;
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
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001BU\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b%\u0010&JJ\u0010,\u001a\u0004\u0018\u00010\u00152\b\u0010'\u001a\u0004\u0018\u00010\u00152\b\u0010(\u001a\u0004\u0018\u00010\u00152\u0006\u0010)\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010*\u001a\u0004\u0018\u00010\u00152\b\u0010+\u001a\u0004\u0018\u00010\u0015H\u0096@¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010.R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010.R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010/R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, m150671d2 = {"Lcom/kursx/smartbook/server/text/deepl/DeeplTextTranslator;", "Lcom/kursx/smartbook/server/AutomaticTextTranslator;", "Lcom/kursx/smartbook/server/text/deepl/DeeplApi;", "api", "freeApi", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/common/Analytics;", "analytics", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "textTranslationRepository", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "<init>", "(Lcom/kursx/smartbook/server/text/deepl/DeeplApi;Lcom/kursx/smartbook/server/text/deepl/DeeplApi;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/common/Analytics;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/database/repository/TextTranslationRepository;Lcom/kursx/smartbook/shared/LanguageStorage;)V", "", C12918ad.f95477p, "i", "(Ljava/lang/String;)Ljava/lang/String;", "j", "Lcom/kursx/smartbook/entities/TextTranslator;", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/entities/TextTranslator;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "Lretrofit2/HttpException;", "e", "Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "f", "(Lretrofit2/HttpException;)Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "token", "model", "text", "book", "context", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/text/deepl/DeeplApi;", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "l", "Lcom/kursx/smartbook/common/Analytics;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DeeplTextTranslator extends AutomaticTextTranslator {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final DeeplApi api;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final DeeplApi freeApi;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Analytics analytics;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeeplTextTranslator(DeeplApi api, DeeplApi freeApi, EncrDataImpl encrData, Analytics analytics, NetworkManager networkManager, Preferences prefs, PurchasesChecker purchasesChecker, TextTranslationRepository textTranslationRepository, LanguageStorage languageStorage) {
        super(networkManager, prefs, purchasesChecker, textTranslationRepository, languageStorage, encrData);
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(freeApi, "freeApi");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(textTranslationRepository, "textTranslationRepository");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        this.api = api;
        this.freeApi = freeApi;
        this.encrData = encrData;
        this.analytics = analytics;
    }

    /* JADX INFO: renamed from: i */
    private final String m106538i(String lang) {
        if (Intrinsics.m151739e(lang, "pt") || Intrinsics.m151739e(lang, "pt_br")) {
            lang = "pt-pt";
        }
        String upperCase = lang.toUpperCase(Locale.ROOT);
        Intrinsics.m151743i(upperCase, "toUpperCase(...)");
        return StringsKt.m157963J(StringsKt.m157963J(upperCase, "PT-PT", "PT", false, 4, null), "PT-BR", "PT", false, 4, null);
    }

    /* JADX INFO: renamed from: j */
    private final String m106539j(String lang) {
        if (Intrinsics.m151739e(lang, "pt")) {
            lang = "pt-pt";
        } else if (Intrinsics.m151739e(lang, "pt_br")) {
            lang = "pt-br";
        }
        String upperCase = lang.toUpperCase(Locale.ROOT);
        Intrinsics.m151743i(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: a */
    public boolean mo106149a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return ExtensionsKt.m106055b(TextTranslator.DeepL).mo106362a(direction);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // com.kursx.smartbook.server.AutomaticTextTranslator
    /* JADX INFO: renamed from: c */
    public Object mo106016c(String str, String str2, String str3, Direction direction, String str4, String str5, Continuation continuation) {
        DeeplTextTranslator$call$1 deeplTextTranslator$call$1;
        DeeplApi deeplApi;
        String text;
        if (continuation instanceof DeeplTextTranslator$call$1) {
            deeplTextTranslator$call$1 = (DeeplTextTranslator$call$1) continuation;
            int i3 = deeplTextTranslator$call$1.f115058n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                deeplTextTranslator$call$1.f115058n = i3 - Integer.MIN_VALUE;
            } else {
                deeplTextTranslator$call$1 = new DeeplTextTranslator$call$1(this, continuation);
            }
        } else {
            deeplTextTranslator$call$1 = new DeeplTextTranslator$call$1(this, continuation);
        }
        DeeplTextTranslator$call$1 deeplTextTranslator$call$2 = deeplTextTranslator$call$1;
        Object objM106535a = deeplTextTranslator$call$2.f115056l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = deeplTextTranslator$call$2.f115058n;
        if (i4 == 0) {
            ResultKt.m150695b(objM106535a);
            if (str == null) {
                this.encrData.m108250e(null);
                return null;
            }
            if (StringExtensionsKt.m108764c(str, ":fx")) {
                this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "https://api-free.deepl.com/v2/translate"));
                deeplApi = this.freeApi;
            } else {
                this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "https://api.deepl.com/v2/translate"));
                deeplApi = this.api;
            }
            DeeplApi deeplApi2 = deeplApi;
            Map mapO = MapsKt.m151210o(TuplesKt.m150704a("text", CollectionsKt.m151033e(str3)), TuplesKt.m150704a("source_lang", m106538i(direction.getFrom())), TuplesKt.m150704a("target_lang", m106539j(direction.getTo())));
            deeplTextTranslator$call$2.f115058n = 1;
            objM106535a = DeeplApi.DefaultImpls.m106535a(deeplApi2, "DeepL-Auth-Key " + str, null, mapO, deeplTextTranslator$call$2, 2, null);
            if (objM106535a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM106535a);
        }
        DeeplResponse.Translation translation = (DeeplResponse.Translation) CollectionsKt.m151152w0(((DeeplResponse) objM106535a).getTranslations());
        if (translation == null || (text = translation.getText()) == null) {
            return null;
        }
        return StringsKt.m158044o1(text).toString();
    }

    @Override // com.kursx.smartbook.server.AutomaticTextTranslator
    /* JADX INFO: renamed from: f */
    protected TextTranslationResponse mo106019f(HttpException e3) {
        Intrinsics.m151744j(e3, "e");
        if (e3.m165455a() == 403) {
            return new TextTranslationResponse("Invalid API key entered", TextTranslator.DeepL);
        }
        return null;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public TextTranslator type() {
        return TextTranslator.DeepL;
    }
}
