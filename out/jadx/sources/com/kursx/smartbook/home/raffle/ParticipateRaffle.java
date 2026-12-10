package com.kursx.smartbook.home.raffle;

import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\u0018\u000028\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001B\u0011\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ6\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000f0\u00042\u0006\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0096B¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/home/raffle/ParticipateRaffle;", "Lkotlin/Function4;", "", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "", "Lcom/kursx/smartbook/home/raffle/RaffleDto;", "", "Lcom/kursx/smartbook/home/raffle/RafflesRepository;", "rafflesRepository", "<init>", "(Lcom/kursx/smartbook/home/raffle/RafflesRepository;)V", "id", "orderId", "email", "", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/home/raffle/RafflesRepository;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ParticipateRaffle implements Function4<String, String, String, Continuation<? super Result<? extends List<? extends RaffleDto>>>, Object>, SuspendFunction {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final RafflesRepository rafflesRepository;

    public ParticipateRaffle(RafflesRepository rafflesRepository) {
        Intrinsics.m151744j(rafflesRepository, "rafflesRepository");
        this.rafflesRepository = rafflesRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final boolean m103331f(String str, RaffleDto it) {
        Intrinsics.m151744j(it, "it");
        return Intrinsics.m151739e(it.getId(), str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object mo2346z(String str, String str2, String str3, Continuation continuation) throws Throwable {
        ParticipateRaffle$invoke$1 participateRaffle$invoke$1;
        Object objM150685b;
        final String str4;
        ParticipateRaffle participateRaffle;
        if (continuation instanceof ParticipateRaffle$invoke$1) {
            participateRaffle$invoke$1 = (ParticipateRaffle$invoke$1) continuation;
            int i3 = participateRaffle$invoke$1.f110092p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                participateRaffle$invoke$1.f110092p = i3 - Integer.MIN_VALUE;
            } else {
                participateRaffle$invoke$1 = new ParticipateRaffle$invoke$1(this, continuation);
            }
        } else {
            participateRaffle$invoke$1 = new ParticipateRaffle$invoke$1(this, continuation);
        }
        Object objM103343a = participateRaffle$invoke$1.f110090n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = participateRaffle$invoke$1.f110092p;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM103343a);
                Result.Companion companion = Result.INSTANCE;
                RafflesRepository rafflesRepository = this.rafflesRepository;
                participateRaffle$invoke$1.f110088l = str;
                participateRaffle$invoke$1.f110089m = this;
                participateRaffle$invoke$1.f110092p = 1;
                objM103343a = rafflesRepository.m103343a(str, str2, str3, participateRaffle$invoke$1);
                if (objM103343a == objF) {
                    return objF;
                }
                str4 = str;
                participateRaffle = this;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                participateRaffle = (ParticipateRaffle) participateRaffle$invoke$1.f110089m;
                str4 = (String) participateRaffle$invoke$1.f110088l;
                ResultKt.m150695b(objM103343a);
            }
            RaffleDto raffleDto = (RaffleDto) objM103343a;
            List listM103346d = participateRaffle.rafflesRepository.m103346d();
            if (listM103346d == null) {
                listM103346d = CollectionsKt.m151042n();
            }
            List listR1 = CollectionsKt.m151143r1(listM103346d);
            CollectionsKt.m151068M(listR1, new Function1() { // from class: com.kursx.smartbook.home.raffle.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ParticipateRaffle.m103331f(str4, (RaffleDto) obj));
                }
            });
            listR1.add(raffleDto);
            participateRaffle.rafflesRepository.m103345c(listR1);
            objM150685b = Result.m150685b(listR1);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null) {
            if (thM150688e instanceof HttpException) {
                LoggerKt.m108356c(new SmartBookHttpException((HttpException) thM150688e, "ParticipateRaffle"), null, 2, null);
            } else {
                if (!(thM150688e instanceof IOException)) {
                    throw thM150688e;
                }
                thM150688e.printStackTrace();
            }
        }
        return Result.m150684a(objM150685b);
    }
}
