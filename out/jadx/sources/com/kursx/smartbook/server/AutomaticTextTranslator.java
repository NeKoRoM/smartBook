package com.kursx.smartbook.server;

import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslationEntity;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.exception.NotSubscribedException;
import com.kursx.smartbook.server.text.TextTranslationResponse;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LanguageStorage;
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
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001.B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J6\u0010\u001c\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!JJ\u0010$\u001a\u0004\u0018\u00010\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H¦@¢\u0006\u0004\b$\u0010%J\"\u0010\u001f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0084@¢\u0006\u0004\b\u001f\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010)R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010+R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010,R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010-¨\u0006/"}, m150671d2 = {"Lcom/kursx/smartbook/server/AutomaticTextTranslator;", "Lcom/kursx/smartbook/server/TranslationUseCase;", "Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "textTranslationRepository", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "<init>", "(Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/database/repository/TextTranslationRepository;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "g", "(Lcom/kursx/smartbook/entities/Direction;)Ljava/lang/String;", "text", "book", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lretrofit2/HttpException;", "e", "f", "(Lretrofit2/HttpException;)Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "token", "model", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/kursx/smartbook/shared/NetworkManager;", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "Lcom/kursx/smartbook/shared/LanguageStorage;", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "Companion", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class AutomaticTextTranslator implements TranslationUseCase<TextTranslationResponse> {

    /* JADX INFO: renamed from: h */
    private static boolean f114416h;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TextTranslationRepository textTranslationRepository;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final LanguageStorage languageStorage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    public AutomaticTextTranslator(NetworkManager networkManager, Preferences prefs, PurchasesChecker purchasesChecker, TextTranslationRepository textTranslationRepository, LanguageStorage languageStorage, EncrDataImpl encrData) {
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(textTranslationRepository, "textTranslationRepository");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(encrData, "encrData");
        this.networkManager = networkManager;
        this.prefs = prefs;
        this.purchasesChecker = purchasesChecker;
        this.textTranslationRepository = textTranslationRepository;
        this.languageStorage = languageStorage;
        this.encrData = encrData;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 4901. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: h */
    static /* synthetic */ java.lang.Object m106014h(com.kursx.smartbook.server.AutomaticTextTranslator r18, java.lang.String r19, com.kursx.smartbook.entities.Direction r20, java.lang.String r21, java.lang.String r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instruction units count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.server.AutomaticTextTranslator.m106014h(com.kursx.smartbook.server.AutomaticTextTranslator, java.lang.String, com.kursx.smartbook.entities.Direction, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: b */
    public Object mo106015b(String str, Direction direction, String str2, String str3, Continuation continuation) {
        return m106014h(this, str, direction, str2, str3, continuation);
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo106016c(String str, String str2, String str3, Direction direction, String str4, String str5, Continuation continuation);

    /* JADX WARN: Code duplicated, block: B:26:0x00a1  */
    /* JADX INFO: renamed from: d */
    protected final void m106017d() {
        boolean zAfter;
        boolean z2;
        String subscriptionEnd;
        String email;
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
            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.AutomaticTextTranslator$checkSubscription$$inlined$isSubscribed$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.mo108403b();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.AutomaticTextTranslator$checkSubscription$$inlined$isSubscribed$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.mo108403b();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.AutomaticTextTranslator$checkSubscription$$inlined$isSubscribed$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.mo108403b();
                        z2 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.AutomaticTextTranslator$checkSubscription$$inlined$isSubscribed$4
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
            return;
        }
        if (f114416h) {
            this.encrData.m108250e(null);
        }
        f114416h = true;
        throw NotSubscribedException.f114761b;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    protected final Object m106018e(String str, Direction direction, Continuation continuation) throws NoSuchAlgorithmException {
        AutomaticTextTranslator$findOfflineTranslation$1 automaticTextTranslator$findOfflineTranslation$1;
        boolean zAfter;
        boolean z2;
        AutomaticTextTranslator automaticTextTranslator;
        String subscriptionEnd;
        String email;
        if (continuation instanceof AutomaticTextTranslator$findOfflineTranslation$1) {
            automaticTextTranslator$findOfflineTranslation$1 = (AutomaticTextTranslator$findOfflineTranslation$1) continuation;
            int i3 = automaticTextTranslator$findOfflineTranslation$1.f114442o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                automaticTextTranslator$findOfflineTranslation$1.f114442o = i3 - Integer.MIN_VALUE;
            } else {
                automaticTextTranslator$findOfflineTranslation$1 = new AutomaticTextTranslator$findOfflineTranslation$1(this, continuation);
            }
        } else {
            automaticTextTranslator$findOfflineTranslation$1 = new AutomaticTextTranslator$findOfflineTranslation$1(this, continuation);
        }
        Object objM101330c = automaticTextTranslator$findOfflineTranslation$1.f114440m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = automaticTextTranslator$findOfflineTranslation$1.f114442o;
        if (i4 == 0) {
            ResultKt.m150695b(objM101330c);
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
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.AutomaticTextTranslator$findOfflineTranslation$$inlined$isSubscribed$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.mo108403b();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.AutomaticTextTranslator$findOfflineTranslation$$inlined$isSubscribed$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.mo108403b();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.AutomaticTextTranslator$findOfflineTranslation$$inlined$isSubscribed$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.mo108403b();
                            z2 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.AutomaticTextTranslator$findOfflineTranslation$$inlined$isSubscribed$4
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
            if (!z2) {
                return null;
            }
            TextTranslationRepository textTranslationRepository = this.textTranslationRepository;
            String id = getTranslator().getId();
            automaticTextTranslator$findOfflineTranslation$1.f114439l = this;
            automaticTextTranslator$findOfflineTranslation$1.f114442o = 1;
            objM101330c = textTranslationRepository.m101330c(str, direction, id, automaticTextTranslator$findOfflineTranslation$1);
            if (objM101330c == objF) {
                return objF;
            }
            automaticTextTranslator = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            automaticTextTranslator = (AutomaticTextTranslator) automaticTextTranslator$findOfflineTranslation$1.f114439l;
            ResultKt.m150695b(objM101330c);
        }
        TextTranslationEntity textTranslationEntity = (TextTranslationEntity) objM101330c;
        if (textTranslationEntity == null) {
            return null;
        }
        String translation = textTranslationEntity.getTranslation();
        Translator translatorType = automaticTextTranslator.getTranslator();
        Intrinsics.m151742h(translatorType, "null cannot be cast to non-null type com.kursx.smartbook.entities.TextTranslator");
        return new TextTranslationResponse(translation, (TextTranslator) translatorType);
    }

    /* JADX INFO: renamed from: f */
    protected TextTranslationResponse mo106019f(HttpException e3) {
        Intrinsics.m151744j(e3, "e");
        return null;
    }

    /* JADX INFO: renamed from: g */
    protected final String m106020g(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return "Translate from " + this.languageStorage.m108344i(direction.getFrom()) + " to " + this.languageStorage.m108344i(direction.getTo());
    }
}
