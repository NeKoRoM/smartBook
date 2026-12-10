package com.kursx.smartbook.database.repository;

import com.kursx.smartbook.entities.Direction;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000fH&¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0019\u0010\u0016J\u0018\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u001d0\u001c2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u001d2\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b \u0010\u001bJ\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u001dH¦@¢\u0006\u0004\b!\u0010\u0004J\u0010\u0010\"\u001a\u00020\u000bH¦@¢\u0006\u0004\b\"\u0010\u0004¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "i", "(Lcom/kursx/smartbook/entities/Direction;)Z", "checked", "", "e", "(Z)V", "Lkotlinx/coroutines/flow/SharedFlow;", "", "j", "(Lcom/kursx/smartbook/entities/Direction;)Lkotlinx/coroutines/flow/SharedFlow;", "word", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;)Ljava/lang/Boolean;", "h", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;)V", "m", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "c", "(Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/Flow;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/entities/Direction;)Lkotlinx/coroutines/flow/Flow;", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface KnownWordsRepository {
    /* JADX INFO: renamed from: a */
    Object mo101289a(Continuation continuation);

    /* JADX INFO: renamed from: b */
    Object mo101290b(Continuation continuation);

    /* JADX INFO: renamed from: c */
    Object mo101291c(Direction direction, Continuation continuation);

    /* JADX INFO: renamed from: d */
    Flow mo101292d(Direction direction);

    /* JADX INFO: renamed from: e */
    void mo101293e(boolean checked);

    /* JADX INFO: renamed from: f */
    Object mo101294f(Direction direction, Continuation continuation);

    /* JADX INFO: renamed from: g */
    Object mo101295g(Continuation continuation);

    /* JADX INFO: renamed from: h */
    void mo101296h(String word, Direction direction);

    /* JADX INFO: renamed from: i */
    boolean mo101297i(Direction direction);

    /* JADX INFO: renamed from: j */
    SharedFlow mo101298j(Direction direction);

    /* JADX INFO: renamed from: k */
    Boolean mo101299k(Direction direction, String word);

    /* JADX INFO: renamed from: l */
    void mo101300l(String word, Direction direction);

    /* JADX INFO: renamed from: m */
    Object mo101301m(String str, Direction direction, Continuation continuation);
}
