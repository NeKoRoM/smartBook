package com.kursx.smartbook.shared;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes12.dex */
@Singleton
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/shared/NetworkManager;", "", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/net/ConnectivityManager;", "Landroid/net/ConnectivityManager;", "connectivityManager", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/kursx/smartbook/shared/NetworkManager$NetworkStatus;", "c", "Lkotlinx/coroutines/flow/StateFlow;", "getNetworkStatusState", "()Lkotlinx/coroutines/flow/StateFlow;", "networkStatusState", "NetworkStatus", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NetworkManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final StateFlow networkStatusState;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/shared/NetworkManager$NetworkStatus;", "", "<init>", "()V", "Unknown", "Connected", "Disconnected", "Lcom/kursx/smartbook/shared/NetworkManager$NetworkStatus$Connected;", "Lcom/kursx/smartbook/shared/NetworkManager$NetworkStatus$Disconnected;", "Lcom/kursx/smartbook/shared/NetworkManager$NetworkStatus$Unknown;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class NetworkStatus {

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/NetworkManager$NetworkStatus$Connected;", "Lcom/kursx/smartbook/shared/NetworkManager$NetworkStatus;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Connected extends NetworkStatus {

            /* JADX INFO: renamed from: a */
            public static final Connected f117359a = new Connected();

            private Connected() {
                super(null);
            }
        }

        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/NetworkManager$NetworkStatus$Disconnected;", "Lcom/kursx/smartbook/shared/NetworkManager$NetworkStatus;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Disconnected extends NetworkStatus {

            /* JADX INFO: renamed from: a */
            public static final Disconnected f117360a = new Disconnected();

            private Disconnected() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/NetworkManager$NetworkStatus$Unknown;", "Lcom/kursx/smartbook/shared/NetworkManager$NetworkStatus;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Unknown extends NetworkStatus {

            /* JADX INFO: renamed from: a */
            public static final Unknown f117361a = new Unknown();

            private Unknown() {
                super(null);
            }
        }

        private NetworkStatus() {
        }

        public /* synthetic */ NetworkStatus(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public NetworkManager(Context context, CoroutineScope applicationScope) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(applicationScope, "applicationScope");
        this.context = context;
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
        this.networkStatusState = FlowKt.m159094Z(FlowKt.m159077I(FlowKt.m159117r(FlowKt.m159105f(new NetworkManager$networkStatusState$1(this, null))), Dispatchers.m158454b()), applicationScope, SharingStarted.Companion.m159295b(SharingStarted.INSTANCE, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, 0L, 2, null), NetworkStatus.Unknown.f117361a);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m108359b() {
        NetworkInfo activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected();
    }
}
