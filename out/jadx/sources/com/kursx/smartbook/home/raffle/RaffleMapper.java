package com.kursx.smartbook.home.raffle;

import com.json.C13371cr;
import com.kursx.smartbook.server.response.RaffleResponse;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/home/raffle/RaffleMapper;", "Lkotlin/Function1;", "Lcom/kursx/smartbook/server/response/RaffleResponse;", "Lcom/kursx/smartbook/home/raffle/RaffleDto;", "", "date", "<init>", "(Ljava/lang/String;)V", C13371cr.f99728n, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/server/response/RaffleResponse;)Lcom/kursx/smartbook/home/raffle/RaffleDto;", "Ljava/lang/String;", "getDate", "()Ljava/lang/String;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class RaffleMapper implements Function1<RaffleResponse, RaffleDto> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String date;

    public RaffleMapper(String date) {
        Intrinsics.m151744j(date, "date");
        this.date = date;
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RaffleDto invoke(RaffleResponse response) {
        Intrinsics.m151744j(response, "response");
        return new RaffleDto(response.getId(), response.getWinner(), response.getParticipation(), response.getParticipants(), response.getLink(), response.getName(), response.getBuild(), this.date);
    }
}
