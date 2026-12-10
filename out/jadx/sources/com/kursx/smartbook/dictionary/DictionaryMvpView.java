package com.kursx.smartbook.dictionary;

import com.json.C14170v8;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.SynchronizationPossibilities;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0018\u001a\u00020\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/DictionaryMvpView;", "Lcom/kursx/smartbook/shared/mvp/MvpView;", "", C14170v8.h.f104147L, "", "v", "(I)V", "o", "", "cursorEmpty", "H", "(Z)V", "D", "()V", "u", "Lkotlinx/coroutines/Job;", "l", "(I)Lkotlinx/coroutines/Job;", "A", "Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", "setSynchronizationPossibilities", "(Lcom/kursx/smartbook/shared/SynchronizationPossibilities;)V", "synchronizationPossibilities", "Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface DictionaryMvpView extends MvpView {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static Job m102158a(DictionaryMvpView dictionaryMvpView, Function2 longProcess, Function1 function1, boolean z2) {
            Intrinsics.m151744j(longProcess, "longProcess");
            return MvpView.DefaultImpls.m108890c(dictionaryMvpView, longProcess, function1, z2);
        }

        /* JADX INFO: renamed from: b */
        public static void m102159b(DictionaryMvpView dictionaryMvpView, int i3) {
            MvpView.DefaultImpls.m108894g(dictionaryMvpView, i3);
        }

        /* JADX INFO: renamed from: c */
        public static void m102160c(DictionaryMvpView dictionaryMvpView, String message) {
            Intrinsics.m151744j(message, "message");
            MvpView.DefaultImpls.m108895h(dictionaryMvpView, message);
        }
    }

    /* JADX INFO: renamed from: A */
    void mo102077A(int position);

    /* JADX INFO: renamed from: D */
    void mo102082D();

    /* JADX INFO: renamed from: H */
    void mo102086H(boolean cursorEmpty);

    /* JADX INFO: renamed from: d */
    PurchasesChecker mo102094d();

    /* JADX INFO: renamed from: k */
    SynchronizationPossibilities mo102096k();

    /* JADX INFO: renamed from: l */
    Job mo102097l(int position);

    /* JADX INFO: renamed from: o */
    void mo102098o(int position);

    /* JADX INFO: renamed from: u */
    void mo102103u(int position);

    /* JADX INFO: renamed from: v */
    void mo102104v(int position);
}
