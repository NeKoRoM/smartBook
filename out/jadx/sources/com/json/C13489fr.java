package com.json;

import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.fr */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/fr;", "", "Lcom/ironsource/sd;", "applicationLifecycleService", "", "a", "Lcom/ironsource/kc;", "Lcom/ironsource/kc;", "calculator", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13489fr {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private C13658kc calculator;

    /* JADX INFO: renamed from: com.ironsource.fr$a */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, m150671d2 = {"Lcom/ironsource/fr$a;", "Lcom/ironsource/er;", "", "run", "<init>", "(Lcom/ironsource/fr;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    private final class a extends RunnableC13452er {
        public a() {
        }

        @Override // com.json.RunnableC13452er, java.lang.Runnable
        public void run() {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
            try {
                mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, getTimeInForeground());
            } catch (JSONException e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
            C14333zn.f104923P.mo94818a(new C13657kb(44, mediationAdditionalData));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m94727a(@NotNull InterfaceC14019sd applicationLifecycleService) {
        Intrinsics.m151744j(applicationLifecycleService, "applicationLifecycleService");
        this.calculator = new C13658kc(applicationLifecycleService, new a());
    }
}
