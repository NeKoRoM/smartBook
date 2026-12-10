package com.kursx.smartbook.reader.controllers;

import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.reader.NarratorMode;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import java.util.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1", m151441f = "SpeakingControllerImpl.kt", m151442l = {173, 183, 194, 213, 244}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class SpeakingControllerImpl$play$2$onDone$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113224l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ PronunciationPreferences f113225m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SpeakingControllerImpl f113226n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f113227o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ CoroutineScope f113228p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ SpeakingController.Type f113229q;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f113230a;

        static {
            int[] iArr = new int[SpeakingController.Type.values().length];
            try {
                iArr[SpeakingController.Type.Source.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SpeakingController.Type.Translation.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SpeakingController.Type.SecondSource.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f113230a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeakingControllerImpl$play$2$onDone$1(PronunciationPreferences pronunciationPreferences, SpeakingControllerImpl speakingControllerImpl, int i3, CoroutineScope coroutineScope, SpeakingController.Type type, Continuation continuation) {
        super(2, continuation);
        this.f113225m = pronunciationPreferences;
        this.f113226n = speakingControllerImpl;
        this.f113227o = i3;
        this.f113228p = coroutineScope;
        this.f113229q = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SpeakingControllerImpl$play$2$onDone$1(this.f113225m, this.f113226n, this.f113227o, this.f113228p, this.f113229q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SpeakingControllerImpl$play$2$onDone$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:122:0x0315 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0317 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0319  */
    /* JADX WARN: Code duplicated, block: B:125:0x032d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0333  */
    /* JADX WARN: Code duplicated, block: B:128:0x0345  */
    /* JADX WARN: Code duplicated, block: B:155:0x0407  */
    /* JADX WARN: Code duplicated, block: B:162:0x0423  */
    /* JADX WARN: Code duplicated, block: B:163:0x0438  */
    /* JADX WARN: Code duplicated, block: B:48:0x0129  */
    /* JADX WARN: Code duplicated, block: B:80:0x0202  */
    /* JADX WARN: Code duplicated, block: B:87:0x021e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0232  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zAfter;
        boolean z2;
        String subscriptionEnd;
        String email;
        boolean zAfter2;
        String subscriptionEnd2;
        String email2;
        boolean zAfter3;
        String subscriptionEnd3;
        String email3;
        boolean zAfter4;
        String subscriptionEnd4;
        String email4;
        SpeakingController.Type type;
        SpeakingController.Type type2;
        int i3;
        SpeakingController.Type type3;
        SpeakingController.Type type4;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = this.f113224l;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            String strM104979m = this.f113225m.m104979m();
            if (Intrinsics.m151739e(strM104979m, NarratorMode.Source.getValue())) {
                long jM105377n = (long) (this.f113226n.m105377n() * 1000);
                this.f113224l = 1;
                if (DelayKt.m158438b(jM105377n, this) == objF) {
                    return objF;
                }
                SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o + 1, SpeakingController.Type.Source, this.f113228p, null, null, 24, null);
            } else {
                String str = "email";
                if (Intrinsics.m151739e(strM104979m, NarratorMode.Translation.getValue())) {
                    PurchasesChecker purchasesChecker = this.f113226n.purchasesChecker;
                    Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    UserDto userDto = (UserDto) profile.getUser().getValue();
                    if (userDto == null || (subscriptionEnd4 = userDto.getSubscriptionEnd()) == null) {
                        zAfter4 = false;
                    } else {
                        try {
                            zAfter4 = DateTime.f117260a.m108210k(subscriptionEnd4).after(new Date());
                        } catch (NumberFormatException e3) {
                            UserDto userDto2 = (UserDto) profile.getUser().getValue();
                            if (userDto2 != null && (email4 = userDto2.getEmail()) != null) {
                                str = email4;
                            }
                            LoggerKt.m108355b(e3, str);
                            zAfter4 = false;
                        }
                    }
                    if (!zAfter4) {
                        final Product product = Product.SUBSCRIPTION;
                        final EncrDataImpl secretPrefs = purchasesChecker.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$1
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                            final EncrDataImpl secretPrefs2 = purchasesChecker.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$2
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                final Product product3 = Product.YEAR_SUBSCRIPTION;
                                final EncrDataImpl secretPrefs3 = purchasesChecker.getSecretPrefs();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$3
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                                        return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker)).booleanValue()) {
                                    final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                                    final EncrDataImpl secretPrefs4 = purchasesChecker.getSecretPrefs();
                                    z2 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$4
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                                            return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker)).booleanValue();
                                }
                            }
                        }
                    }
                    if (z2) {
                        long jM105377n2 = (long) (this.f113226n.m105377n() * 1000);
                        this.f113224l = 2;
                        if (DelayKt.m158438b(jM105377n2, this) == objF) {
                            return objF;
                        }
                        SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o + 1, SpeakingController.Type.Translation, this.f113228p, null, null, 24, null);
                    }
                } else if (Intrinsics.m151739e(strM104979m, NarratorMode.SourceAndTranslation.getValue())) {
                    PurchasesChecker purchasesChecker2 = this.f113226n.purchasesChecker;
                    Profile profile2 = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                    if (userDto3 == null || (subscriptionEnd3 = userDto3.getSubscriptionEnd()) == null) {
                        zAfter3 = false;
                    } else {
                        try {
                            zAfter3 = DateTime.f117260a.m108210k(subscriptionEnd3).after(new Date());
                        } catch (NumberFormatException e4) {
                            UserDto userDto4 = (UserDto) profile2.getUser().getValue();
                            if (userDto4 != null && (email3 = userDto4.getEmail()) != null) {
                                str = email3;
                            }
                            LoggerKt.m108355b(e4, str);
                            zAfter3 = false;
                        }
                    }
                    if (!zAfter3) {
                        final Product product5 = Product.SUBSCRIPTION;
                        final EncrDataImpl secretPrefs5 = purchasesChecker2.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$5
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                return Boolean.valueOf(secretPrefs5.getPreferences().m119168p(product5.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker2)).booleanValue()) {
                            final Product product6 = Product.HALF_YEAR_SUBSCRIPTION;
                            final EncrDataImpl secretPrefs6 = purchasesChecker2.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$6
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                                    return Boolean.valueOf(secretPrefs6.getPreferences().m119168p(product6.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker2)).booleanValue()) {
                                final Product product7 = Product.YEAR_SUBSCRIPTION;
                                final EncrDataImpl secretPrefs7 = purchasesChecker2.getSecretPrefs();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$7
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                                        return Boolean.valueOf(secretPrefs7.getPreferences().m119168p(product7.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker2)).booleanValue()) {
                                    final Product product8 = Product.YEAR_SUBSCRIPTION_1;
                                    final EncrDataImpl secretPrefs8 = purchasesChecker2.getSecretPrefs();
                                    z2 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$8
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                                            return Boolean.valueOf(secretPrefs8.getPreferences().m119168p(product8.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker2)).booleanValue();
                                }
                            }
                        }
                    }
                    if (z2) {
                        long jM105377n3 = (long) (this.f113226n.m105377n() * 1000);
                        this.f113224l = 3;
                        if (DelayKt.m158438b(jM105377n3, this) == objF) {
                            return objF;
                        }
                        type = this.f113229q;
                        type2 = SpeakingController.Type.Source;
                        if (type == type2) {
                            SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o, SpeakingController.Type.Translation, this.f113228p, null, null, 24, null);
                        } else {
                            SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o + 1, type2, this.f113228p, null, null, 24, null);
                        }
                    }
                } else if (Intrinsics.m151739e(strM104979m, NarratorMode.SourceTranslationSource.getValue())) {
                    PurchasesChecker purchasesChecker3 = this.f113226n.purchasesChecker;
                    Profile profile3 = purchasesChecker3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    UserDto userDto5 = (UserDto) profile3.getUser().getValue();
                    if (userDto5 == null || (subscriptionEnd2 = userDto5.getSubscriptionEnd()) == null) {
                        zAfter2 = false;
                    } else {
                        try {
                            zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
                        } catch (NumberFormatException e5) {
                            UserDto userDto6 = (UserDto) profile3.getUser().getValue();
                            if (userDto6 != null && (email2 = userDto6.getEmail()) != null) {
                                str = email2;
                            }
                            LoggerKt.m108355b(e5, str);
                            zAfter2 = false;
                        }
                    }
                    if (!zAfter2) {
                        final Product product9 = Product.SUBSCRIPTION;
                        final EncrDataImpl secretPrefs9 = purchasesChecker3.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$9
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                Intrinsics.m151744j(purchasesChecker4, "<this>");
                                return Boolean.valueOf(secretPrefs9.getPreferences().m119168p(product9.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker3)).booleanValue()) {
                            final Product product10 = Product.HALF_YEAR_SUBSCRIPTION;
                            final EncrDataImpl secretPrefs10 = purchasesChecker3.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$10
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                    Intrinsics.m151744j(purchasesChecker4, "<this>");
                                    return Boolean.valueOf(secretPrefs10.getPreferences().m119168p(product10.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker3)).booleanValue()) {
                                final Product product11 = Product.YEAR_SUBSCRIPTION;
                                final EncrDataImpl secretPrefs11 = purchasesChecker3.getSecretPrefs();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$11
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                        Intrinsics.m151744j(purchasesChecker4, "<this>");
                                        return Boolean.valueOf(secretPrefs11.getPreferences().m119168p(product11.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker3)).booleanValue()) {
                                    final Product product12 = Product.YEAR_SUBSCRIPTION_1;
                                    final EncrDataImpl secretPrefs12 = purchasesChecker3.getSecretPrefs();
                                    z2 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$12
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                            Intrinsics.m151744j(purchasesChecker4, "<this>");
                                            return Boolean.valueOf(secretPrefs12.getPreferences().m119168p(product12.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker3)).booleanValue();
                                }
                            }
                        }
                    }
                    if (z2) {
                        long jM105377n4 = (long) (this.f113226n.m105377n() * 1000);
                        this.f113224l = 4;
                        if (DelayKt.m158438b(jM105377n4, this) == objF) {
                            return objF;
                        }
                        i3 = WhenMappings.f113230a[this.f113229q.ordinal()];
                        if (i3 != 1) {
                            SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o, SpeakingController.Type.Translation, this.f113228p, null, null, 24, null);
                        } else if (i3 != 2) {
                            SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o, SpeakingController.Type.SecondSource, this.f113228p, null, null, 24, null);
                        } else {
                            if (i3 == 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o + 1, SpeakingController.Type.Source, this.f113228p, null, null, 24, null);
                        }
                    }
                } else if (Intrinsics.m151739e(strM104979m, NarratorMode.TranslationAndSource.getValue())) {
                    PurchasesChecker purchasesChecker4 = this.f113226n.purchasesChecker;
                    Profile profile4 = purchasesChecker4.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    UserDto userDto7 = (UserDto) profile4.getUser().getValue();
                    if (userDto7 == null || (subscriptionEnd = userDto7.getSubscriptionEnd()) == null) {
                        zAfter = false;
                    } else {
                        try {
                            zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                        } catch (NumberFormatException e6) {
                            UserDto userDto8 = (UserDto) profile4.getUser().getValue();
                            if (userDto8 != null && (email = userDto8.getEmail()) != null) {
                                str = email;
                            }
                            LoggerKt.m108355b(e6, str);
                            zAfter = false;
                        }
                    }
                    if (!zAfter) {
                        final Product product13 = Product.SUBSCRIPTION;
                        final EncrDataImpl secretPrefs13 = purchasesChecker4.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$13
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                Intrinsics.m151744j(purchasesChecker5, "<this>");
                                return Boolean.valueOf(secretPrefs13.getPreferences().m119168p(product13.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker4)).booleanValue()) {
                            final Product product14 = Product.HALF_YEAR_SUBSCRIPTION;
                            final EncrDataImpl secretPrefs14 = purchasesChecker4.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$14
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                    Intrinsics.m151744j(purchasesChecker5, "<this>");
                                    return Boolean.valueOf(secretPrefs14.getPreferences().m119168p(product14.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker4)).booleanValue()) {
                                final Product product15 = Product.YEAR_SUBSCRIPTION;
                                final EncrDataImpl secretPrefs15 = purchasesChecker4.getSecretPrefs();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$15
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                        Intrinsics.m151744j(purchasesChecker5, "<this>");
                                        return Boolean.valueOf(secretPrefs15.getPreferences().m119168p(product15.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker4)).booleanValue()) {
                                    final Product product16 = Product.YEAR_SUBSCRIPTION_1;
                                    final EncrDataImpl secretPrefs16 = purchasesChecker4.getSecretPrefs();
                                    z2 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.controllers.SpeakingControllerImpl$play$2$onDone$1$invokeSuspend$$inlined$isSubscribed$16
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                            Intrinsics.m151744j(purchasesChecker5, "<this>");
                                            return Boolean.valueOf(secretPrefs16.getPreferences().m119168p(product16.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker4)).booleanValue();
                                }
                            }
                        }
                    }
                    if (z2) {
                        long jM105377n5 = (long) (this.f113226n.m105377n() * 1000);
                        this.f113224l = 5;
                        if (DelayKt.m158438b(jM105377n5, this) == objF) {
                            return objF;
                        }
                        type3 = this.f113229q;
                        type4 = SpeakingController.Type.Source;
                        if (type3 == type4) {
                            SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o + 1, SpeakingController.Type.Translation, this.f113228p, null, null, 24, null);
                        } else {
                            SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o, type4, this.f113228p, null, null, 24, null);
                        }
                    }
                }
            }
        } else if (i4 == 1) {
            ResultKt.m150695b(obj);
            SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o + 1, SpeakingController.Type.Source, this.f113228p, null, null, 24, null);
        } else if (i4 == 2) {
            ResultKt.m150695b(obj);
            SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o + 1, SpeakingController.Type.Translation, this.f113228p, null, null, 24, null);
        } else if (i4 == 3) {
            ResultKt.m150695b(obj);
            type = this.f113229q;
            type2 = SpeakingController.Type.Source;
            if (type == type2) {
                SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o, SpeakingController.Type.Translation, this.f113228p, null, null, 24, null);
            } else {
                SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o + 1, type2, this.f113228p, null, null, 24, null);
            }
        } else if (i4 == 4) {
            ResultKt.m150695b(obj);
            i3 = WhenMappings.f113230a[this.f113229q.ordinal()];
            if (i3 != 1) {
                SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o, SpeakingController.Type.Translation, this.f113228p, null, null, 24, null);
            } else if (i3 != 2) {
                SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o, SpeakingController.Type.SecondSource, this.f113228p, null, null, 24, null);
            } else {
                if (i3 == 3) {
                    throw new NoWhenBranchMatchedException();
                }
                SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o + 1, SpeakingController.Type.Source, this.f113228p, null, null, 24, null);
            }
        } else {
            if (i4 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            type3 = this.f113229q;
            type4 = SpeakingController.Type.Source;
            if (type3 == type4) {
                SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o + 1, SpeakingController.Type.Translation, this.f113228p, null, null, 24, null);
            } else {
                SpeakingController.DefaultImpls.m105365a(this.f113226n, this.f113227o, type4, this.f113228p, null, null, 24, null);
            }
        }
        return Unit.f175455a;
    }
}
