package com.kursx.smartbook.server.p220ai;

import com.json.C14330zk;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.prefs.Preferences;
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

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J6\u0010\u001c\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, m150671d2 = {"Lcom/kursx/smartbook/server/ai/AiWordTranslator;", "Lcom/kursx/smartbook/server/TranslationUseCase;", "Lcom/kursx/smartbook/server/ai/AiResponse;", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/entities/WordTranslator;", "translator", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "<init>", "(Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/entities/WordTranslator;Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "c", "()Lcom/kursx/smartbook/entities/WordTranslator;", "", "text", "book", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/Server;", "Lcom/kursx/smartbook/shared/NetworkManager;", "Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/PurchasesChecker;", "e", "Lcom/kursx/smartbook/entities/WordTranslator;", "f", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "g", "Companion", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AiWordTranslator implements TranslationUseCase<AiResponse> {

    /* JADX INFO: renamed from: h */
    private static boolean f114664h;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final WordTranslator translator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    public AiWordTranslator(Server server, NetworkManager networkManager, Preferences prefs, PurchasesChecker purchasesChecker, WordTranslator translator, EncrDataImpl encrData) {
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(encrData, "encrData");
        this.server = server;
        this.networkManager = networkManager;
        this.prefs = prefs;
        this.purchasesChecker = purchasesChecker;
        this.translator = translator;
        this.encrData = encrData;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: a */
    public boolean mo106149a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00df  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: b */
    public Object mo106015b(String str, Direction direction, String str2, String str3, Continuation continuation) throws CheckInternetConnection {
        AiWordTranslator$translate$1 aiWordTranslator$translate$1;
        boolean zAfter;
        boolean z2;
        String str4;
        AiWordTranslator aiWordTranslator;
        String subscriptionEnd;
        String email;
        ServerTranslation serverTranslation;
        if (continuation instanceof AiWordTranslator$translate$1) {
            aiWordTranslator$translate$1 = (AiWordTranslator$translate$1) continuation;
            int i3 = aiWordTranslator$translate$1.f114682o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aiWordTranslator$translate$1.f114682o = i3 - Integer.MIN_VALUE;
            } else {
                aiWordTranslator$translate$1 = new AiWordTranslator$translate$1(this, continuation);
            }
        } else {
            aiWordTranslator$translate$1 = new AiWordTranslator$translate$1(this, continuation);
        }
        AiWordTranslator$translate$1 aiWordTranslator$translate$2 = aiWordTranslator$translate$1;
        Object objMo106077e = aiWordTranslator$translate$2.f114680m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aiWordTranslator$translate$2.f114682o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo106077e);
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
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ai.AiWordTranslator$translate$$inlined$isSubscribed$1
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
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ai.AiWordTranslator$translate$$inlined$isSubscribed$2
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
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ai.AiWordTranslator$translate$$inlined$isSubscribed$3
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
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ai.AiWordTranslator$translate$$inlined$isSubscribed$4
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
            if (!z2) {
                if (f114664h) {
                    this.encrData.m108253h(null);
                }
                f114664h = true;
                throw NotSubscribedException.f114761b;
            }
            if (!this.networkManager.m108359b()) {
                throw new CheckInternetConnection(null, 1, null);
            }
            Server server = this.server;
            WordTranslator wordTranslatorType = type();
            List listE = CollectionsKt.m151033e(str);
            if (str3 != null) {
                if (!(str3.length() < 3000)) {
                    str3 = null;
                }
                str4 = str3;
            } else {
                str4 = null;
            }
            aiWordTranslator$translate$2.f114679l = this;
            aiWordTranslator$translate$2.f114682o = 1;
            objMo106077e = server.mo106077e(wordTranslatorType, direction, listE, str2, str4, aiWordTranslator$translate$2);
            if (objMo106077e == objF) {
                return objF;
            }
            aiWordTranslator = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aiWordTranslator = (AiWordTranslator) aiWordTranslator$translate$2.f114679l;
            ResultKt.m150695b(objMo106077e);
        }
        List list = (List) objMo106077e;
        TranslationResponse translationResponseM106111b = (list == null || (serverTranslation = (ServerTranslation) CollectionsKt.m151152w0(list)) == null) ? null : serverTranslation.m106111b();
        AiResponse aiResponse = translationResponseM106111b instanceof AiResponse ? (AiResponse) translationResponseM106111b : null;
        if (aiResponse != null) {
            aiResponse.m106159j(aiWordTranslator.type());
        }
        return aiResponse;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
    public WordTranslator type() {
        return this.translator;
    }
}
