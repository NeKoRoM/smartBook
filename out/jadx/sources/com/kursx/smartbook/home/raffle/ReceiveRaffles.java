package com.kursx.smartbook.home.raffle;

import com.google.gson.Gson;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u000020\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001B+\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0001\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\f¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096B¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/home/raffle/ReceiveRaffles;", "Lkotlin/Function2;", "", "", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "Lcom/kursx/smartbook/home/raffle/RaffleDto;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/home/raffle/RafflesRepository;", "rafflesRepository", "Ljavax/inject/Provider;", "email", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/home/raffle/RafflesRepository;Ljavax/inject/Provider;)V", "ids", "c", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/home/raffle/RafflesRepository;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljavax/inject/Provider;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ReceiveRaffles implements Function2<List<? extends String>, Continuation<? super Result<? extends List<? extends RaffleDto>>>, Object>, SuspendFunction {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final RafflesRepository rafflesRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Provider email;

    /* JADX INFO: renamed from: com.kursx.smartbook.home.raffle.ReceiveRaffles$invoke$1 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.home.raffle.ReceiveRaffles", m151441f = "ReceiveRaffles.kt", m151442l = {21}, m151443m = "invoke-gIAlu-s")
    static final class C148081 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f110112l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f110113m;

        /* JADX INFO: renamed from: o */
        int f110115o;

        C148081(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f110113m = obj;
            this.f110115o |= Integer.MIN_VALUE;
            return ReceiveRaffles.this.invoke(null, this);
        }
    }

    public ReceiveRaffles(Preferences prefs, RafflesRepository rafflesRepository, Provider email) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(rafflesRepository, "rafflesRepository");
        Intrinsics.m151744j(email, "email");
        this.prefs = prefs;
        this.rafflesRepository = rafflesRepository;
        this.email = email;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final boolean m103350f(List list, RaffleDto it) {
        Intrinsics.m151744j(it, "it");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(((RaffleDto) it2.next()).getId());
        }
        return arrayList.contains(it.getId());
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object invoke(List list, Continuation continuation) throws Throwable {
        C148081 c148081;
        Object objM150685b;
        Throwable thM150688e;
        ReceiveRaffles receiveRaffles;
        List listN;
        if (continuation instanceof C148081) {
            c148081 = (C148081) continuation;
            int i3 = c148081.f110115o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c148081.f110115o = i3 - Integer.MIN_VALUE;
            } else {
                c148081 = new C148081(continuation);
            }
        } else {
            c148081 = new C148081(continuation);
        }
        Object objM103344b = c148081.f110113m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c148081.f110115o;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM103344b);
                Result.Companion companion = Result.INSTANCE;
                RafflesRepository rafflesRepository = this.rafflesRepository;
                String str = (String) this.email.get();
                if (str == null) {
                    listN = CollectionsKt.m151042n();
                } else {
                    c148081.f110112l = this;
                    c148081.f110115o = 1;
                    objM103344b = rafflesRepository.m103344b(list, str, c148081);
                    if (objM103344b == objF) {
                        return objF;
                    }
                    receiveRaffles = this;
                }
                objM150685b = Result.m150685b(listN);
                thM150688e = Result.m150688e(objM150685b);
                if (thM150688e != null) {
                    if (thM150688e instanceof HttpException) {
                        LoggerKt.m108356c(new SmartBookHttpException((HttpException) thM150688e, "ReceiveRaffles"), null, 2, null);
                    } else {
                        if (thM150688e instanceof IOException) {
                            throw thM150688e;
                        }
                        thM150688e.printStackTrace();
                    }
                }
                return Result.m150684a(objM150685b);
            }
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            receiveRaffles = (ReceiveRaffles) c148081.f110112l;
            ResultKt.m150695b(objM103344b);
            final List list2 = (List) objM103344b;
            List listM103346d = receiveRaffles.rafflesRepository.m103346d();
            if (listM103346d == null) {
                listM103346d = CollectionsKt.m151042n();
            }
            List listR1 = CollectionsKt.m151143r1(listM103346d);
            CollectionsKt.m151068M(listR1, new Function1() { // from class: com.kursx.smartbook.home.raffle.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ReceiveRaffles.m103350f(list2, (RaffleDto) obj));
                }
            });
            listR1.addAll(list2);
            Preferences preferences = receiveRaffles.prefs;
            SBKey.RAFFLES raffles = SBKey.RAFFLES.f112648c;
            String strM87090v = new Gson().m87090v(listR1);
            Intrinsics.m151743i(strM87090v, "toJson(...)");
            preferences.m104931C(raffles, strM87090v);
            listN = list2;
            objM150685b = Result.m150685b(listN);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null) {
            if (thM150688e instanceof HttpException) {
                LoggerKt.m108356c(new SmartBookHttpException((HttpException) thM150688e, "ReceiveRaffles"), null, 2, null);
            } else {
                if (thM150688e instanceof IOException) {
                    throw thM150688e;
                }
                thM150688e.printStackTrace();
            }
        }
        return Result.m150684a(objM150685b);
    }
}
