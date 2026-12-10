package com.kursx.smartbook.p211db.dao;

import com.applovin.sdk.AppLovinEventTypes;
import com.json.C12918ad;
import com.json.C13474fc;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.LangEntity;
import com.kursx.smartbook.shared.model.C15665SB;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H¦@¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\bH&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\bH&¢\u0006\u0004\b\u0017\u0010\u0016J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0018H&¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H&¢\u0006\u0004\b%\u0010\u001dJ\u000f\u0010'\u001a\u00020&H&¢\u0006\u0004\b'\u0010(J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H¦@¢\u0006\u0004\b)\u0010\u0012¨\u0006*"}, m150671d2 = {"Lcom/kursx/smartbook/db/dao/BooksDao;", "", "Lcom/kursx/smartbook/shared/model/SB;", "sb", "Lcom/kursx/smartbook/db/table/BookEntity;", "e", "(Lcom/kursx/smartbook/shared/model/SB;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "book", "", "i", "(Lcom/kursx/smartbook/db/table/BookEntity;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "o", "", "l", "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "id", "f", "(I)Lcom/kursx/smartbook/db/table/BookEntity;", "j", "", C13474fc.c.f100190b, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lcom/kursx/smartbook/db/table/BookEntity;", C13832nb.f102296q, "()Ljava/util/List;", "Lcom/kursx/smartbook/db/table/LangEntity;", C12918ad.f95477p, "g", "(Lcom/kursx/smartbook/db/table/LangEntity;)V", AppLovinEventTypes.USER_COMPLETED_LEVEL, TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;)V", "a", "", "h", "()J", "m", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface BooksDao {
    /* JADX INFO: renamed from: a */
    List mo101435a();

    /* JADX INFO: renamed from: b */
    BookEntity mo101436b(String fileName);

    /* JADX INFO: renamed from: c */
    Object mo101437c(Continuation continuation);

    /* JADX INFO: renamed from: d */
    int mo101438d(BookEntity book);

    /* JADX INFO: renamed from: e */
    Object mo101439e(C15665SB c15665sb, Continuation continuation);

    /* JADX INFO: renamed from: f */
    BookEntity mo101440f(int id);

    /* JADX INFO: renamed from: g */
    void mo101441g(LangEntity lang);

    /* JADX INFO: renamed from: h */
    long mo101442h();

    /* JADX INFO: renamed from: i */
    int mo101443i(BookEntity book);

    /* JADX INFO: renamed from: j */
    BookEntity mo101444j(int id);

    /* JADX INFO: renamed from: k */
    Object mo101445k(Continuation continuation);

    /* JADX INFO: renamed from: l */
    void mo101446l(BookEntity book);

    /* JADX INFO: renamed from: m */
    Object mo101447m(Continuation continuation);

    /* JADX INFO: renamed from: n */
    List mo101448n();

    /* JADX INFO: renamed from: o */
    int mo101449o(BookEntity book);

    /* JADX INFO: renamed from: p */
    void mo101450p(String fileName, String level);
}
