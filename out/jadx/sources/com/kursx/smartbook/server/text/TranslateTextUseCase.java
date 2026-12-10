package com.kursx.smartbook.server.text;

import com.json.C14330zk;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.server.ExtensionsKt;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.TranslationUseCase;
import com.kursx.smartbook.server.exception.CheckInternetConnection;
import com.kursx.smartbook.server.exception.NotSubscribedException;
import com.kursx.smartbook.server.usecase.OfflineTranslationResponseUseCase;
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
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00018BY\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ6\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010\u001fH\u0096@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, m150671d2 = {"Lcom/kursx/smartbook/server/text/TranslateTextUseCase;", "Lcom/kursx/smartbook/server/TranslationUseCase;", "Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/entities/Translator;", "translator", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "offlineTranslationRepository", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "textTranslationRepository", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "", "temporaryTranslation", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/server/usecase/OfflineTranslationResponseUseCase;", "offlineTranslationResponse", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/entities/Translator;Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/database/repository/TextTranslationRepository;Lcom/kursx/smartbook/shared/PurchasesChecker;ZLcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/server/usecase/OfflineTranslationResponseUseCase;)V", "type", "()Lcom/kursx/smartbook/entities/Translator;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "", "text", "book", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/entities/Translator;", "c", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/server/Server;", "e", "Lcom/kursx/smartbook/shared/NetworkManager;", "f", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "g", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "h", "Z", "i", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "j", "Lcom/kursx/smartbook/server/usecase/OfflineTranslationResponseUseCase;", CampaignEx.JSON_KEY_AD_K, "Companion", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TranslateTextUseCase implements TranslationUseCase<TextTranslationResponse> {

    /* JADX INFO: renamed from: l */
    private static boolean f115010l;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Translator translator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final OfflineTranslationRepository offlineTranslationRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TextTranslationRepository textTranslationRepository;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final boolean temporaryTranslation;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final OfflineTranslationResponseUseCase offlineTranslationResponse;

    public TranslateTextUseCase(CoroutineScope applicationScope, Translator translator, OfflineTranslationRepository offlineTranslationRepository, Server server, NetworkManager networkManager, TextTranslationRepository textTranslationRepository, PurchasesChecker purchasesChecker, boolean z2, EncrDataImpl encrData, OfflineTranslationResponseUseCase offlineTranslationResponse) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(offlineTranslationRepository, "offlineTranslationRepository");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(textTranslationRepository, "textTranslationRepository");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(offlineTranslationResponse, "offlineTranslationResponse");
        this.applicationScope = applicationScope;
        this.translator = translator;
        this.offlineTranslationRepository = offlineTranslationRepository;
        this.server = server;
        this.networkManager = networkManager;
        this.textTranslationRepository = textTranslationRepository;
        this.purchasesChecker = purchasesChecker;
        this.temporaryTranslation = z2;
        this.encrData = encrData;
        this.offlineTranslationResponse = offlineTranslationResponse;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: a */
    public boolean mo106149a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return ExtensionsKt.m106055b(this.translator).mo106362a(direction);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x011c  */
    /* JADX WARN: Code duplicated, block: B:63:0x018c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0194  */
    /* JADX WARN: Code duplicated, block: B:66:0x0197  */
    /* JADX WARN: Code duplicated, block: B:67:0x019c  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: b */
    public Object mo106015b(String str, Direction direction, String str2, String str3, Continuation continuation) throws CheckInternetConnection {
        TranslateTextUseCase$translate$1 translateTextUseCase$translate$1;
        String str4;
        String str5;
        boolean z2;
        TranslateTextUseCase translateTextUseCase;
        boolean zAfter;
        boolean z3;
        String subscriptionEnd;
        String email;
        String str6;
        Direction direction2;
        boolean z4;
        TranslateTextUseCase translateTextUseCase2;
        List list;
        ServerTranslation serverTranslation;
        TranslationResponse translationResponseM106111b;
        TextTranslationResponse textTranslationResponse;
        String str7 = str;
        Direction direction3 = direction;
        if (continuation instanceof TranslateTextUseCase$translate$1) {
            translateTextUseCase$translate$1 = (TranslateTextUseCase$translate$1) continuation;
            int i3 = translateTextUseCase$translate$1.f115037t;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                translateTextUseCase$translate$1.f115037t = i3 - Integer.MIN_VALUE;
            } else {
                translateTextUseCase$translate$1 = new TranslateTextUseCase$translate$1(this, continuation);
            }
        } else {
            translateTextUseCase$translate$1 = new TranslateTextUseCase$translate$1(this, continuation);
        }
        TranslateTextUseCase$translate$1 translateTextUseCase$translate$2 = translateTextUseCase$translate$1;
        Object objMo106077e = translateTextUseCase$translate$2.f115035r;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = translateTextUseCase$translate$2.f115037t;
        if (i4 != 0) {
            if (i4 == 1) {
                boolean z5 = translateTextUseCase$translate$2.f115034q;
                String str8 = (String) translateTextUseCase$translate$2.f115033p;
                String str9 = (String) translateTextUseCase$translate$2.f115032o;
                Direction direction4 = (Direction) translateTextUseCase$translate$2.f115031n;
                String str10 = (String) translateTextUseCase$translate$2.f115030m;
                TranslateTextUseCase translateTextUseCase3 = (TranslateTextUseCase) translateTextUseCase$translate$2.f115029l;
                ResultKt.m150695b(objMo106077e);
                z2 = z5;
                str7 = str10;
                translateTextUseCase = translateTextUseCase3;
                str5 = str8;
                str4 = str9;
                direction3 = direction4;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z6 = translateTextUseCase$translate$2.f115034q;
                Direction direction5 = (Direction) translateTextUseCase$translate$2.f115031n;
                String str11 = (String) translateTextUseCase$translate$2.f115030m;
                TranslateTextUseCase translateTextUseCase4 = (TranslateTextUseCase) translateTextUseCase$translate$2.f115029l;
                ResultKt.m150695b(objMo106077e);
                direction2 = direction5;
                str6 = str11;
                translateTextUseCase2 = translateTextUseCase4;
                z4 = z6;
            }
            list = (List) objMo106077e;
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
            textTranslationResponse = translationResponseM106111b instanceof TextTranslationResponse ? (TextTranslationResponse) translationResponseM106111b : null;
            if (serverTranslation != null && textTranslationResponse != null) {
                textTranslationResponse.m106520f(Translator.INSTANCE.m102627a(serverTranslation.getTranslator()));
            }
            if (serverTranslation != null) {
                BuildersKt__Builders_commonKt.m158294d(translateTextUseCase2.applicationScope, null, null, new TranslateTextUseCase$translate$2(z4, translateTextUseCase2, serverTranslation, direction2, str6, null), 3, null);
            }
            return textTranslationResponse;
        }
        ResultKt.m150695b(objMo106077e);
        if (this.translator != TextTranslator.Text) {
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
            if (!zAfter) {
                final Product product = Product.SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b = purchasesChecker.mo108403b();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.text.TranslateTextUseCase$translate$$inlined$isSubscribed$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.mo108403b();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.text.TranslateTextUseCase$translate$$inlined$isSubscribed$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.mo108403b();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.text.TranslateTextUseCase$translate$$inlined$isSubscribed$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.mo108403b();
                            z3 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.text.TranslateTextUseCase$translate$$inlined$isSubscribed$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue();
                        }
                    }
                }
            }
            if (!z3) {
                if (f115010l) {
                    this.encrData.m108252g(TextTranslator.Text.getId());
                }
                f115010l = true;
                throw NotSubscribedException.f114761b;
            }
        }
        boolean zM101065h = StringUtil.f107087a.m101065h(str7);
        OfflineTranslationResponseUseCase offlineTranslationResponseUseCase = this.offlineTranslationResponse;
        Translator translator = this.translator;
        translateTextUseCase$translate$2.f115029l = this;
        translateTextUseCase$translate$2.f115030m = str7;
        translateTextUseCase$translate$2.f115031n = direction3;
        str4 = str2;
        translateTextUseCase$translate$2.f115032o = str4;
        str5 = str3;
        translateTextUseCase$translate$2.f115033p = str5;
        translateTextUseCase$translate$2.f115034q = zM101065h;
        translateTextUseCase$translate$2.f115037t = 1;
        Object objMo2346z = offlineTranslationResponseUseCase.mo2346z(str7, direction3, translator, translateTextUseCase$translate$2);
        if (objMo2346z == objF) {
            return objF;
        }
        z2 = zM101065h;
        translateTextUseCase = this;
        objMo106077e = objMo2346z;
        TextTranslationResponse textTranslationResponse2 = (TextTranslationResponse) objMo106077e;
        if (textTranslationResponse2 != null) {
            return textTranslationResponse2;
        }
        if (!translateTextUseCase.networkManager.m108359b()) {
            throw new CheckInternetConnection(null, 1, null);
        }
        Server server = translateTextUseCase.server;
        Translator translator2 = translateTextUseCase.translator;
        List listE = CollectionsKt.m151033e(str7);
        translateTextUseCase$translate$2.f115029l = translateTextUseCase;
        translateTextUseCase$translate$2.f115030m = str7;
        translateTextUseCase$translate$2.f115031n = direction3;
        translateTextUseCase$translate$2.f115032o = null;
        translateTextUseCase$translate$2.f115033p = null;
        translateTextUseCase$translate$2.f115034q = z2;
        translateTextUseCase$translate$2.f115037t = 2;
        objMo106077e = server.mo106077e(translator2, direction3, listE, str4, str5, translateTextUseCase$translate$2);
        if (objMo106077e == objF) {
            return objF;
        }
        str6 = str7;
        direction2 = direction3;
        z4 = z2;
        translateTextUseCase2 = translateTextUseCase;
        list = (List) objMo106077e;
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
        if (translationResponseM106111b instanceof TextTranslationResponse) {
        }
        if (serverTranslation != null) {
            textTranslationResponse.m106520f(Translator.INSTANCE.m102627a(serverTranslation.getTranslator()));
        }
        if (serverTranslation != null) {
            BuildersKt__Builders_commonKt.m158294d(translateTextUseCase2.applicationScope, null, null, new TranslateTextUseCase$translate$2(z4, translateTextUseCase2, serverTranslation, direction2, str6, null), 3, null);
        }
        return textTranslationResponse;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: type, reason: from getter */
    public Translator getTranslator() {
        return this.translator;
    }
}
