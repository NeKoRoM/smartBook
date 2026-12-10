package com.kursx.smartbook.home.raffle;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/home/raffle/RemoveRaffle;", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/raffle/RaffleDto;", "", "Lcom/kursx/smartbook/home/raffle/RafflesRepository;", "rafflesRepository", "<init>", "(Lcom/kursx/smartbook/home/raffle/RafflesRepository;)V", "raffle", "c", "(Lcom/kursx/smartbook/home/raffle/RaffleDto;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/home/raffle/RafflesRepository;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class RemoveRaffle implements Function1<RaffleDto, Unit> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final RafflesRepository rafflesRepository;

    public RemoveRaffle(RafflesRepository rafflesRepository) {
        Intrinsics.m151744j(rafflesRepository, "rafflesRepository");
        this.rafflesRepository = rafflesRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final boolean m103355f(RaffleDto raffleDto, RaffleDto it) {
        Intrinsics.m151744j(it, "it");
        return Intrinsics.m151739e(it.getName(), raffleDto.getName());
    }

    /* JADX INFO: renamed from: c */
    public void m103356c(final RaffleDto raffle) {
        List listN;
        Intrinsics.m151744j(raffle, "raffle");
        List listM103346d = this.rafflesRepository.m103346d();
        if (listM103346d == null || (listN = CollectionsKt.m151143r1(listM103346d)) == null) {
            listN = null;
        } else {
            CollectionsKt.m151068M(listN, new Function1() { // from class: com.kursx.smartbook.home.raffle.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(RemoveRaffle.m103355f(raffle, (RaffleDto) obj));
                }
            });
        }
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        this.rafflesRepository.m103345c(listN);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m103356c((RaffleDto) obj);
        return Unit.f175455a;
    }
}
