package com.kursx.smartbook.home.p216vm.processor;

import com.google.android.gms.common.Scopes;
import com.json.C13960qs;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.Region;
import com.kursx.smartbook.home.p216vm.HomeViewModelEffect;
import com.kursx.smartbook.home.raffle.ParticipateRaffle;
import com.kursx.smartbook.home.raffle.RaffleDto;
import com.kursx.smartbook.home.raffle.ReceiveRaffles;
import com.kursx.smartbook.home.raffle.RemoveRaffle;
import com.kursx.smartbook.home.raffle.SavedRaffles;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J>\u0010 \u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cH\u0082@¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b'\u0010#J\u0018\u0010*\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020(H\u0086@¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b,\u0010#JF\u00100\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020(2\u0018\u0010/\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-\u0012\u0004\u0012\u00020\u001e0\u001c2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cH\u0086@¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00108R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010;R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010<R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010?R \u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010BR#\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0A0D8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b9\u0010GR$\u0010M\u001a\u0012\u0012\u0004\u0012\u00020\u00180Ij\b\u0012\u0004\u0012\u00020\u0018`J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006N"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/processor/RafflesProcessor;", "", "Lcom/kursx/smartbook/home/raffle/SavedRaffles;", "savedRaffles", "Lcom/kursx/smartbook/home/raffle/ParticipateRaffle;", "participateRaffle", "Lcom/kursx/smartbook/home/raffle/RemoveRaffle;", "removeRaffle", "Lcom/kursx/smartbook/home/raffle/ReceiveRaffles;", "receiveRaffles", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "<init>", "(Lcom/kursx/smartbook/home/raffle/SavedRaffles;Lcom/kursx/smartbook/home/raffle/ParticipateRaffle;Lcom/kursx/smartbook/home/raffle/RemoveRaffle;Lcom/kursx/smartbook/home/raffle/ReceiveRaffles;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/common/RemoteConfig;Lcom/kursx/smartbook/shared/RegionManagerImpl;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/Profile;)V", "", "id", "orderId", "email", "Lkotlin/Function1;", "", "", "processException", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C13960qs.f102756a, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)V", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/home/raffle/RaffleDto;", "raffle", "c", "(Lcom/kursx/smartbook/home/raffle/RaffleDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Lkotlin/Function0;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEffect;", "sendEffect", "h", "(Lcom/kursx/smartbook/home/raffle/RaffleDto;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/kursx/smartbook/home/raffle/SavedRaffles;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/home/raffle/ParticipateRaffle;", "Lcom/kursx/smartbook/home/raffle/RemoveRaffle;", "Lcom/kursx/smartbook/home/raffle/ReceiveRaffles;", "Lcom/kursx/smartbook/prefs/Preferences;", "f", "Lcom/kursx/smartbook/common/RemoteConfig;", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "i", "Lcom/kursx/smartbook/shared/routing/Router;", "Lcom/kursx/smartbook/shared/Profile;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_rafflesFlow", "Lkotlinx/coroutines/flow/StateFlow;", "l", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "rafflesFlow", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "m", "Ljava/util/HashSet;", "closedRaffles", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RafflesProcessor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SavedRaffles savedRaffles;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ParticipateRaffle participateRaffle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final RemoveRaffle removeRaffle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ReceiveRaffles receiveRaffles;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final RemoteConfig remoteConfig;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableStateFlow _rafflesFlow;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final StateFlow rafflesFlow;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final HashSet closedRaffles;

    public RafflesProcessor(SavedRaffles savedRaffles, ParticipateRaffle participateRaffle, RemoveRaffle removeRaffle, ReceiveRaffles receiveRaffles, Preferences prefs, RemoteConfig remoteConfig, RegionManagerImpl regionManager, PurchasesChecker purchasesChecker, Router router, Profile profile) {
        Intrinsics.m151744j(savedRaffles, "savedRaffles");
        Intrinsics.m151744j(participateRaffle, "participateRaffle");
        Intrinsics.m151744j(removeRaffle, "removeRaffle");
        Intrinsics.m151744j(receiveRaffles, "receiveRaffles");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(profile, "profile");
        this.savedRaffles = savedRaffles;
        this.participateRaffle = participateRaffle;
        this.removeRaffle = removeRaffle;
        this.receiveRaffles = receiveRaffles;
        this.prefs = prefs;
        this.remoteConfig = remoteConfig;
        this.regionManager = regionManager;
        this.purchasesChecker = purchasesChecker;
        this.router = router;
        this.profile = profile;
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(CollectionsKt.m151042n());
        this._rafflesFlow = mutableStateFlowM159308a;
        this.rafflesFlow = FlowKt.m159099c(mutableStateFlowM159308a);
        this.closedRaffles = new HashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final HomeViewModelEffect m103537i() {
        return HomeViewModelEffect.RaffleAuthDialog.f110299a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m103538j(String str, String str2, String str3, Function1 function1, Continuation continuation) throws Throwable {
        RafflesProcessor$startRaffleParticipation$1 rafflesProcessor$startRaffleParticipation$1;
        RafflesProcessor rafflesProcessor;
        if (continuation instanceof RafflesProcessor$startRaffleParticipation$1) {
            rafflesProcessor$startRaffleParticipation$1 = (RafflesProcessor$startRaffleParticipation$1) continuation;
            int i3 = rafflesProcessor$startRaffleParticipation$1.f110437p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rafflesProcessor$startRaffleParticipation$1.f110437p = i3 - Integer.MIN_VALUE;
            } else {
                rafflesProcessor$startRaffleParticipation$1 = new RafflesProcessor$startRaffleParticipation$1(this, continuation);
            }
        } else {
            rafflesProcessor$startRaffleParticipation$1 = new RafflesProcessor$startRaffleParticipation$1(this, continuation);
        }
        Object objMo2346z = rafflesProcessor$startRaffleParticipation$1.f110435n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = rafflesProcessor$startRaffleParticipation$1.f110437p;
        if (i4 == 0) {
            ResultKt.m150695b(objMo2346z);
            ParticipateRaffle participateRaffle = this.participateRaffle;
            rafflesProcessor$startRaffleParticipation$1.f110433l = this;
            rafflesProcessor$startRaffleParticipation$1.f110434m = function1;
            rafflesProcessor$startRaffleParticipation$1.f110437p = 1;
            objMo2346z = participateRaffle.mo2346z(str, str2, str3, rafflesProcessor$startRaffleParticipation$1);
            if (objMo2346z == objF) {
                return objF;
            }
            rafflesProcessor = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) rafflesProcessor$startRaffleParticipation$1.f110434m;
            rafflesProcessor = (RafflesProcessor) rafflesProcessor$startRaffleParticipation$1.f110433l;
            ResultKt.m150695b(objMo2346z);
        }
        Object value = ((Result) objMo2346z).getValue();
        if (Result.m150691i(value)) {
            rafflesProcessor._rafflesFlow.setValue((List) value);
        }
        Throwable thM150688e = Result.m150688e(value);
        if (thM150688e != null) {
            function1.invoke(thM150688e);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final Object m103539c(RaffleDto raffleDto, Continuation continuation) throws Throwable {
        if (this.closedRaffles.contains(raffleDto.getId())) {
            Object objM103543g = m103543g(continuation);
            return objM103543g == IntrinsicsKt.m151432f() ? objM103543g : Unit.f175455a;
        }
        this.removeRaffle.m103356c(raffleDto);
        if (raffleDto.getParticipation()) {
            Object objM103543g2 = m103543g(continuation);
            return objM103543g2 == IntrinsicsKt.m151432f() ? objM103543g2 : Unit.f175455a;
        }
        this.closedRaffles.add(raffleDto.getId());
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: d */
    public final void m103540d(String dataString) {
        if (KotlinExtensionsKt.m108754i(dataString != null ? Boolean.valueOf(StringsKt.m158007W(dataString, "/raffles?", false, 2, null)) : null)) {
            this._rafflesFlow.setValue(this.savedRaffles.invoke());
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m103541e(Continuation continuation) throws Throwable {
        this.prefs.m104932D(SBKey.DONT_SHOW_RAFFLES.f112592c, true);
        Iterator it = ((Iterable) this.rafflesFlow.getValue()).iterator();
        while (it.hasNext()) {
            this.removeRaffle.m103356c((RaffleDto) it.next());
        }
        Object objM103543g = m103543g(continuation);
        return objM103543g == IntrinsicsKt.m151432f() ? objM103543g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final StateFlow getRafflesFlow() {
        return this.rafflesFlow;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x012f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0174 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m103543g(Continuation continuation) throws Throwable {
        RafflesProcessor$initRaffles$1 rafflesProcessor$initRaffles$1;
        String strMo101051a;
        RafflesProcessor rafflesProcessor;
        boolean zAfter;
        boolean z2;
        String subscriptionEnd;
        String email;
        if (continuation instanceof RafflesProcessor$initRaffles$1) {
            rafflesProcessor$initRaffles$1 = (RafflesProcessor$initRaffles$1) continuation;
            int i3 = rafflesProcessor$initRaffles$1.f110432p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rafflesProcessor$initRaffles$1.f110432p = i3 - Integer.MIN_VALUE;
            } else {
                rafflesProcessor$initRaffles$1 = new RafflesProcessor$initRaffles$1(this, continuation);
            }
        } else {
            rafflesProcessor$initRaffles$1 = new RafflesProcessor$initRaffles$1(this, continuation);
        }
        Object objInvoke = rafflesProcessor$initRaffles$1.f110430n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = rafflesProcessor$initRaffles$1.f110432p;
        if (i4 != 0) {
            if (i4 == 1) {
                strMo101051a = (String) rafflesProcessor$initRaffles$1.f110429m;
                rafflesProcessor = (RafflesProcessor) rafflesProcessor$initRaffles$1.f110428l;
                ResultKt.m150695b(objInvoke);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objInvoke);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(objInvoke);
        String strM104927l = Preferences.m104927l(this.prefs, SBKey.REFRESHED_RAFFLE.f112658c, null, 2, null);
        strMo101051a = this.remoteConfig.mo101051a("current_raffle");
        if (!this.prefs.m104950k(SBKey.DONT_SHOW_RAFFLES.f112592c, false)) {
            DateTime dateTime = DateTime.f117260a;
            if (ExtensionsKt.m108729a(dateTime.m108206f(this.prefs), new Date()) > this.remoteConfig.mo101052b("raffle_days") && strMo101051a.length() > 0 && !Intrinsics.m151739e(strM104927l, strMo101051a) && this.regionManager.mo101050a() != Region.Other) {
                PurchasesChecker purchasesChecker = this.purchasesChecker;
                Profile profile = purchasesChecker.getProfile();
                UserDto userDto = (UserDto) profile.getUser().getValue();
                if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                    zAfter = false;
                } else {
                    try {
                        zAfter = dateTime.m108210k(subscriptionEnd).after(new Date());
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
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.home.vm.processor.RafflesProcessor$initRaffles$$inlined$isSubscribed$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.mo108403b();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.home.vm.processor.RafflesProcessor$initRaffles$$inlined$isSubscribed$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            final Product product3 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.mo108403b();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.home.vm.processor.RafflesProcessor$initRaffles$$inlined$isSubscribed$3
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.mo108403b();
                                z2 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.home.vm.processor.RafflesProcessor$initRaffles$$inlined$isSubscribed$4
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
                    ReceiveRaffles receiveRaffles = this.receiveRaffles;
                    List listE = CollectionsKt.m151033e(strMo101051a);
                    rafflesProcessor$initRaffles$1.f110428l = this;
                    rafflesProcessor$initRaffles$1.f110429m = strMo101051a;
                    rafflesProcessor$initRaffles$1.f110432p = 1;
                    objInvoke = receiveRaffles.invoke(listE, rafflesProcessor$initRaffles$1);
                    if (objInvoke == objF) {
                        return objF;
                    }
                    rafflesProcessor = this;
                }
                rafflesProcessor._rafflesFlow.setValue(rafflesProcessor.savedRaffles.invoke());
                rafflesProcessor$initRaffles$1.f110428l = null;
                rafflesProcessor$initRaffles$1.f110429m = null;
                rafflesProcessor$initRaffles$1.f110432p = 2;
                if (rafflesProcessor.m103545k(rafflesProcessor$initRaffles$1) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            }
        }
        rafflesProcessor = this;
        rafflesProcessor._rafflesFlow.setValue(rafflesProcessor.savedRaffles.invoke());
        rafflesProcessor$initRaffles$1.f110428l = null;
        rafflesProcessor$initRaffles$1.f110429m = null;
        rafflesProcessor$initRaffles$1.f110432p = 2;
        if (rafflesProcessor.m103545k(rafflesProcessor$initRaffles$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
        Object value = ((Result) objInvoke).getValue();
        if (Result.m150691i(value)) {
            rafflesProcessor.prefs.m104931C(SBKey.REFRESHED_RAFFLE.f112658c, strMo101051a);
        }
        rafflesProcessor._rafflesFlow.setValue(rafflesProcessor.savedRaffles.invoke());
        rafflesProcessor$initRaffles$1.f110428l = null;
        rafflesProcessor$initRaffles$1.f110429m = null;
        rafflesProcessor$initRaffles$1.f110432p = 2;
        if (rafflesProcessor.m103545k(rafflesProcessor$initRaffles$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX INFO: renamed from: h */
    public final Object m103544h(RaffleDto raffleDto, Function1 function1, Function1 function2, Continuation continuation) throws Throwable {
        UserDto userDto;
        boolean zAfter;
        String subscriptionEnd;
        String email;
        UserDto userDto2 = (UserDto) this.profile.getUser().getValue();
        UserDto userDto3 = (UserDto) this.profile.getUser().getValue();
        String email2 = userDto3 != null ? userDto3.getEmail() : null;
        if (userDto2 == null || email2 == null) {
            function1.invoke(new Function0() { // from class: com.kursx.smartbook.home.vm.processor.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RafflesProcessor.m103537i();
                }
            });
            return Unit.f175455a;
        }
        boolean z2 = false;
        this.prefs.m104932D(SBKey.DONT_SHOW_RAFFLES.f112592c, false);
        Profile profile = this.profile;
        UserDto userDto4 = (UserDto) profile.getUser().getValue();
        if (Intrinsics.m151739e(userDto4 != null ? userDto4.getSubscription() : null, Product.YEAR_SUBSCRIPTION.mo108386d())) {
            userDto = (UserDto) profile.getUser().getValue();
            if (userDto != null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                zAfter = false;
            } else {
                try {
                    zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                } catch (NumberFormatException e3) {
                    UserDto userDto5 = (UserDto) profile.getUser().getValue();
                    if (userDto5 == null || (email = userDto5.getEmail()) == null) {
                        email = "email";
                    }
                    LoggerKt.m108355b(e3, email);
                    zAfter = false;
                }
            }
            if (zAfter) {
                z2 = true;
            }
        } else {
            UserDto userDto6 = (UserDto) profile.getUser().getValue();
            if (Intrinsics.m151739e(userDto6 != null ? userDto6.getSubscription() : null, Product.YEAR_SUBSCRIPTION_1.mo108386d())) {
                userDto = (UserDto) profile.getUser().getValue();
                if (userDto != null) {
                    zAfter = false;
                } else {
                    zAfter = false;
                }
                if (zAfter) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Object objM103538j = m103538j(raffleDto.getId(), null, email2, function2, continuation);
            return objM103538j == IntrinsicsKt.m151432f() ? objM103538j : Unit.f175455a;
        }
        Router.DefaultImpls.m108934c(this.router, new DestinationActivity.Store(null, 1, null), null, false, false, null, 30, null);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m103545k(Continuation continuation) throws Throwable {
        RafflesProcessor$startRafflesReceiving$1 rafflesProcessor$startRafflesReceiving$1;
        RafflesProcessor rafflesProcessor;
        if (continuation instanceof RafflesProcessor$startRafflesReceiving$1) {
            rafflesProcessor$startRafflesReceiving$1 = (RafflesProcessor$startRafflesReceiving$1) continuation;
            int i3 = rafflesProcessor$startRafflesReceiving$1.f110441o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rafflesProcessor$startRafflesReceiving$1.f110441o = i3 - Integer.MIN_VALUE;
            } else {
                rafflesProcessor$startRafflesReceiving$1 = new RafflesProcessor$startRafflesReceiving$1(this, continuation);
            }
        } else {
            rafflesProcessor$startRafflesReceiving$1 = new RafflesProcessor$startRafflesReceiving$1(this, continuation);
        }
        Object objInvoke = rafflesProcessor$startRafflesReceiving$1.f110439m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = rafflesProcessor$startRafflesReceiving$1.f110441o;
        if (i4 == 0) {
            ResultKt.m150695b(objInvoke);
            if (((List) this.rafflesFlow.getValue()).isEmpty()) {
                return Unit.f175455a;
            }
            ReceiveRaffles receiveRaffles = this.receiveRaffles;
            Iterable iterable = (Iterable) this.rafflesFlow.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((RaffleDto) it.next()).getId());
            }
            rafflesProcessor$startRafflesReceiving$1.f110438l = this;
            rafflesProcessor$startRafflesReceiving$1.f110441o = 1;
            objInvoke = receiveRaffles.invoke(arrayList, rafflesProcessor$startRafflesReceiving$1);
            if (objInvoke == objF) {
                return objF;
            }
            rafflesProcessor = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rafflesProcessor = (RafflesProcessor) rafflesProcessor$startRafflesReceiving$1.f110438l;
            ResultKt.m150695b(objInvoke);
        }
        Object value = ((Result) objInvoke).getValue();
        if (Result.m150691i(value)) {
            rafflesProcessor._rafflesFlow.setValue((List) value);
        }
        return Unit.f175455a;
    }
}
