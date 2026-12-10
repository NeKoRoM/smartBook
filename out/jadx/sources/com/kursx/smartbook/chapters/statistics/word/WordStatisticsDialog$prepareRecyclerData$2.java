package com.kursx.smartbook.chapters.statistics.word;

import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.WordTop;
import com.kursx.smartbook.words.count.BookWordsDto;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2", m151441f = "WordStatisticsDialog.kt", m151442l = {193, 194, 213}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class WordStatisticsDialog$prepareRecyclerData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f107002l;

    /* JADX INFO: renamed from: m */
    int f107003m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordStatisticsDialog f107004n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ BookWordsDto f107005o;

    /* JADX INFO: renamed from: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$4 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$4", m151441f = "WordStatisticsDialog.kt", m151442l = {}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C145274 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f107006l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ WordStatisticsDialog f107007m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C145274(WordStatisticsDialog wordStatisticsDialog, Continuation continuation) {
            super(2, continuation);
            this.f107007m = wordStatisticsDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C145274(this.f107007m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C145274) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f107006l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            TextView hint = this.f107007m.m100958v0().f106833i;
            Intrinsics.m151743i(hint, "hint");
            hint.setVisibility(this.f107007m.knownWords.isEmpty() ? 0 : 8);
            Group filtration = this.f107007m.m100958v0().f106829e;
            Intrinsics.m151743i(filtration, "filtration");
            filtration.setVisibility(this.f107007m.knownWords.isEmpty() ? 8 : 0);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordStatisticsDialog$prepareRecyclerData$2(WordStatisticsDialog wordStatisticsDialog, BookWordsDto bookWordsDto, Continuation continuation) {
        super(2, continuation);
        this.f107004n = wordStatisticsDialog;
        this.f107005o = bookWordsDto;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordStatisticsDialog$prepareRecyclerData$2(this.f107004n, this.f107005o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordStatisticsDialog$prepareRecyclerData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x025e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0284  */
    /* JADX WARN: Code duplicated, block: B:106:0x02b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:113:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:40:0x0107  */
    /* JADX WARN: Code duplicated, block: B:42:0x011e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0136  */
    /* JADX WARN: Code duplicated, block: B:46:0x0138  */
    /* JADX WARN: Code duplicated, block: B:48:0x013b  */
    /* JADX WARN: Code duplicated, block: B:52:0x014b  */
    /* JADX WARN: Code duplicated, block: B:53:0x014d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0162  */
    /* JADX WARN: Code duplicated, block: B:62:0x018f  */
    /* JADX WARN: Code duplicated, block: B:66:0x019d  */
    /* JADX WARN: Code duplicated, block: B:67:0x019f  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x0213  */
    /* JADX WARN: Code duplicated, block: B:93:0x023d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0241  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WordStatisticsDialog wordStatisticsDialog;
        List listD1;
        WordStatisticsDialog wordStatisticsDialog2;
        PurchasesChecker purchasesCheckerM100962d;
        UserDto userDto;
        boolean zAfter;
        boolean z2;
        boolean z3;
        WordStatisticsDialog wordStatisticsDialog3;
        ArrayList arrayList;
        MainCoroutineDispatcher mainCoroutineDispatcherM158455c;
        C145274 c145274;
        BookEntity bookEntity;
        PurchasesChecker purchasesCheckerM100962d2;
        final Product product;
        final EncrDataImpl secretPrefs;
        final Profile profile;
        final Product product2;
        Product product3;
        final EncrDataImpl secretPrefs2;
        boolean z4;
        final Product product4;
        final EncrDataImpl secretPrefs3;
        boolean z5;
        final Product product5;
        final EncrDataImpl secretPrefs4;
        final Product product6;
        final EncrDataImpl secretPrefs5;
        final Product product7;
        final EncrDataImpl secretPrefs6;
        final Product product8;
        final EncrDataImpl secretPrefs7;
        String subscriptionEnd;
        String email;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107003m;
        boolean z6 = true;
        if (i3 != 0) {
            if (i3 == 1) {
                wordStatisticsDialog = (WordStatisticsDialog) this.f107002l;
                ResultKt.m150695b(obj);
            } else if (i3 == 2) {
                ResultKt.m150695b(obj);
                WordStatisticsDialog wordStatisticsDialog4 = this.f107004n;
                listD1 = CollectionsKt.m151116d1(MapsKt.m151223H(this.f107005o.getWordsCount()), new Comparator() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$$inlined$sortedByDescending$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        return ComparisonsKt.m151394d((Integer) ((Pair) obj3).m150682f(), (Integer) ((Pair) obj2).m150682f());
                    }
                });
                wordStatisticsDialog2 = this.f107004n;
                purchasesCheckerM100962d = wordStatisticsDialog2.m100962d();
                Profile profile2 = purchasesCheckerM100962d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                userDto = (UserDto) profile2.getUser().getValue();
                if (userDto != null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                    zAfter = false;
                } else {
                    try {
                        zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                    } catch (NumberFormatException e3) {
                        UserDto userDto2 = (UserDto) profile2.getUser().getValue();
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
                    product5 = Product.SUBSCRIPTION;
                    secretPrefs4 = purchasesCheckerM100962d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product5.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                        z2 = true;
                    } else {
                        product6 = Product.HALF_YEAR_SUBSCRIPTION;
                        secretPrefs5 = purchasesCheckerM100962d.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs5.getPreferences().m119168p(product6.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                            z2 = true;
                        } else {
                            product7 = Product.YEAR_SUBSCRIPTION;
                            secretPrefs6 = purchasesCheckerM100962d.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$3
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(secretPrefs6.getPreferences().m119168p(product7.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                                z2 = true;
                            } else {
                                product8 = Product.YEAR_SUBSCRIPTION_1;
                                secretPrefs7 = purchasesCheckerM100962d.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$4
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(secretPrefs7.getPreferences().m119168p(product8.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM100962d)).booleanValue()) {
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
                    product2 = Product.PREMIUM;
                    product3 = Product.OFFLINE;
                    if (product2 == product3 || !purchasesCheckerM100962d.getRegionManager().m108431m()) {
                        secretPrefs2 = purchasesCheckerM100962d.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$5
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM100962d)).booleanValue() || ((Boolean) purchasesCheckerM100962d.getSecretPrefs().m108259n(product2).invoke(purchasesCheckerM100962d)).booleanValue()) {
                            z4 = true;
                        } else {
                            final Profile profile3 = purchasesCheckerM100962d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$6
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                    return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product2.mo108386d()));
                                }
                            }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                        z3 = true;
                    } else {
                        product4 = Product.REWORD_PREMIUM;
                        if (product4 == product3 || !purchasesCheckerM100962d.getRegionManager().m108431m()) {
                            secretPrefs3 = purchasesCheckerM100962d.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$7
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product4.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM100962d)).booleanValue() || ((Boolean) purchasesCheckerM100962d.getSecretPrefs().m108259n(product4).invoke(purchasesCheckerM100962d)).booleanValue()) {
                                z5 = true;
                            } else {
                                final Profile profile4 = purchasesCheckerM100962d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$8
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                                        return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product4.mo108386d()));
                                    }
                                }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                            }
                        } else {
                            z5 = true;
                        }
                        if (z5) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                }
                if (!z3) {
                    purchasesCheckerM100962d2 = wordStatisticsDialog2.m100962d();
                    product = Product.WORDS_STATISTICS;
                    if (product == Product.OFFLINE || !purchasesCheckerM100962d2.getRegionManager().m108431m()) {
                        secretPrefs = purchasesCheckerM100962d2.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$hasAccess$1
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM100962d2)).booleanValue() && !((Boolean) purchasesCheckerM100962d2.getSecretPrefs().m108259n(product).invoke(purchasesCheckerM100962d2)).booleanValue()) {
                            profile = purchasesCheckerM100962d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$hasAccess$2
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    UserDto userDto3 = (UserDto) profile.getUser().getValue();
                                    return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product.mo108386d()));
                                }
                            }.invoke(purchasesCheckerM100962d2)).booleanValue()) {
                                z6 = false;
                            }
                        }
                    }
                    if (!z6) {
                        listD1 = CollectionsKt.m151119f1(listD1, 10);
                    }
                }
                List<Pair> list = listD1;
                wordStatisticsDialog3 = this.f107004n;
                arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                for (Pair pair : list) {
                    String str = (String) pair.m150681e();
                    int iIntValue = ((Number) pair.m150682f()).intValue();
                    WordTop.Companion companion = WordTop.INSTANCE;
                    String str2 = (String) pair.m150681e();
                    bookEntity = wordStatisticsDialog3.bookEntity;
                    if (bookEntity == null) {
                        Intrinsics.m151734B("bookEntity");
                        bookEntity = null;
                    }
                    arrayList.add(new WordItem(str, iIntValue, companion.m108609c(str2, bookEntity.getLanguage()), wordStatisticsDialog3.knownWords.contains(pair.m150681e())));
                }
                wordStatisticsDialog4.items = arrayList;
                mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
                c145274 = new C145274(this.f107004n, null);
                this.f107003m = 3;
                if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, c145274, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        BookEntity bookEntity2 = this.f107004n.bookEntity;
        if (bookEntity2 == null) {
            Intrinsics.m151734B("bookEntity");
            bookEntity2 = null;
        }
        Direction direction = new Direction(bookEntity2.m101715t(), this.f107004n.m100968z0().m104959v());
        wordStatisticsDialog = this.f107004n;
        Flow flowMo101292d = wordStatisticsDialog.m100967y0().mo101292d(direction);
        this.f107002l = wordStatisticsDialog;
        this.f107003m = 1;
        obj = FlowKt.m159069A(flowMo101292d, this);
        if (obj == objF) {
            return objF;
        }
        wordStatisticsDialog.knownWords = CollectionsKt.m151133m1((Iterable) obj);
        WordStatisticsDialog wordStatisticsDialog5 = this.f107004n;
        this.f107002l = null;
        this.f107003m = 2;
        if (wordStatisticsDialog5.m100937K0(this) == objF) {
            return objF;
        }
        WordStatisticsDialog wordStatisticsDialog6 = this.f107004n;
        listD1 = CollectionsKt.m151116d1(MapsKt.m151223H(this.f107005o.getWordsCount()), new Comparator() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ComparisonsKt.m151394d((Integer) ((Pair) obj3).m150682f(), (Integer) ((Pair) obj2).m150682f());
            }
        });
        wordStatisticsDialog2 = this.f107004n;
        purchasesCheckerM100962d = wordStatisticsDialog2.m100962d();
        Profile profile5 = purchasesCheckerM100962d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
        userDto = (UserDto) profile5.getUser().getValue();
        if (userDto != null) {
            zAfter = false;
        } else {
            zAfter = false;
        }
        if (zAfter) {
            product5 = Product.SUBSCRIPTION;
            secretPrefs4 = purchasesCheckerM100962d.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product5.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                product6 = Product.HALF_YEAR_SUBSCRIPTION;
                secretPrefs5 = purchasesCheckerM100962d.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(secretPrefs5.getPreferences().m119168p(product6.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                    product7 = Product.YEAR_SUBSCRIPTION;
                    secretPrefs6 = purchasesCheckerM100962d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(secretPrefs6.getPreferences().m119168p(product7.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                        product8 = Product.YEAR_SUBSCRIPTION_1;
                        secretPrefs7 = purchasesCheckerM100962d.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs7.getPreferences().m119168p(product8.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = true;
                    }
                } else {
                    z2 = true;
                }
            } else {
                z2 = true;
            }
        } else {
            z2 = true;
        }
        if (z2) {
            z3 = true;
        } else {
            product2 = Product.PREMIUM;
            product3 = Product.OFFLINE;
            if (product2 == product3) {
                secretPrefs2 = purchasesCheckerM100962d.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                    z4 = true;
                } else {
                    z4 = true;
                }
            } else {
                secretPrefs2 = purchasesCheckerM100962d.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                    z4 = true;
                } else {
                    z4 = true;
                }
            }
            if (z4) {
                z3 = true;
            } else {
                product4 = Product.REWORD_PREMIUM;
                if (product4 == product3) {
                    secretPrefs3 = purchasesCheckerM100962d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product4.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                } else {
                    secretPrefs3 = purchasesCheckerM100962d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$isPremium$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product4.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM100962d)).booleanValue()) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                }
                if (z5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
        }
        if (!z3) {
            purchasesCheckerM100962d2 = wordStatisticsDialog2.m100962d();
            product = Product.WORDS_STATISTICS;
            if (product == Product.OFFLINE) {
                secretPrefs = purchasesCheckerM100962d2.getSecretPrefs();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM100962d2)).booleanValue()) {
                    profile = purchasesCheckerM100962d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$hasAccess$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto3 = (UserDto) profile.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product.mo108386d()));
                        }
                    }.invoke(purchasesCheckerM100962d2)).booleanValue()) {
                        z6 = false;
                    }
                }
            } else {
                secretPrefs = purchasesCheckerM100962d2.getSecretPrefs();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM100962d2)).booleanValue()) {
                    profile = purchasesCheckerM100962d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$prepareRecyclerData$2$invokeSuspend$lambda$1$$inlined$hasAccess$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto3 = (UserDto) profile.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product.mo108386d()));
                        }
                    }.invoke(purchasesCheckerM100962d2)).booleanValue()) {
                        z6 = false;
                    }
                }
            }
            if (!z6) {
                listD1 = CollectionsKt.m151119f1(listD1, 10);
            }
        }
        List<Pair> list2 = listD1;
        wordStatisticsDialog3 = this.f107004n;
        arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        while (r1.hasNext()) {
            String str3 = (String) pair.m150681e();
            int iIntValue2 = ((Number) pair.m150682f()).intValue();
            WordTop.Companion companion2 = WordTop.INSTANCE;
            String str4 = (String) pair.m150681e();
            bookEntity = wordStatisticsDialog3.bookEntity;
            if (bookEntity == null) {
                Intrinsics.m151734B("bookEntity");
                bookEntity = null;
            }
            arrayList.add(new WordItem(str3, iIntValue2, companion2.m108609c(str4, bookEntity.getLanguage()), wordStatisticsDialog3.knownWords.contains(pair.m150681e())));
        }
        wordStatisticsDialog6.items = arrayList;
        mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
        c145274 = new C145274(this.f107004n, null);
        this.f107003m = 3;
        if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, c145274, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
