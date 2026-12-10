package com.json;

import android.content.Context;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.InitListener;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.t0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\u000f"}, m150671d2 = {"Lcom/ironsource/t0;", "Lcom/ironsource/s0;", "Landroid/content/Context;", "context", "Lcom/ironsource/vg;", "initConfig", "Lcom/unity3d/ironsourceads/InitListener;", "initListener", "", "a", "Lcom/ironsource/im;", "Lcom/ironsource/im;", "networkInitApi", "<init>", "(Lcom/ironsource/im;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14088t0 implements InterfaceC14006s0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13595im networkInitApi;

    /* JADX INFO: renamed from: com.ironsource.t0$a */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, m150671d2 = {"com/ironsource/t0$a", "Lcom/ironsource/fn;", "", "onSuccess", "Lcom/ironsource/rf;", "error", "onFail", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13485fn {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InitConfig f103619a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InitListener f103620b;

        a(InitConfig initConfig, InitListener initListener) {
            this.f103619a = initConfig;
            this.f103620b = initListener;
        }

        @Override // com.json.InterfaceC13485fn
        public void onFail(@NotNull C13984rf error) {
            Intrinsics.m151744j(error, "error");
            IronLog.ADAPTER_API.verbose("initSDKWithNetworkConfigurations error: " + error);
            this.f103620b.onInitFailed(C13547hb.f100549a.m95118a(new IronSourceError(error.m97734a(), error.m97735b())));
        }

        @Override // com.json.InterfaceC13485fn
        public void onSuccess() {
            IronLog ironLog = IronLog.ADAPTER_API;
            ironLog.verbose("initSDKWithNetworkConfigurations success");
            StringBuilder sb = new StringBuilder();
            sb.append("controllerURL = ");
            InterfaceC13969r0 applicationConfig = this.f103619a.getApplicationConfig();
            sb.append(applicationConfig != null ? applicationConfig.mo97660c() : null);
            ironLog.verbose(sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("controllerConfig = ");
            InterfaceC13969r0 applicationConfig2 = this.f103619a.getApplicationConfig();
            sb2.append(applicationConfig2 != null ? applicationConfig2.mo97658a() : null);
            ironLog.verbose(sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append("debugMode = ");
            InterfaceC13969r0 applicationConfig3 = this.f103619a.getApplicationConfig();
            sb3.append(applicationConfig3 != null ? Integer.valueOf(applicationConfig3.mo97659b()) : null);
            ironLog.verbose(sb3.toString());
            ironLog.verbose("applicationKey = " + this.f103619a.m98685d());
            ironLog.verbose("userId = " + this.f103619a.m98689h());
            this.f103620b.onInitSuccess();
        }
    }

    public C14088t0(@NotNull InterfaceC13595im networkInitApi) {
        Intrinsics.m151744j(networkInitApi, "networkInitApi");
        this.networkInitApi = networkInitApi;
    }

    @Override // com.json.InterfaceC14006s0
    /* JADX INFO: renamed from: a */
    public void mo97789a(@NotNull Context context, @NotNull InitConfig initConfig, @NotNull InitListener initListener) {
        JSONObject jSONObjectMo97658a;
        String strMo97660c;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(initConfig, "initConfig");
        Intrinsics.m151744j(initListener, "initListener");
        InterfaceC13595im interfaceC13595im = this.networkInitApi;
        InterfaceC13969r0 applicationConfig = initConfig.getApplicationConfig();
        interfaceC13595im.mo95372a(applicationConfig != null ? applicationConfig.mo97659b() : 0);
        InterfaceC13969r0 applicationConfig2 = initConfig.getApplicationConfig();
        if (applicationConfig2 != null && (strMo97660c = applicationConfig2.mo97660c()) != null) {
            this.networkInitApi.mo95376b(strMo97660c);
        }
        InterfaceC13969r0 applicationConfig3 = initConfig.getApplicationConfig();
        if (applicationConfig3 != null && (jSONObjectMo97658a = applicationConfig3.mo97658a()) != null) {
            InterfaceC13595im interfaceC13595im2 = this.networkInitApi;
            String string = jSONObjectMo97658a.toString();
            Intrinsics.m151743i(string, "applicationConfig.toString()");
            interfaceC13595im2.mo95375a(string);
        }
        Map<String, String> mapM94928a = new C13521gm().m94928a();
        this.networkInitApi.mo95374a(new a(initConfig, initListener));
        this.networkInitApi.mo95373a(context, initConfig.m98685d(), initConfig.m98689h(), mapM94928a);
    }
}
