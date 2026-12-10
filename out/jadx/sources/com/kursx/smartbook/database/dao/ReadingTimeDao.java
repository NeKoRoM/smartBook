package com.kursx.smartbook.database.dao;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0006\u0010\u0004JD\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0011\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tH¦@¢\u0006\u0004\b\u0016\u0010\u0004J\u0018\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0017\u0010\u0015J \u0010\u0018\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u001a\u0010\u0015J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\f\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u001b\u0010\u0015J\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001c\u001a\u00020\tH¦@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u001f\u001a\u00020\u0002H¦@¢\u0006\u0004\b \u0010\u0015J8\u0010\"\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H¦@¢\u0006\u0004\b\"\u0010#J8\u0010$\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H¦@¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0005H¦@¢\u0006\u0004\b%\u0010\u0004J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H¦@¢\u0006\u0004\b&\u0010\u0004¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/database/dao/ReadingTimeDao;", "", "", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "book", "translation", "", "seconds", "clicks", "date", "", "sent", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dateTo", "", "Ltables/Reading_time_v2;", "g", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "l", "m", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "o", "id", "f", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "like", "c", "today", C13832nb.f102296q, "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "e", "h", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface ReadingTimeDao {

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: a */
    Object mo101192a(String str, Continuation continuation);

    /* JADX INFO: renamed from: c */
    Object mo101193c(String str, Continuation continuation);

    /* JADX INFO: renamed from: d */
    Object mo101194d(Continuation continuation);

    /* JADX INFO: renamed from: e */
    Object mo101195e(Continuation continuation);

    /* JADX INFO: renamed from: f */
    Object mo101196f(int i3, Continuation continuation);

    /* JADX INFO: renamed from: g */
    Object mo101197g(String str, Continuation continuation);

    /* JADX INFO: renamed from: h */
    Object mo101198h(Continuation continuation);

    /* JADX INFO: renamed from: i */
    Object mo101199i(Continuation continuation);

    /* JADX INFO: renamed from: j */
    Object mo101200j(int i3, int i4, String str, String str2, String str3, Continuation continuation);

    /* JADX INFO: renamed from: k */
    Object mo101201k(Continuation continuation);

    /* JADX INFO: renamed from: l */
    Object mo101202l(String str, Continuation continuation);

    /* JADX INFO: renamed from: m */
    Object mo101203m(String str, String str2, Continuation continuation);

    /* JADX INFO: renamed from: n */
    Object mo101204n(int i3, int i4, String str, String str2, String str3, Continuation continuation);

    /* JADX INFO: renamed from: o */
    Object mo101205o(String str, Continuation continuation);

    /* JADX INFO: renamed from: p */
    Object mo101206p(String str, String str2, int i3, int i4, String str3, boolean z2, Continuation continuation);
}
