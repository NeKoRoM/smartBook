package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.networktasks.internal.ConfigProvider;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Al */
/* JADX INFO: loaded from: classes4.dex */
public final class C23351Al implements UnderlyingNetworkTask {

    /* JADX INFO: renamed from: a */
    public final C23401Cl f162966a;

    /* JADX INFO: renamed from: b */
    public C24085el f162967b;

    /* JADX INFO: renamed from: c */
    public EnumC23594Kk f162968c;

    /* JADX INFO: renamed from: d */
    public final RequestDataHolder f162969d;

    /* JADX INFO: renamed from: e */
    public final ConfigProvider f162970e;

    /* JADX INFO: renamed from: f */
    public final ResponseDataHolder f162971f;

    /* JADX INFO: renamed from: g */
    public final FullUrlFormer f162972g;

    /* JADX INFO: renamed from: h */
    public final C23785Sk f162973h;

    public C23351Al(C23401Cl c23401Cl, C23785Sk c23785Sk, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, ConfigProvider configProvider) {
        this.f162966a = c23401Cl;
        this.f162973h = c23785Sk;
        this.f162969d = requestDataHolder;
        this.f162971f = responseDataHolder;
        this.f162970e = configProvider;
        this.f162972g = fullUrlFormer;
        fullUrlFormer.setHosts(((C24032cl) configProvider.getConfig()).m145005k());
    }

    public C23351Al(@NonNull C23401Cl c23401Cl, @NonNull FullUrlFormer<C24032cl> fullUrlFormer, @NonNull RequestDataHolder requestDataHolder, @NonNull ResponseDataHolder responseDataHolder, @NonNull ConfigProvider<C24032cl> configProvider) {
        this(c23401Cl, new C23785Sk(), fullUrlFormer, requestDataHolder, responseDataHolder, configProvider);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final String description() {
        return "Startup task for component: " + this.f162966a.f163069a.f163130f.toString();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final FullUrlFormer<?> getFullUrlFormer() {
        return this.f162972g;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final RequestDataHolder getRequestDataHolder() {
        return this.f162969d;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final ResponseDataHolder getResponseDataHolder() {
        return this.f162971f;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @Nullable
    public final RetryPolicyConfig getRetryPolicyConfig() {
        return ((C24032cl) this.f162970e.getConfig()).getRetryPolicyConfig();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @Nullable
    public final SSLSocketFactory getSslSocketFactory() {
        ((C23375Bk) C24235ka.f165164C.m145392x()).getClass();
        return null;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onCreateTask() {
        this.f162969d.setHeader("Accept-Encoding", "encrypted");
        return this.f162966a.m144051g();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPerformRequest() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPostRequestComplete(boolean z2) {
        if (z2) {
            return;
        }
        this.f162968c = EnumC23594Kk.PARSE;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onRequestComplete() {
        C24085el c24085elM144572a = this.f162973h.handle(this.f162971f);
        this.f162967b = c24085elM144572a;
        return c24085elM144572a != null;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onRequestError(@Nullable Throwable th) {
        this.f162968c = EnumC23594Kk.NETWORK;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onShouldNotExecute() {
        this.f162968c = EnumC23594Kk.NETWORK;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onSuccessfulTaskFinished() {
        if (this.f162967b == null || this.f162971f.getResponseHeaders() == null) {
            return;
        }
        this.f162966a.m144042a(this.f162967b, (C24032cl) this.f162970e.getConfig(), this.f162971f.getResponseHeaders());
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskAdded() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskFinished() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskRemoved() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onUnsuccessfulTaskFinished() {
        if (this.f162968c == null) {
            this.f162968c = EnumC23594Kk.UNKNOWN;
        }
        this.f162966a.m144040a(this.f162968c);
    }
}
