package com.kursx.smartbook.translation.usecase;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.RemoteModelManager;
import com.google.mlkit.p202nl.translate.TranslateRemoteModel;
import com.google.mlkit.p202nl.translate.Translation;
import com.google.mlkit.p202nl.translate.Translator;
import com.google.mlkit.p202nl.translate.TranslatorOptions;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.server.TranslationUseCase;
import com.kursx.smartbook.server.exception.TranslationException;
import com.kursx.smartbook.server.languages.GoogleOfflineLanguages;
import com.kursx.smartbook.server.text.TextTranslationResponse;
import com.kursx.smartbook.shared.ASCIISecrets;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J6\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 ¨\u0006!"}, m150671d2 = {"Lcom/kursx/smartbook/translation/usecase/GoogleOfflineTranslator;", "Lcom/kursx/smartbook/server/TranslationUseCase;", "Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "<init>", "(Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "", "language", "g", "(Ljava/lang/String;)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "Lcom/kursx/smartbook/entities/Direction;", "direction", "e", "(Lcom/kursx/smartbook/entities/Direction;)V", "text", "book", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/entities/TextTranslator;", "h", "()Lcom/kursx/smartbook/entities/TextTranslator;", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GoogleOfflineTranslator implements TranslationUseCase<TextTranslationResponse> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    public GoogleOfflineTranslator(PurchasesChecker purchasesChecker, EncrDataImpl encrData) {
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(encrData, "encrData");
        this.purchasesChecker = purchasesChecker;
        this.encrData = encrData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m110780f(Exception it) {
        Intrinsics.m151744j(it, "it");
    }

    /* JADX INFO: renamed from: g */
    private final String m110781g(String language) {
        return Intrinsics.m151739e(language, "iw") ? "he" : language;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: a */
    public boolean mo106149a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        Set setM106366a = GoogleOfflineLanguages.f114854a.m106366a();
        return setM106366a.contains(direction.getFrom()) && setM106366a.contains(direction.getTo());
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: b */
    public Object mo106015b(final String str, final Direction direction, String str2, String str3, Continuation continuation) {
        EncrDataImpl encrDataImpl = this.encrData;
        if (encrDataImpl.getPreferences().m119169q(ASCIISecrets.f117213a.m108155x(), 0) == ContextExtensionsKt.m101035g(encrDataImpl.getContext())) {
            throw TranslationException.AppUpdateNeeded.f114763b;
        }
        TranslatorOptions translatorOptionsM87888a = new TranslatorOptions.Builder().m87889b(m110781g(direction.getFrom())).m87890c(m110781g(direction.getTo())).m87888a();
        Intrinsics.m151743i(translatorOptionsM87888a, "build(...)");
        final Translator translatorM87879a = Translation.m87879a(translatorOptionsM87888a);
        Intrinsics.m151743i(translatorM87879a, "getClient(...)");
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(continuation));
        translatorM87879a.mo87880c0().addOnSuccessListener(new C16045x5d8f672e(new Function1<Void, Unit>() { // from class: com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator$translate$2$1
            /* JADX INFO: renamed from: b */
            public final void m110793b(Void r4) {
                Task taskMo87881o0 = translatorM87879a.mo87881o0(str);
                final Continuation continuation2 = safeContinuation;
                Task taskAddOnSuccessListener = taskMo87881o0.addOnSuccessListener(new C16045x5d8f672e(new Function1<String, Unit>() { // from class: com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator$translate$2$1.1
                    /* JADX INFO: renamed from: b */
                    public final void m110794b(String str4) {
                        Continuation continuation3 = continuation2;
                        Result.Companion companion = Result.INSTANCE;
                        Intrinsics.m151741g(str4);
                        continuation3.resumeWith(Result.m150685b(new TextTranslationResponse(str4, TextTranslator.Offline)));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m110794b((String) obj);
                        return Unit.f175455a;
                    }
                }));
                final Continuation continuation3 = safeContinuation;
                final Direction direction2 = direction;
                taskAddOnSuccessListener.addOnFailureListener(new OnFailureListener() { // from class: com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator$translate$2$1.2
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception e3) {
                        Intrinsics.m151744j(e3, "e");
                        continuation3.resumeWith(Result.m150685b(null));
                        LoggerKt.m108355b(e3, "translate " + direction2.getValue());
                    }
                });
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m110793b((Void) obj);
                return Unit.f175455a;
            }
        })).addOnFailureListener(new OnFailureListener() { // from class: com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator$translate$2$2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception e3) {
                Intrinsics.m151744j(e3, "e");
                safeContinuation.resumeWith(Result.m150685b(null));
                LoggerKt.m108355b(e3, "downloadModelIfNeeded " + direction.getValue());
            }
        });
        Object objM151425a = safeContinuation.m151425a();
        if (objM151425a == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM151425a;
    }

    /* JADX INFO: renamed from: d */
    public final void m110782d() {
        Iterator it = GoogleOfflineLanguages.f114854a.m106366a().iterator();
        while (it.hasNext()) {
            TranslateRemoteModel translateRemoteModelM87878a = new TranslateRemoteModel.Builder((String) it.next()).m87878a();
            Intrinsics.m151743i(translateRemoteModelM87878a, "build(...)");
            RemoteModelManager remoteModelManagerM87729b = RemoteModelManager.m87729b();
            Intrinsics.m151743i(remoteModelManagerM87729b, "getInstance(...)");
            remoteModelManagerM87729b.m87731a(translateRemoteModelM87878a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:50:0x0114  */
    /* JADX WARN: Code duplicated, block: B:60:0x0158  */
    /* JADX INFO: renamed from: e */
    public final void m110783e(Direction direction) {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String subscriptionEnd;
        String email;
        Intrinsics.m151744j(direction, "direction");
        if (mo106149a(direction)) {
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
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator$downloadOffline$$inlined$isPremium$1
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
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator$downloadOffline$$inlined$isPremium$2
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
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator$downloadOffline$$inlined$isPremium$3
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
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator$downloadOffline$$inlined$isPremium$4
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
                final Product product5 = Product.PREMIUM;
                Product product6 = Product.OFFLINE;
                if (product5 == product6 && purchasesChecker.mo108407f().m108431m()) {
                    z4 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator$downloadOffline$$inlined$isPremium$5
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.mo108403b().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                        z4 = true;
                    } else {
                        final Profile profile2 = purchasesChecker.getProfile();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator$downloadOffline$$inlined$isPremium$6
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
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                }
                if (!z4) {
                    final Product product7 = Product.REWORD_PREMIUM;
                    if (product7 == product6 && purchasesChecker.mo108407f().m108431m()) {
                        z5 = true;
                    } else {
                        final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker.mo108403b();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator$downloadOffline$$inlined$isPremium$7
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.mo108403b().m108259n(product7).invoke(purchasesChecker)).booleanValue()) {
                            z5 = true;
                        } else {
                            final Profile profile3 = purchasesChecker.getProfile();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator$downloadOffline$$inlined$isPremium$8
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
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                        }
                    }
                    z3 = z5;
                }
            }
            if (z3) {
                try {
                    Translation.m87879a(new TranslatorOptions.Builder().m87889b(m110781g(direction.getFrom())).m87890c(m110781g(direction.getTo())).m87888a()).mo87880c0().addOnFailureListener(new OnFailureListener() { // from class: com.kursx.smartbook.translation.usecase.a
                        @Override // com.google.android.gms.tasks.OnFailureListener
                        public final void onFailure(Exception exc) {
                            GoogleOfflineTranslator.m110780f(exc);
                        }
                    });
                } catch (IllegalStateException e4) {
                    LoggerKt.m108355b(e4, "getClient " + direction.getValue());
                }
            }
        }
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public TextTranslator getTranslator() {
        return TextTranslator.Offline;
    }
}
