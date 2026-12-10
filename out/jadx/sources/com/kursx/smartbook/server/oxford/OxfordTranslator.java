package com.kursx.smartbook.server.oxford;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.json.C13832nb;
import com.json.C14330zk;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.ExtensionsKt;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.TranslationUseCase;
import com.kursx.smartbook.server.exception.CheckInternetConnection;
import com.kursx.smartbook.server.exception.NotSubscribedException;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Field;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-BC\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ6\u0010\u001f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001bH\u0096@¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010+¨\u0006."}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordTranslator;", "Lcom/kursx/smartbook/server/TranslationUseCase;", "Lcom/kursx/smartbook/server/oxford/OxfordResponse;", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "translationRepository", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "Lcom/kursx/smartbook/entities/WordTranslator;", "g", "()Lcom/kursx/smartbook/entities/WordTranslator;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "", "text", "book", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "c", "Lcom/kursx/smartbook/server/Server;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/NetworkManager;", "e", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "f", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "h", "Companion", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OxfordTranslator implements TranslationUseCase<OxfordResponse> {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    private static boolean f114867i;

    /* JADX INFO: renamed from: j */
    private static final Gson f114868j;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final OfflineTranslationRepository translationRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordTranslator$Companion;", "", "<init>", "()V", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "a", "()Lcom/google/gson/Gson;", "", "notSubscribedExceptionShown", "Z", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Gson m106414a() {
            return OxfordTranslator.f114868j;
        }
    }

    static {
        Gson gsonM87112b = new GsonBuilder().m87114e(new FieldNamingStrategy() { // from class: com.kursx.smartbook.server.oxford.j
            @Override // com.google.gson.FieldNamingStrategy
            /* JADX INFO: renamed from: a */
            public final String mo87062a(Field field) {
                return OxfordTranslator.m106412f(field);
            }
        }).m87112b();
        Intrinsics.m151743i(gsonM87112b, "create(...)");
        f114868j = gsonM87112b;
    }

    public OxfordTranslator(CoroutineScope applicationScope, OfflineTranslationRepository translationRepository, Server server, NetworkManager networkManager, PurchasesChecker purchasesChecker, Preferences preferences, EncrDataImpl encrData) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(translationRepository, "translationRepository");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(encrData, "encrData");
        this.applicationScope = applicationScope;
        this.translationRepository = translationRepository;
        this.server = server;
        this.networkManager = networkManager;
        this.purchasesChecker = purchasesChecker;
        this.preferences = preferences;
        this.encrData = encrData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: f */
    public static final String m106412f(Field field) {
        String name = field.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1912320372:
                    if (name.equals("lexicalEntries")) {
                        return DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B;
                    }
                    break;
                case -1591573360:
                    if (name.equals("entries")) {
                        return "c";
                    }
                    break;
                case -1382189696:
                    if (name.equals("definitions")) {
                        return C13832nb.f102296q;
                    }
                    break;
                case -1302711678:
                    if (name.equals("lexicalCategory")) {
                        return DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D;
                    }
                    break;
                case -1225497630:
                    if (name.equals("translations")) {
                        return "g";
                    }
                    break;
                case -905948539:
                    if (name.equals("senses")) {
                        return "f";
                    }
                    break;
                case -593086246:
                    if (name.equals("phrases")) {
                        return TtmlNode.TAG_P;
                    }
                    break;
                case -234143987:
                    if (name.equals("dialects")) {
                        return "l";
                    }
                    break;
                case 3355:
                    if (name.equals("id")) {
                        return "j";
                    }
                    break;
                case 3556653:
                    if (name.equals("text")) {
                        return "i";
                    }
                    break;
                case 187771506:
                    if (name.equals("audioFile")) {
                        return CampaignEx.JSON_KEY_AD_K;
                    }
                    break;
                case 516579525:
                    if (name.equals("subsenses")) {
                        return "s";
                    }
                    break;
                case 720539194:
                    if (name.equals("phoneticSpelling")) {
                        return "m";
                    }
                    break;
                case 1027723198:
                    if (name.equals("pronunciations")) {
                        return "e";
                    }
                    break;
                case 1097546742:
                    if (name.equals("results")) {
                        return "a";
                    }
                    break;
                case 1138617629:
                    if (name.equals("phrasalVerbs")) {
                        return "o";
                    }
                    break;
                case 1828602840:
                    if (name.equals("synonyms")) {
                        return "r";
                    }
                    break;
                case 1831209183:
                    if (name.equals("etymologies")) {
                        return CampaignEx.JSON_KEY_AD_Q;
                    }
                    break;
                case 1937579081:
                    if (name.equals("examples")) {
                        return "h";
                    }
                    break;
            }
        }
        return field.getName();
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: a */
    public boolean mo106149a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return ExtensionsKt.m106055b(WordTranslator.Oxford).mo106362a(direction);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x026d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0274  */
    /* JADX WARN: Code duplicated, block: B:114:0x0277  */
    /* JADX WARN: Code duplicated, block: B:115:0x027c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0281  */
    /* JADX WARN: Code duplicated, block: B:119:0x0284  */
    /* JADX WARN: Code duplicated, block: B:121:0x0287  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:48:0x0119  */
    /* JADX WARN: Code duplicated, block: B:62:0x016b  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: b */
    public Object mo106015b(String str, Direction direction, String str2, String str3, Continuation continuation) throws CheckInternetConnection {
        OxfordTranslator$translate$1 oxfordTranslator$translate$1;
        boolean zAfter;
        boolean z2;
        boolean z3;
        String str4;
        String str5;
        Direction direction2;
        OxfordTranslator oxfordTranslator;
        boolean z4;
        boolean z5;
        boolean z6;
        String subscriptionEnd;
        String email;
        Direction direction3;
        List list;
        ServerTranslation serverTranslation;
        TranslationResponse translationResponseM106111b;
        OxfordResponse oxfordResponse;
        if (continuation instanceof OxfordTranslator$translate$1) {
            oxfordTranslator$translate$1 = (OxfordTranslator$translate$1) continuation;
            int i3 = oxfordTranslator$translate$1.f114903s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                oxfordTranslator$translate$1.f114903s = i3 - Integer.MIN_VALUE;
            } else {
                oxfordTranslator$translate$1 = new OxfordTranslator$translate$1(this, continuation);
            }
        } else {
            oxfordTranslator$translate$1 = new OxfordTranslator$translate$1(this, continuation);
        }
        OxfordTranslator$translate$1 oxfordTranslator$translate$2 = oxfordTranslator$translate$1;
        Object objM101319f = oxfordTranslator$translate$2.f114901q;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = oxfordTranslator$translate$2.f114903s;
        if (i4 != 0) {
            if (i4 == 1) {
                String str6 = (String) oxfordTranslator$translate$2.f114900p;
                String str7 = (String) oxfordTranslator$translate$2.f114899o;
                Direction direction4 = (Direction) oxfordTranslator$translate$2.f114898n;
                str = (String) oxfordTranslator$translate$2.f114897m;
                OxfordTranslator oxfordTranslator2 = (OxfordTranslator) oxfordTranslator$translate$2.f114896l;
                ResultKt.m150695b(objM101319f);
                str4 = str7;
                str5 = str6;
                direction2 = direction4;
                oxfordTranslator = oxfordTranslator2;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                direction3 = (Direction) oxfordTranslator$translate$2.f114897m;
                oxfordTranslator = (OxfordTranslator) oxfordTranslator$translate$2.f114896l;
                ResultKt.m150695b(objM101319f);
            }
            list = (List) objM101319f;
            if (list != null) {
                serverTranslation = (ServerTranslation) CollectionsKt.m151152w0(list);
            } else {
                serverTranslation = null;
            }
            if (serverTranslation != null) {
                translationResponseM106111b = serverTranslation.m106111b();
            } else {
                translationResponseM106111b = null;
            }
            if (translationResponseM106111b instanceof OxfordResponse) {
                oxfordResponse = (OxfordResponse) translationResponseM106111b;
            } else {
                oxfordResponse = null;
            }
            if (oxfordResponse != null) {
                BuildersKt__Builders_commonKt.m158294d(oxfordTranslator.applicationScope, null, null, new OxfordTranslator$translate$2(oxfordTranslator, serverTranslation, direction3, null), 3, null);
            }
            return oxfordResponse;
        }
        ResultKt.m150695b(objM101319f);
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        Profile profile = purchasesChecker.getProfile();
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
            final EncrDataImpl encrDataImplMo108403b = purchasesChecker.mo108403b();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.oxford.OxfordTranslator$translate$$inlined$isPremium$1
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
                final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.oxford.OxfordTranslator$translate$$inlined$isPremium$2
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
                    final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.oxford.OxfordTranslator$translate$$inlined$isPremium$3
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
                        final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.mo108403b();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.oxford.OxfordTranslator$translate$$inlined$isPremium$4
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
            if (product5 == product6 && purchasesChecker.mo108407f().m108431m()) {
                z5 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.oxford.OxfordTranslator$translate$$inlined$isPremium$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.mo108403b().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                    z5 = true;
                } else {
                    final Profile profile2 = purchasesChecker.getProfile();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.oxford.OxfordTranslator$translate$$inlined$isPremium$6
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
                if (product7 == product6 && purchasesChecker.mo108407f().m108431m()) {
                    z6 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.oxford.OxfordTranslator$translate$$inlined$isPremium$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.mo108403b().m108259n(product7).invoke(purchasesChecker)).booleanValue()) {
                        z6 = true;
                    } else {
                        final Profile profile3 = purchasesChecker.getProfile();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.oxford.OxfordTranslator$translate$$inlined$isPremium$8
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
            final Product product8 = Product.OXFORD;
            if (product8 != Product.OFFLINE || !purchasesChecker2.mo108407f().m108431m()) {
                final EncrDataImpl encrDataImplMo108403b7 = purchasesChecker2.mo108403b();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.oxford.OxfordTranslator$translate$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
                    }
                }.invoke(purchasesChecker2)).booleanValue() && !((Boolean) purchasesChecker2.mo108403b().m108259n(product8).invoke(purchasesChecker2)).booleanValue()) {
                    final Profile profile4 = purchasesChecker2.getProfile();
                    z4 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.oxford.OxfordTranslator$translate$$inlined$hasAccess$2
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
                if (f114867i) {
                    this.encrData.m108253h(null);
                }
                f114867i = true;
                throw NotSubscribedException.f114761b;
            }
        }
        OfflineTranslationRepository offlineTranslationRepository = this.translationRepository;
        oxfordTranslator$translate$2.f114896l = this;
        oxfordTranslator$translate$2.f114897m = str;
        oxfordTranslator$translate$2.f114898n = direction;
        oxfordTranslator$translate$2.f114899o = str2;
        oxfordTranslator$translate$2.f114900p = str3;
        oxfordTranslator$translate$2.f114903s = 1;
        objM101319f = offlineTranslationRepository.m101319f(str, direction, oxfordTranslator$translate$2);
        if (objM101319f == objF) {
            return objF;
        }
        str4 = str2;
        str5 = str3;
        direction2 = direction;
        oxfordTranslator = this;
        String str8 = (String) objM101319f;
        OxfordResponse oxfordResponse2 = str8 != null ? (OxfordResponse) f114868j.m87082m(str8, OxfordResponse.class) : null;
        if (oxfordResponse2 != null) {
            return oxfordResponse2;
        }
        if (!oxfordTranslator.networkManager.m108359b()) {
            throw new CheckInternetConnection(null, 1, null);
        }
        Server server = oxfordTranslator.server;
        WordTranslator wordTranslator = WordTranslator.Oxford;
        List listE = CollectionsKt.m151033e(str);
        oxfordTranslator$translate$2.f114896l = oxfordTranslator;
        oxfordTranslator$translate$2.f114897m = direction2;
        oxfordTranslator$translate$2.f114898n = null;
        oxfordTranslator$translate$2.f114899o = null;
        oxfordTranslator$translate$2.f114900p = null;
        oxfordTranslator$translate$2.f114903s = 2;
        objM101319f = server.mo106077e(wordTranslator, direction2, listE, str4, str5, oxfordTranslator$translate$2);
        if (objM101319f == objF) {
            return objF;
        }
        direction3 = direction2;
        list = (List) objM101319f;
        if (list != null) {
            serverTranslation = (ServerTranslation) CollectionsKt.m151152w0(list);
        } else {
            serverTranslation = null;
        }
        if (serverTranslation != null) {
            translationResponseM106111b = serverTranslation.m106111b();
        } else {
            translationResponseM106111b = null;
        }
        if (translationResponseM106111b instanceof OxfordResponse) {
            oxfordResponse = (OxfordResponse) translationResponseM106111b;
        } else {
            oxfordResponse = null;
        }
        if (oxfordResponse != null) {
            BuildersKt__Builders_commonKt.m158294d(oxfordTranslator.applicationScope, null, null, new OxfordTranslator$translate$2(oxfordTranslator, serverTranslation, direction3, null), 3, null);
        }
        return oxfordResponse;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public WordTranslator getTranslator() {
        return WordTranslator.Oxford;
    }
}
