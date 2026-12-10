package com.kursx.smartbook.server.google;

import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslationEntity;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.exception.CheckInternetConnection;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/server/google/GoogleTextTranslator;", "", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/server/google/GoogleJsonTranslationReceiver;", "receiveGoogleTranslation", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "textTranslationRepository", "<init>", "(Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/server/google/GoogleJsonTranslationReceiver;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/database/repository/TextTranslationRepository;)V", "", "text", "Lcom/kursx/smartbook/entities/Direction;", "direction", "Lcom/kursx/smartbook/server/ServerTranslation;", "a", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/shared/NetworkManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/server/google/GoogleJsonTranslationReceiver;", "c", "Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GoogleTextTranslator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final GoogleJsonTranslationReceiver receiveGoogleTranslation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TextTranslationRepository textTranslationRepository;

    public GoogleTextTranslator(NetworkManager networkManager, GoogleJsonTranslationReceiver receiveGoogleTranslation, PurchasesChecker purchasesChecker, TextTranslationRepository textTranslationRepository) {
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(receiveGoogleTranslation, "receiveGoogleTranslation");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(textTranslationRepository, "textTranslationRepository");
        this.networkManager = networkManager;
        this.receiveGoogleTranslation = receiveGoogleTranslation;
        this.purchasesChecker = purchasesChecker;
        this.textTranslationRepository = textTranslationRepository;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:48:0x0108  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m106314a(String str, Direction direction, Continuation continuation) throws NoSuchAlgorithmException, CheckInternetConnection {
        GoogleTextTranslator$translate$1 googleTextTranslator$translate$1;
        boolean zAfter;
        boolean z2;
        String subscriptionEnd;
        String email;
        TextTranslationEntity textTranslationEntity;
        String str2;
        String strM106313c;
        if (continuation instanceof GoogleTextTranslator$translate$1) {
            googleTextTranslator$translate$1 = (GoogleTextTranslator$translate$1) continuation;
            int i3 = googleTextTranslator$translate$1.f114796o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                googleTextTranslator$translate$1.f114796o = i3 - Integer.MIN_VALUE;
            } else {
                googleTextTranslator$translate$1 = new GoogleTextTranslator$translate$1(this, continuation);
            }
        } else {
            googleTextTranslator$translate$1 = new GoogleTextTranslator$translate$1(this, continuation);
        }
        Object objInvoke = googleTextTranslator$translate$1.f114794m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = googleTextTranslator$translate$1.f114796o;
        if (i4 == 0) {
            ResultKt.m150695b(objInvoke);
            if (this.networkManager.m108359b()) {
                GoogleJsonTranslationReceiver googleJsonTranslationReceiver = this.receiveGoogleTranslation;
                googleTextTranslator$translate$1.f114793l = str;
                googleTextTranslator$translate$1.f114796o = 2;
                objInvoke = googleJsonTranslationReceiver.invoke(str, direction, googleTextTranslator$translate$1);
                if (objInvoke == objF) {
                    return objF;
                }
                str2 = (String) objInvoke;
                return str2 != null ? null : null;
            }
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
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.google.GoogleTextTranslator$translate$$inlined$isSubscribed$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.mo108403b();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.google.GoogleTextTranslator$translate$$inlined$isSubscribed$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.mo108403b();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.google.GoogleTextTranslator$translate$$inlined$isSubscribed$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.mo108403b();
                            z2 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.google.GoogleTextTranslator$translate$$inlined$isSubscribed$4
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
            if (z2) {
                TextTranslationRepository textTranslationRepository = this.textTranslationRepository;
                String id = TextTranslator.Text.getId();
                googleTextTranslator$translate$1.f114793l = str;
                googleTextTranslator$translate$1.f114796o = 1;
                objInvoke = textTranslationRepository.m101330c(str, direction, id, googleTextTranslator$translate$1);
                if (objInvoke == objF) {
                    return objF;
                }
                textTranslationEntity = (TextTranslationEntity) objInvoke;
                if (textTranslationEntity != null) {
                    return new ServerTranslation(str, textTranslationEntity.getTranslation());
                }
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) googleTextTranslator$translate$1.f114793l;
                ResultKt.m150695b(objInvoke);
                str2 = (String) objInvoke;
                if (str2 != null || (strM106313c = new GoogleResponseWrapper(str, str2).m106313c()) == null || Intrinsics.m151739e(strM106313c, str)) {
                    return null;
                }
                return new ServerTranslation(str, strM106313c);
            }
            str = (String) googleTextTranslator$translate$1.f114793l;
            ResultKt.m150695b(objInvoke);
            textTranslationEntity = (TextTranslationEntity) objInvoke;
            if (textTranslationEntity != null) {
                return new ServerTranslation(str, textTranslationEntity.getTranslation());
            }
        }
        throw new CheckInternetConnection(null, 1, null);
    }
}
