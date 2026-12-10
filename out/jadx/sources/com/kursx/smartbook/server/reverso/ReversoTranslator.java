package com.kursx.smartbook.server.reverso;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.json.C13832nb;
import com.json.C14330zk;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.ExtensionsKt;
import com.kursx.smartbook.server.Headers;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.ServerImplKt;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.TranslationUseCase;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.server.exception.CheckInternetConnection;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import com.kursx.smartbook.server.exception.NotSubscribedException;
import com.kursx.smartbook.server.exception.ReversoStatusException;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.server.exception.TranslationException;
import com.kursx.smartbook.shared.ASCIISecrets;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.internal.HashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 M2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001NBc\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J6\u0010+\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010\u001b2\b\u0010*\u001a\u0004\u0018\u00010\u001bH\u0096@¢\u0006\u0004\b+\u0010,J6\u0010-\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010\u001b2\b\u0010*\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0004\b-\u0010,R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010.R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010/R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\"\u0010L\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006O"}, m150671d2 = {"Lcom/kursx/smartbook/server/reverso/ReversoTranslator;", "Lcom/kursx/smartbook/server/TranslationUseCase;", "Lcom/kursx/smartbook/server/reverso/ReversoResponse;", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "translatorApiProvider", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "translationRepository", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;", "notTranslatableRepository", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/server/api/TranslatorApiProvider;Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/prefs/Preferences;)V", "", "text", "Lorg/jsoup/nodes/Document;", "doc", "o", "(Ljava/lang/String;Lorg/jsoup/nodes/Document;)Lcom/kursx/smartbook/server/reverso/ReversoResponse;", "Lcom/kursx/smartbook/entities/WordTranslator;", "v", "()Lcom/kursx/smartbook/entities/WordTranslator;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "book", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "c", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/server/Server;", "e", "Lcom/kursx/smartbook/shared/LanguageStorage;", "f", "Lcom/kursx/smartbook/shared/NetworkManager;", "g", "Lcom/kursx/smartbook/shared/StringResource;", "h", "Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;", "i", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "j", "Lcom/kursx/smartbook/shared/EncrDataImpl;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/prefs/Preferences;", "Lokhttp3/OkHttpClient;", "l", "Lokhttp3/OkHttpClient;", "client", "m", "Z", "getCatchStatusException", "()Z", "t", "(Z)V", "catchStatusException", C13832nb.f102296q, "Companion", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ReversoTranslator implements TranslationUseCase<ReversoResponse> {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o */
    private static boolean f114924o;

    /* JADX INFO: renamed from: p */
    private static final HashMap f114925p;

    /* JADX INFO: renamed from: q */
    private static final Gson f114926q;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TranslatorApiProvider translatorApiProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final OfflineTranslationRepository translationRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final LanguageStorage languageStorage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final NotTranslatableRepository notTranslatableRepository;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final OkHttpClient client;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean catchStatusException;

    @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fRk\u0010\u0012\u001aV\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0010j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u00110\u0010j*\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0010j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0011`\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/server/reverso/ReversoTranslator$Companion;", "", "<init>", "()V", "", "from", "to", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "a", "(Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/shared/LanguageStorage;)Ljava/lang/String;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "text", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Lcom/kursx/smartbook/shared/LanguageStorage;)Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "languages", "Ljava/util/HashMap;", "c", "()Ljava/util/HashMap;", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/google/gson/Gson;", "", "notSubscribedExceptionShown", "Z", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final String m106494a(String from, String to, LanguageStorage languageStorage) {
            HashMap map = (HashMap) m106496c().get(languageStorage.m108345j());
            if (map == null) {
                map = (HashMap) MapsKt.m151207l(m106496c(), "en");
            }
            String str = (String) MapsKt.m151207l(map, from);
            String str2 = (String) MapsKt.m151207l(map, to);
            return StringExtensionsKt.m108765d(map.get("translation") + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + str + "-" + str2);
        }

        /* JADX INFO: renamed from: b */
        public final Gson m106495b() {
            return ReversoTranslator.f114926q;
        }

        /* JADX INFO: renamed from: c */
        public final HashMap m106496c() {
            return ReversoTranslator.f114925p;
        }

        /* JADX INFO: renamed from: d */
        public final String m106497d(Direction direction, String text, LanguageStorage languageStorage) throws UnsupportedEncodingException {
            Intrinsics.m151744j(direction, "direction");
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(languageStorage, "languageStorage");
            return "https://context.reverso.net/" + m106494a(direction.getFrom(), direction.getTo(), languageStorage) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + URLEncoder.encode(text, C16907C.UTF8_NAME);
        }
    }

    static {
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        StringSerializer stringSerializer = StringSerializer.f182747a;
        f114925p = (HashMap) companion.mo159885d(new HashMapSerializer(stringSerializer, new HashMapSerializer(stringSerializer, stringSerializer)), "{\"en\":{\"ar\":\"arabic\",\"nl\":\"dutch\",\"de\":\"german\",\"pl\":\"polish\",\"en\":\"english\",\"es\":\"spanish\",\"pt\":\"portuguese\",\"ro\":\"romanian\",\"fr\":\"french\",\"ru\":\"russian\",\"iw\":\"hebrew\",\"sv\":\"swedish\",\"it\":\"italian\",\"tr\":\"turkish\",\"ja\":\"japanese\",\"uk\":\"ukrainian\",\"ko\":\"korean\",\"zh\":\"chinese\",\"hu\":\"hungarian\",\"cs\":\"czech\",\"da\":\"danish\",\"fa\":\"persian\",\"el\":\"greek\",\"sl\":\"slovenian\",\"hi\":\"hindi\",\"th\":\"thai\",\"translation\":\"translation\"},\"de\":{\"ar\":\"arabisch\",\"en\":\"englisch\",\"es\":\"spanisch\",\"fr\":\"französisch\",\"iw\":\"hebräisch\",\"it\":\"italienisch\",\"ja\":\"japanisch\",\"nl\":\"niederländisch\",\"pl\":\"polnisch\",\"pt\":\"portugiesisch\",\"ro\":\"rumänisch\",\"ru\":\"russisch\",\"sv\":\"schwedisch\",\"tr\":\"türkisch\",\"de\":\"deutsch\",\"ko\":\"koreanisch\",\"uk\":\"ukrainisch\",\"zh\":\"chinesisch\",\"hu\":\"ungarisch\",\"cs\":\"tschechisch\",\"da\":\"dänisch\",\"fa\":\"persisch\",\"el\":\"griechisch\",\"sl\":\"slowakisch\",\"hi\":\"hindi\",\"th\":\"thai\",\"translation\":\"übersetzung\"},\"pl\":{\"de\":\"niemiecki\",\"en\":\"angielski\",\"es\":\"hiszpański\",\"fr\":\"francuski\",\"it\":\"włoski\",\"pl\":\"polski\",\"ar\":\"arabski\",\"iw\":\"hebrajski\",\"ja\":\"japoński\",\"ko\":\"koreański\",\"nl\":\"holenderski\",\"pt\":\"portugalski\",\"ro\":\"rumuński\",\"ru\":\"rosyjski\",\"sv\":\"szwedzki\",\"tr\":\"turecki\",\"uk\":\"ukraiński\",\"zh\":\"chiński\",\"hu\":\"węgierski\",\"cs\":\"czeski\",\"da\":\"duński\",\"fa\":\"perski\",\"el\":\"grecki\",\"sl\":\"słowacki\",\"hi\":\"hindi\",\"th\":\"tajski\",\"translation\":\"tłumaczenie\"},\"es\":{\"ar\":\"árabe\",\"de\":\"alemán\",\"en\":\"inglés\",\"fr\":\"francés\",\"iw\":\"hebreo\",\"it\":\"italiano\",\"ja\":\"japonés\",\"nl\":\"neerlandés\",\"pl\":\"polaco\",\"pt\":\"portugués\",\"ro\":\"rumano\",\"ru\":\"ruso\",\"sv\":\"sueco\",\"tr\":\"turco\",\"uk\":\"ucraniano\",\"zh\":\"chino\",\"es\":\"español\",\"ko\":\"coreano\",\"hu\":\"húngaro\",\"cs\":\"checo\",\"da\":\"danés\",\"fa\":\"farsi\",\"el\":\"griego\",\"sl\":\"eslovaco\",\"hi\":\"hindi\",\"th\":\"tailandés\",\"translation\":\"traduccion\"},\"pt\":{\"ar\":\"árabe\",\"de\":\"alemão\",\"en\":\"inglês\",\"es\":\"espanhol\",\"fr\":\"francês\",\"iw\":\"hebraico\",\"it\":\"italiano\",\"ja\":\"japonês\",\"nl\":\"neerlandês\",\"ru\":\"russo\",\"tr\":\"turco\",\"pt\":\"português\",\"ko\":\"coreano\",\"pl\":\"polonês\",\"ro\":\"romeno\",\"sv\":\"sueco\",\"uk\":\"ucraniano\",\"zh\":\"chinês\",\"hu\":\"húngaro\",\"cs\":\"checo\",\"da\":\"dinamarquês\",\"fa\":\"farsi\",\"el\":\"grego\",\"sl\":\"eslovaco\",\"hi\":\"hindi\",\"th\":\"tailandês\",\"translation\":\"traducao\"},\"fr\":{\"ar\":\"arabe\",\"de\":\"allemand\",\"en\":\"anglais\",\"es\":\"espagnol\",\"iw\":\"hébreu\",\"it\":\"italien\",\"ja\":\"japonais\",\"nl\":\"néerlandais\",\"pl\":\"polonais\",\"pt\":\"portugais\",\"ro\":\"roumain\",\"ru\":\"russe\",\"sv\":\"suédois\",\"tr\":\"turc\",\"uk\":\"ukrainien\",\"zh\":\"chinois\",\"fr\":\"français\",\"ko\":\"coréen\",\"hu\":\"hongrois\",\"cs\":\"tchèque\",\"da\":\"danois\",\"fa\":\"persan\",\"el\":\"grec\",\"sl\":\"slovaque\",\"hi\":\"hindi\",\"th\":\"thaï\",\"translation\":\"traduction\"},\"ru\":{\"ar\":\"арабский\",\"de\":\"немецкий\",\"en\":\"английский\",\"es\":\"испанский\",\"fr\":\"французский\",\"iw\":\"иврит\",\"it\":\"итальянский\",\"ja\":\"японский\",\"nl\":\"голландский\",\"pt\":\"португальский\",\"tr\":\"турецкий\",\"uk\":\"украинский\",\"ru\":\"русский\",\"ko\":\"корейский\",\"pl\":\"польский\",\"ro\":\"румынский\",\"sv\":\"шведский\",\"zh\":\"китайский\",\"hu\":\"венгерский\",\"cs\":\"чешский\",\"da\":\"датский\",\"fa\":\"фарси\",\"el\":\"греческий\",\"sl\":\"словацкий\",\"hi\":\"хинди\",\"th\":\"тайский\",\"translation\":\"перевод\"},\"iw\":{\"ar\":\"ערבית\",\"de\":\"גרמנית\",\"en\":\"אנגלית\",\"es\":\"ספרדית\",\"fr\":\"צרפתית\",\"it\":\"איטלקית\",\"nl\":\"הולנדית\",\"pt\":\"פורטוגזית\",\"ru\":\"רוסית\",\"iw\":\"עברית\",\"ja\":\"יפנית\",\"ko\":\"קוריאנית\",\"pl\":\"פולנית\",\"ro\":\"רומנית\",\"sv\":\"שוודית\",\"tr\":\"טורקית\",\"uk\":\"אוקראינית\",\"zh\":\"סינית\",\"hu\":\"הונגרית\",\"cs\":\"צ\\\\'כית\",\"da\":\"דנית\",\"fa\":\"פרסית\",\"el\":\"יונית\",\"sl\":\"סלובקית\",\"hi\":\"הינדית\",\"th\":\"תאילנדית\",\"translation\":\"תרגום\"},\"it\":{\"ar\":\"arabo\",\"de\":\"tedesco\",\"en\":\"inglese\",\"es\":\"spagnolo\",\"fr\":\"francese\",\"iw\":\"ebraico\",\"ja\":\"giapponese\",\"nl\":\"olandese\",\"pl\":\"polacco\",\"pt\":\"portoghese\",\"ro\":\"rumeno\",\"ru\":\"russo\",\"sv\":\"svedese\",\"tr\":\"turco\",\"uk\":\"ucraino\",\"it\":\"italiano\",\"ko\":\"coreano\",\"zh\":\"cinese\",\"hu\":\"ungherese\",\"cs\":\"ceco\",\"da\":\"danese\",\"fa\":\"persiano\",\"el\":\"greco\",\"sl\":\"slovacco\",\"hi\":\"hindi\",\"th\":\"tailandese\",\"translation\":\"traduzione\"},\"tr\":{\"ar\":\"arapça\",\"de\":\"almanca\",\"en\":\"i̇ngilizce\",\"es\":\"i̇spanyolca\",\"fr\":\"fransızca\",\"it\":\"i̇talyanca\",\"pt\":\"portekizce\",\"ro\":\"rumence\",\"ru\":\"rusça\",\"tr\":\"türkçe\",\"iw\":\"i̇branice\",\"ja\":\"japonca\",\"ko\":\"korece\",\"nl\":\"flemenkçe\",\"pl\":\"lehçe\",\"sv\":\"i̇sveççe\",\"uk\":\"ukraynaca\",\"zh\":\"çince\",\"hu\":\"macarca\",\"cs\":\"çekçe\",\"da\":\"danca\",\"fa\":\"farsça\",\"el\":\"yunanca\",\"sl\":\"slovakça\",\"hi\":\"hintçe\",\"th\":\"tayca\",\"translation\":\"çeviri\"},\"uk\":{\"en\":\"англійська\",\"es\":\"іспанська\",\"fr\":\"французька\",\"it\":\"італійска\",\"ru\":\"російска\",\"uk\":\"українська\",\"ar\":\"арабська\",\"de\":\"німецька\",\"iw\":\"іврит\",\"ja\":\"японська\",\"ko\":\"корейська\",\"nl\":\"нідерландська\",\"pl\":\"польська\",\"pt\":\"португальска\",\"ro\":\"румунська\",\"sv\":\"шведська\",\"tr\":\"турецька\",\"zh\":\"китайська\",\"hu\":\"угорська\",\"cs\":\"чеська\",\"da\":\"данська\",\"fa\":\"перська\",\"el\":\"грецька\",\"sl\":\"словацька\",\"hi\":\"гінді\",\"th\":\"тайська\",\"translation\":\"переклад\"},\"zh\":{\"en\":\"英语\",\"es\":\"西班牙语\",\"fr\":\"法语\",\"zh\":\"中文\",\"ar\":\"阿拉伯语\",\"de\":\"德语\",\"iw\":\"希伯来语\",\"it\":\"意大利语\",\"ja\":\"日语\",\"ko\":\"朝鮮語\",\"nl\":\"荷兰语\",\"pl\":\"波兰语\",\"pt\":\"葡萄牙语\",\"ro\":\"罗马尼亚语\",\"ru\":\"俄语\",\"sv\":\"瑞典语\",\"tr\":\"土耳其语\",\"uk\":\"乌克兰语\",\"hu\":\"匈牙利语\",\"cs\":\"捷克语\",\"da\":\"丹麦语\",\"fa\":\"波斯语\",\"el\":\"希腊语\",\"sl\":\"斯洛伐克语\",\"hi\":\"印地语\",\"th\":\"泰语\",\"translation\":\"翻译\"}}");
        Gson gsonM87112b = new GsonBuilder().m87114e(new FieldNamingStrategy() { // from class: com.kursx.smartbook.server.reverso.a
            @Override // com.google.gson.FieldNamingStrategy
            /* JADX INFO: renamed from: a */
            public final String mo87062a(Field field) {
                return ReversoTranslator.m106485n(field);
            }
        }).m87112b();
        Intrinsics.m151743i(gsonM87112b, "create(...)");
        f114926q = gsonM87112b;
    }

    public ReversoTranslator(CoroutineScope applicationScope, TranslatorApiProvider translatorApiProvider, OfflineTranslationRepository translationRepository, Server server, LanguageStorage languageStorage, NetworkManager networkManager, StringResource stringResource, NotTranslatableRepository notTranslatableRepository, PurchasesChecker purchasesChecker, EncrDataImpl encrData, Preferences prefs) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(translatorApiProvider, "translatorApiProvider");
        Intrinsics.m151744j(translationRepository, "translationRepository");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(notTranslatableRepository, "notTranslatableRepository");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(prefs, "prefs");
        this.applicationScope = applicationScope;
        this.translatorApiProvider = translatorApiProvider;
        this.translationRepository = translationRepository;
        this.server = server;
        this.languageStorage = languageStorage;
        this.networkManager = networkManager;
        this.stringResource = stringResource;
        this.notTranslatableRepository = notTranslatableRepository;
        this.purchasesChecker = purchasesChecker;
        this.encrData = encrData;
        this.prefs = prefs;
        this.client = new OkHttpClient();
        this.catchStatusException = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: n */
    public static final String m106485n(Field field) {
        String name = field.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1840647503:
                    if (name.equals("translation")) {
                        return DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B;
                    }
                    break;
                case -1322970774:
                    if (name.equals("example")) {
                        return "f";
                    }
                    break;
                case -1225497630:
                    if (name.equals("translations")) {
                        return "g";
                    }
                    break;
                case -82621782:
                    if (name.equals("contextSource")) {
                        return "c";
                    }
                    break;
                case -67021792:
                    if (name.equals("contextTarget")) {
                        return DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D;
                    }
                    break;
                case 94851343:
                    if (name.equals("count")) {
                        return "i";
                    }
                    break;
                case 951530927:
                    if (name.equals("context")) {
                        return "e";
                    }
                    break;
                case 1197722116:
                    if (name.equals("suggestion")) {
                        return "h";
                    }
                    break;
                case 1984637612:
                    if (name.equals("partOfSpeech")) {
                        return "a";
                    }
                    break;
            }
        }
        return field.getName();
    }

    /* JADX WARN: Code duplicated, block: B:133:0x03ec  */
    /* JADX INFO: renamed from: o */
    private final ReversoResponse m106486o(String text, Document doc) {
        ReversoResponse.Suggestion suggestion;
        Elements elementsM164246C0;
        Elements elementsM164246C1;
        ReversoResponse reversoResponse = new ReversoResponse(text);
        Elements elementsM164246C2 = doc.m164246C0("translation");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = elementsM164246C2.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(elementsM164246C2.get(i3));
            arrayList2.add(((Element) arrayList.get(i3)).m164280j1());
        }
        if (!arrayList2.isEmpty()) {
            arrayList2.remove(0);
        }
        Elements elementsM164246C3 = doc.m164246C0("translation");
        if (!elementsM164246C3.isEmpty()) {
            elementsM164246C3.remove(0);
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int size2 = elementsM164246C3.size();
        for (int i4 = 0; i4 < size2; i4++) {
            arrayList3.add(elementsM164246C3.get(i4));
            if (Intrinsics.m151739e(((Element) arrayList3.get(i4)).m164267b1("div.pos-mark").toString(), "")) {
                arrayList4.add("");
            } else {
                arrayList4.add(((Element) arrayList3.get(i4)).m164267b1("div.pos-mark").m164760m(TtmlNode.TAG_SPAN).m164755a("title"));
            }
        }
        HashMap map = new HashMap();
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList4.size();
        for (int i5 = 0; i5 < size3; i5++) {
            map.put(arrayList4.get(i5), "");
        }
        int size4 = map.keySet().size();
        for (int i6 = 0; i6 < size4; i6++) {
            Set setKeySet = map.keySet();
            Intrinsics.m151743i(setKeySet, "<get-keys>(...)");
            arrayList5.add(CollectionsKt.m151136o0(setKeySet, i6));
        }
        int size5 = arrayList5.size();
        int i7 = 0;
        while (i7 < size5) {
            ReversoResponse.Translation translation = new ReversoResponse.Translation();
            int size6 = arrayList4.size();
            int i8 = 0;
            while (i8 < size6) {
                Object obj = arrayList4.get(i8);
                Intrinsics.m151743i(obj, "get(...)");
                Object obj2 = arrayList5.get(i7);
                Intrinsics.m151743i(obj2, "get(...)");
                int i9 = size5;
                ArrayList arrayList6 = arrayList4;
                int i10 = size6;
                if (StringsKt.m158007W((CharSequence) obj, (CharSequence) obj2, false, 2, null)) {
                    Object obj3 = arrayList5.get(i7);
                    Intrinsics.m151743i(obj3, "get(...)");
                    Locale locale = Locale.getDefault();
                    Intrinsics.m151743i(locale, "getDefault(...)");
                    String lowerCase = ((String) obj3).toLowerCase(locale);
                    Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
                    translation.m106472c(lowerCase);
                    Object obj4 = arrayList2.get(i8);
                    Intrinsics.m151743i(obj4, "get(...)");
                    if (((CharSequence) obj4).length() > 0) {
                        Object obj5 = arrayList2.get(i8);
                        Intrinsics.m151743i(obj5, "get(...)");
                        Locale locale2 = Locale.getDefault();
                        Intrinsics.m151743i(locale2, "getDefault(...)");
                        String lowerCase2 = ((String) obj5).toLowerCase(locale2);
                        Intrinsics.m151743i(lowerCase2, "toLowerCase(...)");
                        Locale locale3 = Locale.getDefault();
                        Intrinsics.m151743i(locale3, "getDefault(...)");
                        String lowerCase3 = text.toLowerCase(locale3);
                        Intrinsics.m151743i(lowerCase3, "toLowerCase(...)");
                        if (!Intrinsics.m151739e(lowerCase2, lowerCase3) && !Intrinsics.m151739e(arrayList2.get(i8), "Translate Text") && !Intrinsics.m151739e(arrayList2.get(i8), "Перевод текста")) {
                            translation.getTranslation().add(arrayList2.get(i8));
                        }
                    }
                }
                i8++;
                size5 = i9;
                arrayList4 = arrayList6;
                size6 = i10;
            }
            reversoResponse.getTranslations().add(translation);
            i7++;
            size5 = size5;
        }
        HashSet hashSet = new HashSet();
        Iterator it = reversoResponse.getTranslations().iterator();
        Intrinsics.m151743i(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.m151743i(next, "next(...)");
            ReversoResponse.Translation translation2 = (ReversoResponse.Translation) next;
            if (translation2.getPartOfSpeech().length() > 0) {
                hashSet.addAll(translation2.getTranslation());
            }
        }
        Iterator it2 = reversoResponse.getTranslations().iterator();
        Intrinsics.m151743i(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Intrinsics.m151743i(next2, "next(...)");
            ReversoResponse.Translation translation3 = (ReversoResponse.Translation) next2;
            if (translation3.getPartOfSpeech().length() == 0) {
                Iterator it3 = new ArrayList(translation3.getTranslation()).iterator();
                Intrinsics.m151743i(it3, "iterator(...)");
                while (it3.hasNext()) {
                    String str = (String) it3.next();
                    if (hashSet.contains(str)) {
                        translation3.getTranslation().remove(str);
                    }
                }
                if (!translation3.getTranslation().isEmpty()) {
                    break;
                }
                reversoResponse.getTranslations().remove(translation3);
                break;
            }
        }
        Iterator it4 = reversoResponse.getTranslations().iterator();
        Intrinsics.m151743i(it4, "iterator(...)");
        while (it4.hasNext()) {
            Object next3 = it4.next();
            Intrinsics.m151743i(next3, "next(...)");
            ReversoResponse.Translation translation4 = (ReversoResponse.Translation) next3;
            Iterator it5 = reversoResponse.getTranslations().iterator();
            Intrinsics.m151743i(it5, "iterator(...)");
            while (it5.hasNext()) {
                Object next4 = it5.next();
                Intrinsics.m151743i(next4, "next(...)");
                ReversoResponse.Translation translation5 = (ReversoResponse.Translation) next4;
                if (!Intrinsics.m151739e(translation4.getPartOfSpeech(), translation5.getPartOfSpeech()) && !Intrinsics.m151739e(translation4.getPartOfSpeech(), "") && !Intrinsics.m151739e(translation5.getPartOfSpeech(), "") && StringsKt.m158007W(translation4.getPartOfSpeech(), translation4.getPartOfSpeech(), false, 2, null)) {
                    ArrayList translation6 = translation5.getTranslation();
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj6 : translation6) {
                        if (!translation4.getTranslation().contains((String) obj6)) {
                            arrayList7.add(obj6);
                        }
                    }
                    translation5.m106473d((ArrayList) CollectionsKt.m151129k1(arrayList7, new ArrayList()));
                }
            }
        }
        ArrayList translations = reversoResponse.getTranslations();
        ArrayList arrayList8 = new ArrayList();
        for (Object obj7 : translations) {
            if (!((ReversoResponse.Translation) obj7).getTranslation().isEmpty()) {
                arrayList8.add(obj7);
            }
        }
        reversoResponse.m106462i((ArrayList) CollectionsKt.m151129k1(arrayList8, new ArrayList()));
        Element elementM164245B0 = doc.m164245B0("examples-content");
        Elements elementsM164760m = (elementM164245B0 == null || (elementsM164246C1 = elementM164245B0.m164246C0("src ltr")) == null) ? null : elementsM164246C1.m164760m("span.text");
        Element elementM164245B1 = doc.m164245B0("examples-content");
        Elements elementsM164760m2 = (elementM164245B1 == null || (elementsM164246C0 = elementM164245B1.m164246C0("trg ltr")) == null) ? null : elementsM164246C0.m164760m("span.text");
        if (elementsM164760m != null && elementsM164760m2 != null) {
            int size7 = elementsM164760m.size();
            for (int i11 = 0; i11 < size7; i11++) {
                Element element = (Element) CollectionsKt.m151154x0(elementsM164760m, i11);
                String strM164280j1 = element != null ? element.m164280j1() : null;
                Element element2 = (Element) CollectionsKt.m151154x0(elementsM164760m2, i11);
                String strM164280j2 = element2 != null ? element2.m164280j1() : null;
                if (strM164280j1 != null && strM164280j2 != null) {
                    ReversoResponse.Context context = new ReversoResponse.Context();
                    context.m106466c(strM164280j1);
                    context.m106467d(strM164280j2);
                    reversoResponse.getContext().add(context);
                }
            }
        }
        Elements elementsM164246C4 = doc.m164246C0("suggestion");
        HashSet hashSet2 = new HashSet();
        Iterator<Element> it6 = elementsM164246C4.iterator();
        Intrinsics.m151743i(it6, "iterator(...)");
        while (it6.hasNext()) {
            Element next5 = it6.next();
            String strM164762o = next5.m164246C0("text").m164762o();
            Intrinsics.m151741g(strM164762o);
            if (strM164762o.length() != 0) {
                Elements elementsM164247D0 = next5.m164247D0(TtmlNode.TAG_SPAN);
                Intrinsics.m151741g(elementsM164247D0);
                if (!elementsM164247D0.isEmpty()) {
                    String strM164280j3 = elementsM164247D0.get(0).m164280j1();
                    Intrinsics.m151743i(strM164280j3, "text(...)");
                    Integer numN = StringsKt.m157950n(strM164280j3);
                    int iIntValue = numN != null ? numN.intValue() : 0;
                    suggestion = new ReversoResponse.Suggestion(strM164762o, iIntValue);
                    if (!hashSet2.contains(suggestion.toString())) {
                        reversoResponse.getExample().add(suggestion);
                    }
                    hashSet2.add(suggestion.toString());
                }
                suggestion = new ReversoResponse.Suggestion(strM164762o, iIntValue);
                if (!hashSet2.contains(suggestion.toString())) {
                    reversoResponse.getExample().add(suggestion);
                }
                hashSet2.add(suggestion.toString());
            }
        }
        ArrayList example = reversoResponse.getExample();
        final Function2 function2 = new Function2() { // from class: com.kursx.smartbook.server.reverso.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj8, Object obj9) {
                return Integer.valueOf(ReversoTranslator.m106487p((ReversoResponse.Suggestion) obj8, (ReversoResponse.Suggestion) obj9));
            }
        };
        CollectionsKt.m151059D(example, new Comparator() { // from class: com.kursx.smartbook.server.reverso.c
            @Override // java.util.Comparator
            public final int compare(Object obj8, Object obj9) {
                return ReversoTranslator.m106488q(function2, obj8, obj9);
            }
        });
        ArrayList translations2 = reversoResponse.getTranslations();
        final Function2 function3 = new Function2() { // from class: com.kursx.smartbook.server.reverso.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj8, Object obj9) {
                return Integer.valueOf(ReversoTranslator.m106489r((ReversoResponse.Translation) obj8, (ReversoResponse.Translation) obj9));
            }
        };
        CollectionsKt.m151059D(translations2, new Comparator() { // from class: com.kursx.smartbook.server.reverso.e
            @Override // java.util.Comparator
            public final int compare(Object obj8, Object obj9) {
                return ReversoTranslator.m106490s(function3, obj8, obj9);
            }
        });
        return reversoResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final int m106487p(ReversoResponse.Suggestion suggestion, ReversoResponse.Suggestion suggestion2) {
        return suggestion2.getCount() - suggestion.getCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final int m106488q(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final int m106489r(ReversoResponse.Translation translation, ReversoResponse.Translation translation2) {
        return translation.getPartOfSpeech().length() == 0 ? 1 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final int m106490s(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: a */
    public boolean mo106149a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return ExtensionsKt.m106055b(WordTranslator.Reverso).mo106362a(direction);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:49:0x010f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0161  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: b */
    public Object mo106015b(String str, Direction direction, String str2, String str3, Continuation continuation) throws ReversoStatusException, CheckInternetConnection {
        ReversoTranslator$translate$1 reversoTranslator$translate$1;
        boolean zAfter;
        boolean z2;
        boolean z3;
        ReversoTranslator reversoTranslator;
        boolean z4;
        boolean z5;
        boolean z6;
        String subscriptionEnd;
        String email;
        ReversoResponse reversoResponse;
        if (continuation instanceof ReversoTranslator$translate$1) {
            reversoTranslator$translate$1 = (ReversoTranslator$translate$1) continuation;
            int i3 = reversoTranslator$translate$1.f114967s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                reversoTranslator$translate$1.f114967s = i3 - Integer.MIN_VALUE;
            } else {
                reversoTranslator$translate$1 = new ReversoTranslator$translate$1(this, continuation);
            }
        } else {
            reversoTranslator$translate$1 = new ReversoTranslator$translate$1(this, continuation);
        }
        ReversoTranslator$translate$1 reversoTranslator$translate$2 = reversoTranslator$translate$1;
        Object objM101320g = reversoTranslator$translate$2.f114965q;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = reversoTranslator$translate$2.f114967s;
        if (i4 != 0) {
            if (i4 == 1) {
                str3 = (String) reversoTranslator$translate$2.f114964p;
                str2 = (String) reversoTranslator$translate$2.f114963o;
                direction = (Direction) reversoTranslator$translate$2.f114962n;
                str = (String) reversoTranslator$translate$2.f114961m;
                reversoTranslator = (ReversoTranslator) reversoTranslator$translate$2.f114960l;
                ResultKt.m150695b(objM101320g);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM101320g);
            }
        }
        ResultKt.m150695b(objM101320g);
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
        UserDto userDto = (UserDto) profile.getUser().getValue();
        if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                    email = "email";
                }
                LoggerKt.m108355b(e3, email);
                zAfter = false;
            }
        }
        if (zAfter) {
            z2 = true;
        } else {
            final Product product = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.reverso.ReversoTranslator$translate$$inlined$isPremium$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                z2 = true;
            } else {
                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.reverso.ReversoTranslator$translate$$inlined$isPremium$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.reverso.ReversoTranslator$translate$$inlined$isPremium$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.reverso.ReversoTranslator$translate$$inlined$isPremium$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                }
            }
        }
        if (z2) {
            z3 = true;
        } else {
            final Product product5 = Product.PREMIUM;
            Product product6 = Product.OFFLINE;
            if (product5 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                z5 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.reverso.ReversoTranslator$translate$$inlined$isPremium$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                    z5 = true;
                } else {
                    final Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.reverso.ReversoTranslator$translate$$inlined$isPremium$6
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
            }
            if (z5) {
                z3 = true;
            } else {
                final Product product7 = Product.REWORD_PREMIUM;
                if (product7 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                    z6 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.reverso.ReversoTranslator$translate$$inlined$isPremium$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product7).invoke(purchasesChecker)).booleanValue()) {
                        z6 = true;
                    } else {
                        final Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.reverso.ReversoTranslator$translate$$inlined$isPremium$8
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    }
                }
                if (z6) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
        }
        if (!z3) {
            PurchasesChecker purchasesChecker2 = this.purchasesChecker;
            final Product product8 = Product.REVERSO;
            if (product8 != Product.OFFLINE || !purchasesChecker2.getRegionManager().m108431m()) {
                final EncrDataImpl encrDataImplMo108403b7 = purchasesChecker2.getSecretPrefs();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.reverso.ReversoTranslator$translate$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
                    }
                }.invoke(purchasesChecker2)).booleanValue() && !((Boolean) purchasesChecker2.getSecretPrefs().m108259n(product8).invoke(purchasesChecker2)).booleanValue()) {
                    final Profile profile4 = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    z4 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.reverso.ReversoTranslator$translate$$inlined$hasAccess$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                        }
                    }.invoke(purchasesChecker2)).booleanValue();
                }
            }
            if (!z4) {
                if (f114924o) {
                    this.encrData.m108253h(null);
                }
                f114924o = true;
                throw NotSubscribedException.f114761b;
            }
        }
        OfflineTranslationRepository offlineTranslationRepository = this.translationRepository;
        String value = direction.getValue();
        reversoTranslator$translate$2.f114960l = this;
        reversoTranslator$translate$2.f114961m = str;
        reversoTranslator$translate$2.f114962n = direction;
        reversoTranslator$translate$2.f114963o = str2;
        reversoTranslator$translate$2.f114964p = str3;
        reversoTranslator$translate$2.f114967s = 1;
        objM101320g = offlineTranslationRepository.m101320g(str, value, reversoTranslator$translate$2);
        if (objM101320g == objF) {
            return objF;
        }
        reversoTranslator = this;
        String str4 = str2;
        String str5 = str3;
        String str6 = (String) objM101320g;
        if (str6 != null && (reversoResponse = (ReversoResponse) f114926q.m87082m(str6, ReversoResponse.class)) != null) {
            return reversoResponse;
        }
        reversoTranslator$translate$2.f114960l = null;
        reversoTranslator$translate$2.f114961m = null;
        reversoTranslator$translate$2.f114962n = null;
        reversoTranslator$translate$2.f114963o = null;
        reversoTranslator$translate$2.f114964p = null;
        reversoTranslator$translate$2.f114967s = 2;
        objM101320g = reversoTranslator.m106492u(str, direction, str4, str5, reversoTranslator$translate$2);
        return objM101320g == objF ? objF : objM101320g;
    }

    /* JADX INFO: renamed from: t */
    public final void m106491t(boolean z2) {
        this.catchStatusException = z2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ce A[Catch: IOException -> 0x0035, TryCatch #3 {IOException -> 0x0035, blocks: (B:13:0x0030, B:70:0x00f7, B:72:0x00ff, B:73:0x012e, B:75:0x0134, B:76:0x014a, B:78:0x0163, B:80:0x0169, B:82:0x016f, B:84:0x0175, B:86:0x017b, B:88:0x0181, B:91:0x0198, B:93:0x01ab, B:95:0x01b3, B:98:0x01ca, B:100:0x01ce, B:101:0x01db, B:102:0x01e4, B:103:0x01e5, B:104:0x01ea), top: B:111:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:101:0x01db A[Catch: IOException -> 0x0035, TryCatch #3 {IOException -> 0x0035, blocks: (B:13:0x0030, B:70:0x00f7, B:72:0x00ff, B:73:0x012e, B:75:0x0134, B:76:0x014a, B:78:0x0163, B:80:0x0169, B:82:0x016f, B:84:0x0175, B:86:0x017b, B:88:0x0181, B:91:0x0198, B:93:0x01ab, B:95:0x01b3, B:98:0x01ca, B:100:0x01ce, B:101:0x01db, B:102:0x01e4, B:103:0x01e5, B:104:0x01ea), top: B:111:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x01e5 A[Catch: IOException -> 0x0035, TryCatch #3 {IOException -> 0x0035, blocks: (B:13:0x0030, B:70:0x00f7, B:72:0x00ff, B:73:0x012e, B:75:0x0134, B:76:0x014a, B:78:0x0163, B:80:0x0169, B:82:0x016f, B:84:0x0175, B:86:0x017b, B:88:0x0181, B:91:0x0198, B:93:0x01ab, B:95:0x01b3, B:98:0x01ca, B:100:0x01ce, B:101:0x01db, B:102:0x01e4, B:103:0x01e5, B:104:0x01ea), top: B:111:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb A[Catch: HttpException -> 0x00b2, IOException -> 0x00b4, TRY_LEAVE, TryCatch #7 {IOException -> 0x00b4, HttpException -> 0x00b2, blocks: (B:35:0x00a1, B:37:0x00a5, B:39:0x00ad, B:45:0x00b7, B:47:0x00bb), top: B:116:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:62:0x00db  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f7 A[Catch: IOException -> 0x0035, TRY_ENTER, TryCatch #3 {IOException -> 0x0035, blocks: (B:13:0x0030, B:70:0x00f7, B:72:0x00ff, B:73:0x012e, B:75:0x0134, B:76:0x014a, B:78:0x0163, B:80:0x0169, B:82:0x016f, B:84:0x0175, B:86:0x017b, B:88:0x0181, B:91:0x0198, B:93:0x01ab, B:95:0x01b3, B:98:0x01ca, B:100:0x01ce, B:101:0x01db, B:102:0x01e4, B:103:0x01e5, B:104:0x01ea), top: B:111:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ff A[Catch: IOException -> 0x0035, TryCatch #3 {IOException -> 0x0035, blocks: (B:13:0x0030, B:70:0x00f7, B:72:0x00ff, B:73:0x012e, B:75:0x0134, B:76:0x014a, B:78:0x0163, B:80:0x0169, B:82:0x016f, B:84:0x0175, B:86:0x017b, B:88:0x0181, B:91:0x0198, B:93:0x01ab, B:95:0x01b3, B:98:0x01ca, B:100:0x01ce, B:101:0x01db, B:102:0x01e4, B:103:0x01e5, B:104:0x01ea), top: B:111:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0134 A[Catch: IOException -> 0x0035, LOOP:0: B:73:0x012e->B:75:0x0134, LOOP_END, TryCatch #3 {IOException -> 0x0035, blocks: (B:13:0x0030, B:70:0x00f7, B:72:0x00ff, B:73:0x012e, B:75:0x0134, B:76:0x014a, B:78:0x0163, B:80:0x0169, B:82:0x016f, B:84:0x0175, B:86:0x017b, B:88:0x0181, B:91:0x0198, B:93:0x01ab, B:95:0x01b3, B:98:0x01ca, B:100:0x01ce, B:101:0x01db, B:102:0x01e4, B:103:0x01e5, B:104:0x01ea), top: B:111:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0163 A[Catch: IOException -> 0x0035, TryCatch #3 {IOException -> 0x0035, blocks: (B:13:0x0030, B:70:0x00f7, B:72:0x00ff, B:73:0x012e, B:75:0x0134, B:76:0x014a, B:78:0x0163, B:80:0x0169, B:82:0x016f, B:84:0x0175, B:86:0x017b, B:88:0x0181, B:91:0x0198, B:93:0x01ab, B:95:0x01b3, B:98:0x01ca, B:100:0x01ce, B:101:0x01db, B:102:0x01e4, B:103:0x01e5, B:104:0x01ea), top: B:111:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0169 A[Catch: IOException -> 0x0035, TryCatch #3 {IOException -> 0x0035, blocks: (B:13:0x0030, B:70:0x00f7, B:72:0x00ff, B:73:0x012e, B:75:0x0134, B:76:0x014a, B:78:0x0163, B:80:0x0169, B:82:0x016f, B:84:0x0175, B:86:0x017b, B:88:0x0181, B:91:0x0198, B:93:0x01ab, B:95:0x01b3, B:98:0x01ca, B:100:0x01ce, B:101:0x01db, B:102:0x01e4, B:103:0x01e5, B:104:0x01ea), top: B:111:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0181 A[Catch: IOException -> 0x0035, TryCatch #3 {IOException -> 0x0035, blocks: (B:13:0x0030, B:70:0x00f7, B:72:0x00ff, B:73:0x012e, B:75:0x0134, B:76:0x014a, B:78:0x0163, B:80:0x0169, B:82:0x016f, B:84:0x0175, B:86:0x017b, B:88:0x0181, B:91:0x0198, B:93:0x01ab, B:95:0x01b3, B:98:0x01ca, B:100:0x01ce, B:101:0x01db, B:102:0x01e4, B:103:0x01e5, B:104:0x01ea), top: B:111:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0197 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x0198 A[Catch: IOException -> 0x0035, TryCatch #3 {IOException -> 0x0035, blocks: (B:13:0x0030, B:70:0x00f7, B:72:0x00ff, B:73:0x012e, B:75:0x0134, B:76:0x014a, B:78:0x0163, B:80:0x0169, B:82:0x016f, B:84:0x0175, B:86:0x017b, B:88:0x0181, B:91:0x0198, B:93:0x01ab, B:95:0x01b3, B:98:0x01ca, B:100:0x01ce, B:101:0x01db, B:102:0x01e4, B:103:0x01e5, B:104:0x01ea), top: B:111:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01ab A[Catch: IOException -> 0x0035, TryCatch #3 {IOException -> 0x0035, blocks: (B:13:0x0030, B:70:0x00f7, B:72:0x00ff, B:73:0x012e, B:75:0x0134, B:76:0x014a, B:78:0x0163, B:80:0x0169, B:82:0x016f, B:84:0x0175, B:86:0x017b, B:88:0x0181, B:91:0x0198, B:93:0x01ab, B:95:0x01b3, B:98:0x01ca, B:100:0x01ce, B:101:0x01db, B:102:0x01e4, B:103:0x01e5, B:104:0x01ea), top: B:111:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01b3 A[Catch: IOException -> 0x0035, TryCatch #3 {IOException -> 0x0035, blocks: (B:13:0x0030, B:70:0x00f7, B:72:0x00ff, B:73:0x012e, B:75:0x0134, B:76:0x014a, B:78:0x0163, B:80:0x0169, B:82:0x016f, B:84:0x0175, B:86:0x017b, B:88:0x0181, B:91:0x0198, B:93:0x01ab, B:95:0x01b3, B:98:0x01ca, B:100:0x01ce, B:101:0x01db, B:102:0x01e4, B:103:0x01e5, B:104:0x01ea), top: B:111:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x01ca A[Catch: IOException -> 0x0035, TryCatch #3 {IOException -> 0x0035, blocks: (B:13:0x0030, B:70:0x00f7, B:72:0x00ff, B:73:0x012e, B:75:0x0134, B:76:0x014a, B:78:0x0163, B:80:0x0169, B:82:0x016f, B:84:0x0175, B:86:0x017b, B:88:0x0181, B:91:0x0198, B:93:0x01ab, B:95:0x01b3, B:98:0x01ca, B:100:0x01ce, B:101:0x01db, B:102:0x01e4, B:103:0x01e5, B:104:0x01ea), top: B:111:0x0028 }] */
    /* JADX INFO: renamed from: u */
    public final Object m106492u(String str, Direction direction, String str2, String str3, Continuation continuation) throws ReversoStatusException, CheckInternetConnection {
        ReversoTranslator$translateOnline$1 reversoTranslator$translateOnline$1;
        String str4;
        Direction direction2;
        ReversoTranslator reversoTranslator;
        Direction direction3;
        ReversoTranslator reversoTranslator2;
        ReversoResponse reversoResponse;
        String str5;
        Request.Builder builderUrl;
        Response responseExecute;
        NotTranslatableRepository notTranslatableRepository;
        String id;
        ResponseBody responseBodyBody;
        String strString;
        Document documentM164089a;
        ReversoResponse reversoResponseM106486o;
        NotTranslatableRepository notTranslatableRepository2;
        String id2;
        List list;
        TranslationResponse translationResponseM106111b;
        ServerTranslation serverTranslation;
        if (continuation instanceof ReversoTranslator$translateOnline$1) {
            reversoTranslator$translateOnline$1 = (ReversoTranslator$translateOnline$1) continuation;
            int i3 = reversoTranslator$translateOnline$1.f114973q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                reversoTranslator$translateOnline$1.f114973q = i3 - Integer.MIN_VALUE;
            } else {
                reversoTranslator$translateOnline$1 = new ReversoTranslator$translateOnline$1(this, continuation);
            }
        } else {
            reversoTranslator$translateOnline$1 = new ReversoTranslator$translateOnline$1(this, continuation);
        }
        Object objMo106077e = reversoTranslator$translateOnline$1.f114971o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = reversoTranslator$translateOnline$1.f114973q;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objMo106077e);
                EncrDataImpl encrDataImpl = this.encrData;
                if (encrDataImpl.getPreferences().m119169q(ASCIISecrets.f117213a.m108155x(), 0) == ContextExtensionsKt.m101035g(encrDataImpl.getContext())) {
                    throw TranslationException.AppUpdateNeeded.f114763b;
                }
                try {
                    Server server = this.server;
                    WordTranslator wordTranslator = WordTranslator.Reverso;
                    List listE = CollectionsKt.m151033e(str);
                    reversoTranslator$translateOnline$1.f114968l = this;
                    str4 = str;
                    try {
                        reversoTranslator$translateOnline$1.f114969m = str4;
                        reversoTranslator$translateOnline$1.f114970n = direction;
                        reversoTranslator$translateOnline$1.f114973q = 1;
                        objMo106077e = server.mo106077e(wordTranslator, direction, listE, str2, str3, reversoTranslator$translateOnline$1);
                        if (objMo106077e == objF) {
                            return objF;
                        }
                        direction2 = direction;
                        reversoTranslator = this;
                        list = (List) objMo106077e;
                        if (list != null) {
                            translationResponseM106111b = null;
                        } else {
                            translationResponseM106111b = null;
                        }
                        if (translationResponseM106111b instanceof ReversoResponse) {
                            reversoResponse = (ReversoResponse) translationResponseM106111b;
                        } else {
                            reversoResponse = null;
                        }
                        direction3 = direction2;
                        reversoTranslator2 = reversoTranslator;
                        str5 = str4;
                        if (reversoResponse != null) {
                            return reversoResponse;
                        }
                        if (reversoTranslator2.networkManager.m108359b()) {
                            throw new CheckInternetConnection(null, 1, null);
                        }
                        builderUrl = new Request.Builder().url(INSTANCE.m106497d(direction3, str5, reversoTranslator2.languageStorage));
                        for (Pair pair : CollectionsKt.m151033e(TuplesKt.m150704a("User-Agent", CollectionsKt.m151108V0(Headers.f114476a.m106063a(), Random.INSTANCE)))) {
                            builderUrl.addHeader((String) pair.getFirst(), (String) pair.getSecond());
                        }
                        Request requestBuild = builderUrl.build();
                        Intrinsics.m151743i(requestBuild, "build(...)");
                        responseExecute = FirebasePerfOkHttpClient.execute(reversoTranslator2.client.newCall(requestBuild));
                        if (responseExecute.isSuccessful()) {
                            responseBodyBody = responseExecute.body();
                            if (responseBodyBody != null) {
                                if (reversoResponseM106486o.m106461h()) {
                                    BuildersKt__Builders_commonKt.m158294d(reversoTranslator2.applicationScope, null, null, new ReversoTranslator$translateOnline$5$1(str5, reversoResponseM106486o, reversoTranslator2, direction3, null), 3, null);
                                    return reversoResponseM106486o;
                                }
                                notTranslatableRepository2 = reversoTranslator2.notTranslatableRepository;
                                id2 = WordTranslator.Reverso.getId();
                                reversoTranslator$translateOnline$1.f114968l = reversoResponseM106486o;
                                reversoTranslator$translateOnline$1.f114969m = null;
                                reversoTranslator$translateOnline$1.f114970n = null;
                                reversoTranslator$translateOnline$1.f114973q = 2;
                                if (notTranslatableRepository2.m101310d(str5, direction3, id2, reversoTranslator$translateOnline$1) == objF) {
                                    return objF;
                                }
                            }
                        } else if (responseExecute.code() == 404) {
                            notTranslatableRepository = reversoTranslator2.notTranslatableRepository;
                            id = WordTranslator.Reverso.getId();
                            reversoTranslator$translateOnline$1.f114968l = null;
                            reversoTranslator$translateOnline$1.f114969m = null;
                            reversoTranslator$translateOnline$1.f114970n = null;
                            reversoTranslator$translateOnline$1.f114973q = 3;
                            if (notTranslatableRepository.m101310d(str5, direction3, id, reversoTranslator$translateOnline$1) == objF) {
                                return objF;
                            }
                        } else {
                            if (reversoTranslator2.catchStatusException) {
                                throw new ReversoStatusException(responseExecute.code());
                            }
                            LoggerKt.m108355b(new ReversoStatusException(responseExecute.code()), str5);
                        }
                    } catch (IOException e3) {
                        e = e3;
                        direction2 = direction;
                        reversoTranslator = this;
                        e.printStackTrace();
                        if (IOExtensionsKt.m106285h(e)) {
                            throw new CheckInternetConnection(null, 1, null);
                        }
                        direction3 = direction2;
                        reversoTranslator2 = reversoTranslator;
                        reversoResponse = null;
                        str5 = str4;
                        if (reversoResponse != null) {
                            return reversoResponse;
                        }
                        if (reversoTranslator2.networkManager.m108359b()) {
                            throw new CheckInternetConnection(null, 1, null);
                        }
                        builderUrl = new Request.Builder().url(INSTANCE.m106497d(direction3, str5, reversoTranslator2.languageStorage));
                        while (r3.hasNext()) {
                            builderUrl.addHeader((String) pair.getFirst(), (String) pair.getSecond());
                        }
                        Request requestBuild2 = builderUrl.build();
                        Intrinsics.m151743i(requestBuild2, "build(...)");
                        responseExecute = FirebasePerfOkHttpClient.execute(reversoTranslator2.client.newCall(requestBuild2));
                        if (responseExecute.isSuccessful()) {
                            responseBodyBody = responseExecute.body();
                            if (responseBodyBody != null) {
                                if (reversoResponseM106486o.m106461h()) {
                                    BuildersKt__Builders_commonKt.m158294d(reversoTranslator2.applicationScope, null, null, new ReversoTranslator$translateOnline$5$1(str5, reversoResponseM106486o, reversoTranslator2, direction3, null), 3, null);
                                    return reversoResponseM106486o;
                                }
                                notTranslatableRepository2 = reversoTranslator2.notTranslatableRepository;
                                id2 = WordTranslator.Reverso.getId();
                                reversoTranslator$translateOnline$1.f114968l = reversoResponseM106486o;
                                reversoTranslator$translateOnline$1.f114969m = null;
                                reversoTranslator$translateOnline$1.f114970n = null;
                                reversoTranslator$translateOnline$1.f114973q = 2;
                                if (notTranslatableRepository2.m101310d(str5, direction3, id2, reversoTranslator$translateOnline$1) == objF) {
                                    return objF;
                                }
                            }
                        } else if (responseExecute.code() == 404) {
                            notTranslatableRepository = reversoTranslator2.notTranslatableRepository;
                            id = WordTranslator.Reverso.getId();
                            reversoTranslator$translateOnline$1.f114968l = null;
                            reversoTranslator$translateOnline$1.f114969m = null;
                            reversoTranslator$translateOnline$1.f114970n = null;
                            reversoTranslator$translateOnline$1.f114973q = 3;
                            if (notTranslatableRepository.m101310d(str5, direction3, id, reversoTranslator$translateOnline$1) == objF) {
                                return objF;
                            }
                        } else {
                            if (reversoTranslator2.catchStatusException) {
                                throw new ReversoStatusException(responseExecute.code());
                            }
                            LoggerKt.m108355b(new ReversoStatusException(responseExecute.code()), str5);
                        }
                        return null;
                    } catch (HttpException e4) {
                        e = e4;
                        direction2 = direction;
                        reversoTranslator = this;
                        if (ServerImplKt.m106107d(e)) {
                            throw e;
                        }
                        LoggerKt.m108356c(new SmartBookHttpException(e, "ReversoTranslator"), null, 2, null);
                        direction3 = direction2;
                        reversoTranslator2 = reversoTranslator;
                        reversoResponse = null;
                        str5 = str4;
                        if (reversoResponse != null) {
                            return reversoResponse;
                        }
                        if (reversoTranslator2.networkManager.m108359b()) {
                            throw new CheckInternetConnection(null, 1, null);
                        }
                        builderUrl = new Request.Builder().url(INSTANCE.m106497d(direction3, str5, reversoTranslator2.languageStorage));
                        while (r3.hasNext()) {
                            builderUrl.addHeader((String) pair.getFirst(), (String) pair.getSecond());
                        }
                        Request requestBuild3 = builderUrl.build();
                        Intrinsics.m151743i(requestBuild3, "build(...)");
                        responseExecute = FirebasePerfOkHttpClient.execute(reversoTranslator2.client.newCall(requestBuild3));
                        if (responseExecute.isSuccessful()) {
                            responseBodyBody = responseExecute.body();
                            if (responseBodyBody != null) {
                                if (reversoResponseM106486o.m106461h()) {
                                    BuildersKt__Builders_commonKt.m158294d(reversoTranslator2.applicationScope, null, null, new ReversoTranslator$translateOnline$5$1(str5, reversoResponseM106486o, reversoTranslator2, direction3, null), 3, null);
                                    return reversoResponseM106486o;
                                }
                                notTranslatableRepository2 = reversoTranslator2.notTranslatableRepository;
                                id2 = WordTranslator.Reverso.getId();
                                reversoTranslator$translateOnline$1.f114968l = reversoResponseM106486o;
                                reversoTranslator$translateOnline$1.f114969m = null;
                                reversoTranslator$translateOnline$1.f114970n = null;
                                reversoTranslator$translateOnline$1.f114973q = 2;
                                if (notTranslatableRepository2.m101310d(str5, direction3, id2, reversoTranslator$translateOnline$1) == objF) {
                                    return objF;
                                }
                            }
                        } else if (responseExecute.code() == 404) {
                            notTranslatableRepository = reversoTranslator2.notTranslatableRepository;
                            id = WordTranslator.Reverso.getId();
                            reversoTranslator$translateOnline$1.f114968l = null;
                            reversoTranslator$translateOnline$1.f114969m = null;
                            reversoTranslator$translateOnline$1.f114970n = null;
                            reversoTranslator$translateOnline$1.f114973q = 3;
                            if (notTranslatableRepository.m101310d(str5, direction3, id, reversoTranslator$translateOnline$1) == objF) {
                                return objF;
                            }
                        } else {
                            if (reversoTranslator2.catchStatusException) {
                                throw new ReversoStatusException(responseExecute.code());
                            }
                            LoggerKt.m108355b(new ReversoStatusException(responseExecute.code()), str5);
                        }
                        return null;
                    }
                } catch (IOException e5) {
                    e = e5;
                    str4 = str;
                } catch (HttpException e6) {
                    e = e6;
                    str4 = str;
                }
            } else if (i4 != 1) {
                if (i4 == 2) {
                } else if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objMo106077e);
            } else {
                direction2 = (Direction) reversoTranslator$translateOnline$1.f114970n;
                String str6 = (String) reversoTranslator$translateOnline$1.f114969m;
                reversoTranslator = (ReversoTranslator) reversoTranslator$translateOnline$1.f114968l;
                try {
                    ResultKt.m150695b(objMo106077e);
                    str4 = str6;
                    try {
                        list = (List) objMo106077e;
                        if (list != null || (serverTranslation = (ServerTranslation) CollectionsKt.m151152w0(list)) == null) {
                            translationResponseM106111b = null;
                        } else {
                            translationResponseM106111b = serverTranslation.m106111b();
                        }
                        if (translationResponseM106111b instanceof ReversoResponse) {
                            reversoResponse = (ReversoResponse) translationResponseM106111b;
                        } else {
                            reversoResponse = null;
                        }
                        direction3 = direction2;
                        reversoTranslator2 = reversoTranslator;
                    } catch (IOException e7) {
                        e = e7;
                        e.printStackTrace();
                        if (IOExtensionsKt.m106285h(e)) {
                            throw new CheckInternetConnection(null, 1, null);
                        }
                        direction3 = direction2;
                        reversoTranslator2 = reversoTranslator;
                        reversoResponse = null;
                    } catch (HttpException e8) {
                        e = e8;
                        if (ServerImplKt.m106107d(e)) {
                            throw e;
                        }
                        LoggerKt.m108356c(new SmartBookHttpException(e, "ReversoTranslator"), null, 2, null);
                        direction3 = direction2;
                        reversoTranslator2 = reversoTranslator;
                        reversoResponse = null;
                    }
                } catch (IOException e9) {
                    e = e9;
                    str4 = str6;
                    e.printStackTrace();
                    if (IOExtensionsKt.m106285h(e)) {
                        throw new CheckInternetConnection(null, 1, null);
                    }
                    direction3 = direction2;
                    reversoTranslator2 = reversoTranslator;
                    reversoResponse = null;
                    str5 = str4;
                    if (reversoResponse != null) {
                        return reversoResponse;
                    }
                    if (reversoTranslator2.networkManager.m108359b()) {
                        throw new CheckInternetConnection(null, 1, null);
                    }
                    builderUrl = new Request.Builder().url(INSTANCE.m106497d(direction3, str5, reversoTranslator2.languageStorage));
                    while (r3.hasNext()) {
                        builderUrl.addHeader((String) pair.getFirst(), (String) pair.getSecond());
                    }
                    Request requestBuild4 = builderUrl.build();
                    Intrinsics.m151743i(requestBuild4, "build(...)");
                    responseExecute = FirebasePerfOkHttpClient.execute(reversoTranslator2.client.newCall(requestBuild4));
                    if (responseExecute.isSuccessful()) {
                        responseBodyBody = responseExecute.body();
                        if (responseBodyBody != null) {
                            if (reversoResponseM106486o.m106461h()) {
                                BuildersKt__Builders_commonKt.m158294d(reversoTranslator2.applicationScope, null, null, new ReversoTranslator$translateOnline$5$1(str5, reversoResponseM106486o, reversoTranslator2, direction3, null), 3, null);
                                return reversoResponseM106486o;
                            }
                            notTranslatableRepository2 = reversoTranslator2.notTranslatableRepository;
                            id2 = WordTranslator.Reverso.getId();
                            reversoTranslator$translateOnline$1.f114968l = reversoResponseM106486o;
                            reversoTranslator$translateOnline$1.f114969m = null;
                            reversoTranslator$translateOnline$1.f114970n = null;
                            reversoTranslator$translateOnline$1.f114973q = 2;
                            if (notTranslatableRepository2.m101310d(str5, direction3, id2, reversoTranslator$translateOnline$1) == objF) {
                                return objF;
                            }
                        }
                    } else if (responseExecute.code() == 404) {
                        notTranslatableRepository = reversoTranslator2.notTranslatableRepository;
                        id = WordTranslator.Reverso.getId();
                        reversoTranslator$translateOnline$1.f114968l = null;
                        reversoTranslator$translateOnline$1.f114969m = null;
                        reversoTranslator$translateOnline$1.f114970n = null;
                        reversoTranslator$translateOnline$1.f114973q = 3;
                        if (notTranslatableRepository.m101310d(str5, direction3, id, reversoTranslator$translateOnline$1) == objF) {
                            return objF;
                        }
                    } else {
                        if (reversoTranslator2.catchStatusException) {
                            throw new ReversoStatusException(responseExecute.code());
                        }
                        LoggerKt.m108355b(new ReversoStatusException(responseExecute.code()), str5);
                    }
                    return null;
                } catch (HttpException e10) {
                    e = e10;
                    str4 = str6;
                    if (ServerImplKt.m106107d(e)) {
                        throw e;
                    }
                    LoggerKt.m108356c(new SmartBookHttpException(e, "ReversoTranslator"), null, 2, null);
                    direction3 = direction2;
                    reversoTranslator2 = reversoTranslator;
                    reversoResponse = null;
                    str5 = str4;
                    if (reversoResponse != null) {
                        return reversoResponse;
                    }
                    if (reversoTranslator2.networkManager.m108359b()) {
                        throw new CheckInternetConnection(null, 1, null);
                    }
                    builderUrl = new Request.Builder().url(INSTANCE.m106497d(direction3, str5, reversoTranslator2.languageStorage));
                    while (r3.hasNext()) {
                        builderUrl.addHeader((String) pair.getFirst(), (String) pair.getSecond());
                    }
                    Request requestBuild5 = builderUrl.build();
                    Intrinsics.m151743i(requestBuild5, "build(...)");
                    responseExecute = FirebasePerfOkHttpClient.execute(reversoTranslator2.client.newCall(requestBuild5));
                    if (responseExecute.isSuccessful()) {
                        responseBodyBody = responseExecute.body();
                        if (responseBodyBody != null) {
                            if (reversoResponseM106486o.m106461h()) {
                                BuildersKt__Builders_commonKt.m158294d(reversoTranslator2.applicationScope, null, null, new ReversoTranslator$translateOnline$5$1(str5, reversoResponseM106486o, reversoTranslator2, direction3, null), 3, null);
                                return reversoResponseM106486o;
                            }
                            notTranslatableRepository2 = reversoTranslator2.notTranslatableRepository;
                            id2 = WordTranslator.Reverso.getId();
                            reversoTranslator$translateOnline$1.f114968l = reversoResponseM106486o;
                            reversoTranslator$translateOnline$1.f114969m = null;
                            reversoTranslator$translateOnline$1.f114970n = null;
                            reversoTranslator$translateOnline$1.f114973q = 2;
                            if (notTranslatableRepository2.m101310d(str5, direction3, id2, reversoTranslator$translateOnline$1) == objF) {
                                return objF;
                            }
                        }
                    } else if (responseExecute.code() == 404) {
                        notTranslatableRepository = reversoTranslator2.notTranslatableRepository;
                        id = WordTranslator.Reverso.getId();
                        reversoTranslator$translateOnline$1.f114968l = null;
                        reversoTranslator$translateOnline$1.f114969m = null;
                        reversoTranslator$translateOnline$1.f114970n = null;
                        reversoTranslator$translateOnline$1.f114973q = 3;
                        if (notTranslatableRepository.m101310d(str5, direction3, id, reversoTranslator$translateOnline$1) == objF) {
                            return objF;
                        }
                    } else {
                        if (reversoTranslator2.catchStatusException) {
                            throw new ReversoStatusException(responseExecute.code());
                        }
                        LoggerKt.m108355b(new ReversoStatusException(responseExecute.code()), str5);
                    }
                    return null;
                }
                str5 = str4;
                if (reversoResponse != null) {
                    return reversoResponse;
                }
                if (reversoTranslator2.networkManager.m108359b()) {
                    throw new CheckInternetConnection(null, 1, null);
                }
                builderUrl = new Request.Builder().url(INSTANCE.m106497d(direction3, str5, reversoTranslator2.languageStorage));
                while (r3.hasNext()) {
                    builderUrl.addHeader((String) pair.getFirst(), (String) pair.getSecond());
                }
                Request requestBuild6 = builderUrl.build();
                Intrinsics.m151743i(requestBuild6, "build(...)");
                responseExecute = FirebasePerfOkHttpClient.execute(reversoTranslator2.client.newCall(requestBuild6));
                if (responseExecute.isSuccessful()) {
                    responseBodyBody = responseExecute.body();
                    if (responseBodyBody != null && (strString = responseBodyBody.string()) != null && (documentM164089a = Jsoup.m164089a(strString)) != null && (reversoResponseM106486o = reversoTranslator2.m106486o(str5, documentM164089a)) != null) {
                        if (reversoResponseM106486o.m106461h()) {
                            BuildersKt__Builders_commonKt.m158294d(reversoTranslator2.applicationScope, null, null, new ReversoTranslator$translateOnline$5$1(str5, reversoResponseM106486o, reversoTranslator2, direction3, null), 3, null);
                            return reversoResponseM106486o;
                        }
                        notTranslatableRepository2 = reversoTranslator2.notTranslatableRepository;
                        id2 = WordTranslator.Reverso.getId();
                        reversoTranslator$translateOnline$1.f114968l = reversoResponseM106486o;
                        reversoTranslator$translateOnline$1.f114969m = null;
                        reversoTranslator$translateOnline$1.f114970n = null;
                        reversoTranslator$translateOnline$1.f114973q = 2;
                        if (notTranslatableRepository2.m101310d(str5, direction3, id2, reversoTranslator$translateOnline$1) == objF) {
                            return objF;
                        }
                    }
                } else if (responseExecute.code() == 404) {
                    notTranslatableRepository = reversoTranslator2.notTranslatableRepository;
                    id = WordTranslator.Reverso.getId();
                    reversoTranslator$translateOnline$1.f114968l = null;
                    reversoTranslator$translateOnline$1.f114969m = null;
                    reversoTranslator$translateOnline$1.f114970n = null;
                    reversoTranslator$translateOnline$1.f114973q = 3;
                    if (notTranslatableRepository.m101310d(str5, direction3, id, reversoTranslator$translateOnline$1) == objF) {
                        return objF;
                    }
                } else {
                    if (reversoTranslator2.catchStatusException) {
                        throw new ReversoStatusException(responseExecute.code());
                    }
                    LoggerKt.m108355b(new ReversoStatusException(responseExecute.code()), str5);
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return null;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public WordTranslator getTranslator() {
        return WordTranslator.Reverso;
    }
}
