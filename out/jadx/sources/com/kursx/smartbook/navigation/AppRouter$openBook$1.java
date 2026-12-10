package com.kursx.smartbook.navigation;

import com.kursx.smartbook.book.text.BookTextProvider;
import com.kursx.smartbook.book.text.BookTextProviderCreator;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.p211db.BookNotFound;
import com.kursx.smartbook.p211db.DBHelper;
import com.kursx.smartbook.p211db.OutOfMemoryBookException;
import com.kursx.smartbook.p211db.SimpleBookException;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.model.BookConfig;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.FileNotFoundException;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.navigation.AppRouter$openBook$1", m151441f = "AppRouter.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class AppRouter$openBook$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f111253l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AppRouter f111254m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookEntity f111255n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ boolean f111256o;

    /* JADX INFO: renamed from: com.kursx.smartbook.navigation.AppRouter$openBook$1$4 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.navigation.AppRouter$openBook$1$4", m151441f = "AppRouter.kt", m151442l = {186}, m151443m = "invokeSuspend")
    static final class C149714 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f111257l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ AppRouter f111258m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ BookEntity f111259n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C149714(AppRouter appRouter, BookEntity bookEntity, Continuation continuation) {
            super(2, continuation);
            this.f111258m = appRouter;
            this.f111259n = bookEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C149714(this.f111258m, this.f111259n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C149714) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws BookNotFound, SimpleBookException, OutOfMemoryBookException {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f111257l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                AppRouter appRouter = this.f111258m;
                BookConfig bookConfigM101703f = this.f111259n.m101703f();
                BookTextProvider bookTextProviderM100298a = BookTextProviderCreator.f106016a.m100298a(this.f111259n, this.f111258m.filesManager, this.f111258m.dbHelper);
                DBHelper dBHelper = this.f111258m.dbHelper;
                DividingRepository dividingRepository = this.f111258m.dividingRepository;
                this.f111257l = 1;
                if (appRouter.m104103q(bookConfigM101703f, bookTextProviderM100298a, dBHelper, dividingRepository, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppRouter$openBook$1(AppRouter appRouter, BookEntity bookEntity, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f111254m = appRouter;
        this.f111255n = bookEntity;
        this.f111256o = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppRouter$openBook$1(this.f111254m, this.f111255n, this.f111256o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((AppRouter$openBook$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:65:0x017a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0193  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws SimpleBookException, FileNotFoundException {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String subscriptionEnd;
        String email;
        IntrinsicsKt.m151432f();
        if (this.f111253l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        if (Intrinsics.m151739e(this.f111254m.prefs.m104959v(), "ru") && this.f111255n.getIsPaid()) {
            PurchasesChecker purchasesChecker = this.f111254m.purchasesChecker;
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
                final EncrDataImpl secretPrefs = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.navigation.AppRouter$openBook$1$invokeSuspend$$inlined$isPremium$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl secretPrefs2 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.navigation.AppRouter$openBook$1$invokeSuspend$$inlined$isPremium$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl secretPrefs3 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.navigation.AppRouter$openBook$1$invokeSuspend$$inlined$isPremium$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z2 = true;
                        } else {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl secretPrefs4 = purchasesChecker.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.navigation.AppRouter$openBook$1$invokeSuspend$$inlined$isPremium$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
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
                    final EncrDataImpl secretPrefs5 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.navigation.AppRouter$openBook$1$invokeSuspend$$inlined$isPremium$5
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(secretPrefs5.getPreferences().m119168p(product5.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                        z5 = true;
                    } else {
                        final Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.navigation.AppRouter$openBook$1$invokeSuspend$$inlined$isPremium$6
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
                        final EncrDataImpl secretPrefs6 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.navigation.AppRouter$openBook$1$invokeSuspend$$inlined$isPremium$7
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(secretPrefs6.getPreferences().m119168p(product7.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product7).invoke(purchasesChecker)).booleanValue()) {
                            z6 = true;
                        } else {
                            final Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.navigation.AppRouter$openBook$1$invokeSuspend$$inlined$isPremium$8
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
                PurchasesChecker purchasesChecker2 = this.f111254m.purchasesChecker;
                final Product product8 = Product.PREMIUM_BOOKS;
                if (product8 == Product.OFFLINE && purchasesChecker2.getRegionManager().m108431m()) {
                    z4 = true;
                } else {
                    final EncrDataImpl secretPrefs7 = purchasesChecker2.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.navigation.AppRouter$openBook$1$invokeSuspend$$inlined$hasAccess$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            return Boolean.valueOf(secretPrefs7.getPreferences().m119168p(product8.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker2)).booleanValue() || ((Boolean) purchasesChecker2.getSecretPrefs().m108259n(product8).invoke(purchasesChecker2)).booleanValue()) {
                        z4 = true;
                    } else {
                        final Profile profile4 = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.navigation.AppRouter$openBook$1$invokeSuspend$$inlined$hasAccess$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                            }
                        }.invoke(purchasesChecker2)).booleanValue()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                }
                if (!z4) {
                    String string = this.f111254m.activity.getString(R.string.f117626S4);
                    Intrinsics.m151743i(string, "getString(...)");
                    throw new SimpleBookException(string);
                }
            }
        }
        if (this.f111255n.m101707k() && this.f111255n.m101698c() > Float.parseFloat(ContextExtensionsKt.m101036h(this.f111254m.activity))) {
            String string2 = this.f111254m.activity.getString(R.string.f117608Q4);
            Intrinsics.m151743i(string2, "getString(...)");
            throw new SimpleBookException(string2);
        }
        this.f111254m.dbHelper.mo101351e().mo101446l(this.f111255n);
        BookEntity bookEntity = this.f111255n;
        if ((bookEntity.m101674G() || bookEntity.m101675H()) && !this.f111256o) {
            throw new FileNotFoundException("sb");
        }
        BookEntity bookEntity2 = this.f111255n;
        if ((bookEntity2.m101672E() || bookEntity2.m101671D()) && !this.f111256o && this.f111254m.defaultBooks.m103949j(this.f111255n)) {
            throw new FileNotFoundException("xml");
        }
        if ((this.f111255n.m101671D() || this.f111255n.m101672E()) && !this.f111256o) {
            String string3 = this.f111254m.activity.getString(R.string.f117685Z0);
            Intrinsics.m151743i(string3, "getString(...)");
            throw new SimpleBookException(string3);
        }
        if (this.f111255n.m101676I() && !this.f111254m.filesManager.getDirectoriesManager().m101090h(this.f111255n.m101713r()).exists()) {
            String string4 = this.f111254m.activity.getString(R.string.f117685Z0);
            Intrinsics.m151743i(string4, "getString(...)");
            throw new SimpleBookException(string4);
        }
        if (this.f111255n.m101703f().m108834h() == 0 || this.f111255n.m101703f().m108833g() == 0) {
            BuildersKt__Builders_commonKt.m158294d(this.f111254m.applicationScope, Dispatchers.m158454b().plus(new C14972xcb0cb04d(CoroutineExceptionHandler.INSTANCE)), null, new C149714(this.f111254m, this.f111255n, null), 2, null);
        }
        return Unit.f175455a;
    }
}
