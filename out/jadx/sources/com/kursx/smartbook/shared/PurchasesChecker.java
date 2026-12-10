package com.kursx.smartbook.shared;

import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\n\bf\u0018\u0000 \u00052\u00020\u0001:\u0001'J\u001b\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J.\u0010\u000b\u001a\u00020\t2\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H¦@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\"\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001e0\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001c\u0010&\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/shared/PurchasesChecker;", "", "Lkotlin/Pair;", "", "", "a", "()Lkotlin/Pair;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "refreshScreen", "e", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/shared/EncrDataImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/shared/EncrDataImpl;", "secretPrefs", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "f", "()Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Lcom/kursx/smartbook/shared/Profile;", "getProfile", "()Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "", "c", "()Ljava/lang/String;", "subscriptionUpdateToken", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "g", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "purchasesJson", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "setHasFakeOrderId", "(Z)V", "hasFakeOrderId", "Companion", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface PurchasesChecker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f117402a;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/shared/PurchasesChecker$Companion;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Boolean;)V", "cancelledSubscription", "c", "a", "cancelledPremium", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f117402a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static Boolean cancelledSubscription;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static Boolean cancelledPremium;

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m108409a() {
            return cancelledPremium;
        }

        /* JADX INFO: renamed from: b */
        public final Boolean m108410b() {
            return cancelledSubscription;
        }

        /* JADX INFO: renamed from: c */
        public final void m108411c(Boolean bool) {
            cancelledPremium = bool;
        }

        /* JADX INFO: renamed from: d */
        public final void m108412d(Boolean bool) {
            cancelledSubscription = bool;
        }
    }

    /* JADX INFO: renamed from: a */
    Pair mo108402a();

    /* JADX INFO: renamed from: b */
    EncrDataImpl mo108403b();

    /* JADX INFO: renamed from: c */
    String mo108404c();

    /* JADX INFO: renamed from: d */
    boolean mo108405d();

    /* JADX INFO: renamed from: e */
    Object mo108406e(Function1 function1, Continuation continuation);

    /* JADX INFO: renamed from: f */
    RegionManagerImpl mo108407f();

    /* JADX INFO: renamed from: g */
    MutableStateFlow mo108408g();

    Profile getProfile();
}
