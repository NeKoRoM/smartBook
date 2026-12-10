package com.json;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.json.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.af */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0005\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u0005\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/af;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "a", "(Ljava/lang/Object;)V", "", "instanceId", "(Ljava/lang/String;Ljava/lang/Object;)V", "(Ljava/lang/String;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13286af<T> {

    /* JADX INFO: renamed from: com.ironsource.af$a */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\nR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/af$a;", "Lcom/ironsource/af;", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyInterstitialListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "a", "", "instanceId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/ze;", "Lcom/ironsource/ze;", "defaultListener", "", "Ljava/util/Map;", "listenerWrappers", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class a implements InterfaceC13286af<ISDemandOnlyInterstitialListener> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private C14324ze defaultListener = new C14324ze();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final Map<String, C14324ze> listenerWrappers = new HashMap();

        @Override // com.json.InterfaceC13286af
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo93538a(@NotNull ISDemandOnlyInterstitialListener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.defaultListener.mo93686a(listener);
            Iterator<T> it = this.listenerWrappers.keySet().iterator();
            while (it.hasNext()) {
                C14324ze c14324ze = this.listenerWrappers.get((String) it.next());
                if (c14324ze != null) {
                    c14324ze.mo93686a(listener);
                }
            }
        }

        @Override // com.json.InterfaceC13286af
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo93539a(@NotNull String instanceId, @NotNull ISDemandOnlyInterstitialListener listener) {
            Intrinsics.m151744j(instanceId, "instanceId");
            Intrinsics.m151744j(listener, "listener");
            if (!this.listenerWrappers.containsKey(instanceId)) {
                this.listenerWrappers.put(instanceId, new C14324ze(listener));
                return;
            }
            C14324ze c14324ze = this.listenerWrappers.get(instanceId);
            if (c14324ze != null) {
                c14324ze.mo93686a(listener);
            }
        }

        @Override // com.json.InterfaceC13286af
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ISDemandOnlyInterstitialListener mo93537a(@NotNull String instanceId) {
            Intrinsics.m151744j(instanceId, "instanceId");
            C14324ze c14324ze = this.listenerWrappers.get(instanceId);
            return c14324ze != null ? c14324ze : this.defaultListener;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.af$b */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\nR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/af$b;", "Lcom/ironsource/af;", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyRewardedVideoListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "a", "", "instanceId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/cf;", "Lcom/ironsource/cf;", "defaultListener", "", "Ljava/util/Map;", "listenerWrappers", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class b implements InterfaceC13286af<ISDemandOnlyRewardedVideoListener> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private C13359cf defaultListener = new C13359cf();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final Map<String, C13359cf> listenerWrappers = new HashMap();

        @Override // com.json.InterfaceC13286af
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo93538a(@NotNull ISDemandOnlyRewardedVideoListener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.defaultListener.mo93686a(listener);
            Iterator<T> it = this.listenerWrappers.keySet().iterator();
            while (it.hasNext()) {
                C13359cf c13359cf = this.listenerWrappers.get((String) it.next());
                if (c13359cf != null) {
                    c13359cf.mo93686a(listener);
                }
            }
        }

        @Override // com.json.InterfaceC13286af
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo93539a(@NotNull String instanceId, @NotNull ISDemandOnlyRewardedVideoListener listener) {
            Intrinsics.m151744j(instanceId, "instanceId");
            Intrinsics.m151744j(listener, "listener");
            if (!this.listenerWrappers.containsKey(instanceId)) {
                this.listenerWrappers.put(instanceId, new C13359cf(listener));
                return;
            }
            C13359cf c13359cf = this.listenerWrappers.get(instanceId);
            if (c13359cf != null) {
                c13359cf.mo93686a(listener);
            }
        }

        @Override // com.json.InterfaceC13286af
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ISDemandOnlyRewardedVideoListener mo93537a(@NotNull String instanceId) {
            Intrinsics.m151744j(instanceId, "instanceId");
            C13359cf c13359cf = this.listenerWrappers.get(instanceId);
            return c13359cf != null ? c13359cf : this.defaultListener;
        }
    }

    /* JADX INFO: renamed from: a */
    T mo93537a(@NotNull String instanceId);

    /* JADX INFO: renamed from: a */
    void mo93538a(T listener);

    /* JADX INFO: renamed from: a */
    void mo93539a(@NotNull String instanceId, T listener);
}
