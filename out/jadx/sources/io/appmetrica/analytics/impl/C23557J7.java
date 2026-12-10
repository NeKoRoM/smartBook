package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.J7 */
/* JADX INFO: loaded from: classes11.dex */
public final class C23557J7 {

    /* JADX INFO: renamed from: a */
    public final boolean f163430a;

    /* JADX INFO: renamed from: b */
    public DeferredDeeplinkListener f163431b;

    /* JADX INFO: renamed from: c */
    public DeferredDeeplinkParametersListener f163432c;

    /* JADX INFO: renamed from: d */
    public C23509H7 f163433d;

    public C23557J7(boolean z2) {
        this.f163430a = z2;
    }

    /* JADX INFO: renamed from: a */
    public final void m144279a() {
        C23509H7 c23509h7 = this.f163433d;
        if (c23509h7 != null) {
            String str = c23509h7.f163340b;
            if (str == null) {
                if (c23509h7.f163341c != null) {
                    m144280a(2);
                    return;
                } else {
                    m144280a(3);
                    return;
                }
            }
            DeferredDeeplinkListener deferredDeeplinkListener = this.f163431b;
            if (deferredDeeplinkListener != null) {
                deferredDeeplinkListener.onDeeplinkLoaded(str);
                this.f163431b = null;
            }
            if (AbstractC24168hn.m145267a(this.f163433d.f163339a)) {
                String str2 = this.f163433d.f163341c;
                DeferredDeeplinkParametersListener deferredDeeplinkParametersListener = this.f163432c;
                if (deferredDeeplinkParametersListener != null) {
                    deferredDeeplinkParametersListener.onError(DeferredDeeplinkParametersListener.Error.PARSE_ERROR, (String) WrapUtils.getOrDefault(str2, ""));
                    this.f163432c = null;
                    return;
                }
                return;
            }
            Map<String, String> map = this.f163433d.f163339a;
            DeferredDeeplinkParametersListener deferredDeeplinkParametersListener2 = this.f163432c;
            if (deferredDeeplinkParametersListener2 != null) {
                deferredDeeplinkParametersListener2.onParametersLoaded(map);
                this.f163432c = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144280a(int i3) {
        DeferredDeeplinkParametersListener.Error error;
        DeferredDeeplinkListener.Error error2;
        C23509H7 c23509h7 = this.f163433d;
        String str = c23509h7 == null ? null : c23509h7.f163341c;
        DeferredDeeplinkListener deferredDeeplinkListener = this.f163431b;
        if (deferredDeeplinkListener != null) {
            if (i3 == 0) {
                throw null;
            }
            int i4 = i3 - 1;
            if (i4 == 0) {
                error2 = DeferredDeeplinkListener.Error.NOT_A_FIRST_LAUNCH;
            } else if (i4 != 1) {
                error2 = i4 != 2 ? DeferredDeeplinkListener.Error.UNKNOWN : DeferredDeeplinkListener.Error.NO_REFERRER;
            } else {
                error2 = DeferredDeeplinkListener.Error.PARSE_ERROR;
            }
            deferredDeeplinkListener.onError(error2, (String) WrapUtils.getOrDefault(str, ""));
            this.f163431b = null;
        }
        DeferredDeeplinkParametersListener deferredDeeplinkParametersListener = this.f163432c;
        if (deferredDeeplinkParametersListener != null) {
            if (i3 == 0) {
                throw null;
            }
            int i5 = i3 - 1;
            if (i5 == 0) {
                error = DeferredDeeplinkParametersListener.Error.NOT_A_FIRST_LAUNCH;
            } else if (i5 != 1) {
                error = i5 != 2 ? DeferredDeeplinkParametersListener.Error.UNKNOWN : DeferredDeeplinkParametersListener.Error.NO_REFERRER;
            } else {
                error = DeferredDeeplinkParametersListener.Error.PARSE_ERROR;
            }
            deferredDeeplinkParametersListener.onError(error, (String) WrapUtils.getOrDefault(str, ""));
            this.f163432c = null;
        }
    }
}
