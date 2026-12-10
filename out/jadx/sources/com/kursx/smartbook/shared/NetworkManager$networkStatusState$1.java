package com.kursx.smartbook.shared;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/kursx/smartbook/shared/NetworkManager$NetworkStatus;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.NetworkManager$networkStatusState$1", m151441f = "NetworkManager.kt", m151442l = {66}, m151443m = "invokeSuspend")
final class NetworkManager$networkStatusState$1 extends SuspendLambda implements Function2<ProducerScope<? super NetworkManager.NetworkStatus>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f117362l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f117363m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ NetworkManager f117364n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NetworkManager$networkStatusState$1(NetworkManager networkManager, Continuation continuation) {
        super(2, continuation);
        this.f117364n = networkManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m108361i(NetworkManager networkManager, NetworkManager$networkStatusState$1$connectivityCallback$1 networkManager$networkStatusState$1$connectivityCallback$1) {
        networkManager.connectivityManager.unregisterNetworkCallback(networkManager$networkStatusState$1$connectivityCallback$1);
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NetworkManager$networkStatusState$1 networkManager$networkStatusState$1 = new NetworkManager$networkStatusState$1(this.f117364n, continuation);
        networkManager$networkStatusState$1.f117363m = obj;
        return networkManager$networkStatusState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((NetworkManager$networkStatusState$1) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.net.ConnectivityManager$NetworkCallback, com.kursx.smartbook.shared.NetworkManager$networkStatusState$1$connectivityCallback$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f117362l;
        if (i3 == 0) {
            kotlin.ResultKt.m150695b(obj);
            final ProducerScope producerScope = (ProducerScope) this.f117363m;
            final ?? r2 = new ConnectivityManager.NetworkCallback() { // from class: com.kursx.smartbook.shared.NetworkManager$networkStatusState$1$connectivityCallback$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    Intrinsics.m151744j(network, "network");
                    producerScope.mo147629A(NetworkManager.NetworkStatus.Connected.f117359a);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    Intrinsics.m151744j(network, "network");
                    producerScope.mo147629A(NetworkManager.NetworkStatus.Disconnected.f117360a);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onUnavailable() {
                    producerScope.mo147629A(NetworkManager.NetworkStatus.Disconnected.f117360a);
                }
            };
            this.f117364n.connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).build(), (ConnectivityManager.NetworkCallback) r2);
            final NetworkManager networkManager = this.f117364n;
            Function0 function0 = new Function0() { // from class: com.kursx.smartbook.shared.b0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NetworkManager$networkStatusState$1.m108361i(networkManager, r2);
                }
            };
            this.f117362l = 1;
            if (ProduceKt.m158981a(producerScope, function0, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
