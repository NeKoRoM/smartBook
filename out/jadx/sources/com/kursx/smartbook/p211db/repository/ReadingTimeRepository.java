package com.kursx.smartbook.p211db.repository;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J@\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH¦@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0018\u0010\u000fJ8\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u001b\u0010\u0017J\u0018\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u001c\u0010\u0017J \u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010 \u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0002H¦@¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\"\u0010\u0017J\u0018\u0010#\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b#\u0010\u0017J\u0010\u0010$\u001a\u00020\u0005H¦@¢\u0006\u0004\b$\u0010\u000fJ\u0010\u0010%\u001a\u00020\u0002H¦@¢\u0006\u0004\b%\u0010\u000fJ\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00142\u0006\u0010\b\u001a\u00020\u0002H¦@¢\u0006\u0004\b'\u0010\u0017J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\u00142\u0006\u0010(\u001a\u00020\u0002H¦@¢\u0006\u0004\b)\u0010\u0017J\u001f\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u00020*j\b\u0012\u0004\u0012\u00020\u0002`+H&¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0005H&¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\rH&¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\rH¦@¢\u0006\u0004\b4\u0010\u000fJ\u0016\u00106\u001a\b\u0012\u0004\u0012\u00020\u000505H¦@¢\u0006\u0004\b6\u0010\u000f¨\u00067"}, m150671d2 = {"Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "", "", "book", "translation", "", "seconds", "clicks", "date", "", "sent", "t", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "f", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dateTo", "", "Lcom/kursx/smartbook/db/table/ReadingTimeEntity;", "g", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_K, "j", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "s", "bookNameId", "o", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", TtmlNode.TAG_P, "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/dto/ReadingTimeDto;", "v", "like", "c", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "r", "()Ljava/util/ArrayList;", "l", "(Ljava/lang/String;)V", C13832nb.f102296q, "()I", CampaignEx.JSON_KEY_AD_Q, "()V", "e", "", "h", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface ReadingTimeRepository {
    /* JADX INFO: renamed from: a */
    Object mo101595a(String str, Continuation continuation);

    /* JADX INFO: renamed from: b */
    Object mo101596b(Continuation continuation);

    /* JADX INFO: renamed from: c */
    Object mo101597c(String str, Continuation continuation);

    /* JADX INFO: renamed from: d */
    Object mo101598d(Continuation continuation);

    /* JADX INFO: renamed from: e */
    Object mo101599e(Continuation continuation);

    /* JADX INFO: renamed from: f */
    Object mo101600f(int i3, Continuation continuation);

    /* JADX INFO: renamed from: g */
    Object mo101601g(String str, Continuation continuation);

    /* JADX INFO: renamed from: h */
    Object mo101602h(Continuation continuation);

    /* JADX INFO: renamed from: i */
    Object mo101603i(Continuation continuation);

    /* JADX INFO: renamed from: j */
    Object mo101604j(int i3, int i4, String str, String str2, String str3, Continuation continuation);

    /* JADX INFO: renamed from: k */
    Object mo101605k(Continuation continuation);

    /* JADX INFO: renamed from: l */
    void mo101606l(String book);

    /* JADX INFO: renamed from: m */
    Object mo101607m(String str, Continuation continuation);

    /* JADX INFO: renamed from: n */
    int mo101608n();

    /* JADX INFO: renamed from: o */
    Object mo101609o(String str, String str2, Continuation continuation);

    /* JADX INFO: renamed from: p */
    Object mo101610p(String str, Continuation continuation);

    /* JADX INFO: renamed from: q */
    void mo101611q();

    /* JADX INFO: renamed from: r */
    ArrayList mo101612r();

    /* JADX INFO: renamed from: s */
    Object mo101613s(String str, Continuation continuation);

    /* JADX INFO: renamed from: t */
    Object mo101614t(String str, String str2, int i3, int i4, String str3, boolean z2, Continuation continuation);

    /* JADX INFO: renamed from: u */
    Object mo101615u(int i3, int i4, String str, Continuation continuation);

    /* JADX INFO: renamed from: v */
    Object mo101616v(String str, Continuation continuation);
}
