package com.kursx.smartbook.settings.advanced;

import android.net.Uri;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.settings.p222vm.effect.AdvancedSettingsEffect;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.R;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$processExportBackupEvent$1", m151441f = "AdvancedSettingsViewModel.kt", m151442l = {243}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class AdvancedSettingsViewModel$processExportBackupEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f115736l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ boolean f115737m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AdvancedSettingsViewModel f115738n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdvancedSettingsViewModel$processExportBackupEvent$1(boolean z2, AdvancedSettingsViewModel advancedSettingsViewModel, Continuation continuation) {
        super(2, continuation);
        this.f115737m = z2;
        this.f115738n = advancedSettingsViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final AdvancedSettingsEffect m107017A() {
        return new AdvancedSettingsEffect.ShowProgressDialog(R.string.f117847q5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final AdvancedSettingsEffect m107018C() {
        return AdvancedSettingsEffect.HideProgressDialog.f117144a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final AdvancedSettingsEffect m107019G(Uri uri) {
        return new AdvancedSettingsEffect.ShareBackupIntent(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final AdvancedSettingsEffect m107020R(IOException iOException) {
        String message = iOException.getMessage();
        if (message == null) {
            message = ExceptionsKt.m150663b(iOException);
        }
        return new AdvancedSettingsEffect.ShowResultDialog(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final AdvancedSettingsEffect m107026u() {
        return AdvancedSettingsEffect.OpenStoreWithExport.f117147a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AdvancedSettingsViewModel$processExportBackupEvent$1(this.f115737m, this.f115738n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AdvancedSettingsViewModel$processExportBackupEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x012e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0172  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String subscriptionEnd;
        String email;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115736l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                if (!this.f115737m) {
                    PurchasesChecker purchasesChecker = this.f115738n.purchasesChecker;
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
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$processExportBackupEvent$1$invokeSuspend$$inlined$isPremium$1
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
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$processExportBackupEvent$1$invokeSuspend$$inlined$isPremium$2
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
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$processExportBackupEvent$1$invokeSuspend$$inlined$isPremium$3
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
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$processExportBackupEvent$1$invokeSuspend$$inlined$isPremium$4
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
                    if (!z2) {
                        final Product product5 = Product.PREMIUM;
                        Product product6 = Product.OFFLINE;
                        if (product5 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                            z4 = true;
                        } else {
                            final EncrDataImpl secretPrefs5 = purchasesChecker.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$processExportBackupEvent$1$invokeSuspend$$inlined$isPremium$5
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(secretPrefs5.getPreferences().m119168p(product5.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                                z4 = true;
                            } else {
                                final Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$processExportBackupEvent$1$invokeSuspend$$inlined$isPremium$6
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
                            if (product7 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                                z5 = true;
                            } else {
                                final EncrDataImpl secretPrefs6 = purchasesChecker.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$processExportBackupEvent$1$invokeSuspend$$inlined$isPremium$7
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                                        return Boolean.valueOf(secretPrefs6.getPreferences().m119168p(product7.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product7).invoke(purchasesChecker)).booleanValue()) {
                                    z5 = true;
                                } else {
                                    final Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel$processExportBackupEvent$1$invokeSuspend$$inlined$isPremium$8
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
                    if (!z3) {
                        this.f115738n.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.advanced.v
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdvancedSettingsViewModel$processExportBackupEvent$1.m107026u();
                            }
                        });
                        return Unit.f175455a;
                    }
                }
                this.f115738n.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.advanced.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdvancedSettingsViewModel$processExportBackupEvent$1.m107017A();
                    }
                });
                ExportBackupInteractor exportBackupInteractor = this.f115738n.exportBackupInteractor;
                boolean z6 = this.f115737m;
                this.f115736l = 1;
                obj = exportBackupInteractor.m107078n(z6, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            final Uri uri = (Uri) obj;
            this.f115738n.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.advanced.x
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AdvancedSettingsViewModel$processExportBackupEvent$1.m107018C();
                }
            });
            this.f115738n.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.advanced.y
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AdvancedSettingsViewModel$processExportBackupEvent$1.m107019G(uri);
                }
            });
            return Unit.f175455a;
        } catch (IOException e4) {
            this.f115738n.m108183k(new Function0() { // from class: com.kursx.smartbook.settings.advanced.z
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AdvancedSettingsViewModel$processExportBackupEvent$1.m107020R(e4);
                }
            });
            return Unit.f175455a;
        }
    }
}
