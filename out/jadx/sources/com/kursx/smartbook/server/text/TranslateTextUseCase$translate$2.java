package com.kursx.smartbook.server.text;

import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.exception.RepositoryExtensionsKt;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.text.TranslateTextUseCase$translate$2", m151441f = "TranslateTextUseCase.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DVBSUBS, 93}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class TranslateTextUseCase$translate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f115038l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ boolean f115039m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TranslateTextUseCase f115040n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ServerTranslation f115041o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Direction f115042p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f115043q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslateTextUseCase$translate$2(boolean z2, TranslateTextUseCase translateTextUseCase, ServerTranslation serverTranslation, Direction direction, String str, Continuation continuation) {
        super(2, continuation);
        this.f115039m = z2;
        this.f115040n = translateTextUseCase;
        this.f115041o = serverTranslation;
        this.f115042p = direction;
        this.f115043q = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TranslateTextUseCase$translate$2(this.f115039m, this.f115040n, this.f115041o, this.f115042p, this.f115043q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TranslateTextUseCase$translate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zAfter;
        TranslationResponse translationResponseM106111b;
        List listMo106150a;
        List listA;
        String str;
        String subscriptionEnd;
        String email;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115038l;
        boolean z2 = true;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (this.f115039m) {
                OfflineTranslationRepository offlineTranslationRepository = this.f115040n.offlineTranslationRepository;
                ServerTranslation serverTranslation = this.f115041o;
                Direction direction = this.f115042p;
                this.f115038l = 1;
                if (RepositoryExtensionsKt.m106301b(offlineTranslationRepository, serverTranslation, direction, this) == objF) {
                    return objF;
                }
            } else {
                PurchasesChecker purchasesChecker = this.f115040n.purchasesChecker;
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
                if (!zAfter) {
                    final Product product = Product.SUBSCRIPTION;
                    final EncrDataImpl secretPrefs = purchasesChecker.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.text.TranslateTextUseCase$translate$2$invokeSuspend$$inlined$isSubscribed$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl secretPrefs2 = purchasesChecker.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.text.TranslateTextUseCase$translate$2$invokeSuspend$$inlined$isSubscribed$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            final Product product3 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl secretPrefs3 = purchasesChecker.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.text.TranslateTextUseCase$translate$2$invokeSuspend$$inlined$isSubscribed$3
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl secretPrefs4 = purchasesChecker.getSecretPrefs();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.text.TranslateTextUseCase$translate$2$invokeSuspend$$inlined$isSubscribed$4
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                                        return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker)).booleanValue()) {
                                    z2 = false;
                                }
                            }
                        }
                    }
                }
                if (z2 && (translationResponseM106111b = this.f115041o.m106111b()) != null && (listMo106150a = translationResponseM106111b.mo106150a()) != null && (listA = CollectionsKt.m151054A(listMo106150a)) != null && (str = (String) CollectionsKt.m151152w0(listA)) != null) {
                    TranslateTextUseCase translateTextUseCase = this.f115040n;
                    String str2 = this.f115043q;
                    Direction direction2 = this.f115042p;
                    TextTranslationRepository textTranslationRepository = translateTextUseCase.textTranslationRepository;
                    String id = translateTextUseCase.translator.getId();
                    boolean z3 = translateTextUseCase.temporaryTranslation;
                    this.f115038l = 2;
                    if (textTranslationRepository.m101332e(str2, direction2, id, str, z3, this) == objF) {
                        return objF;
                    }
                }
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
