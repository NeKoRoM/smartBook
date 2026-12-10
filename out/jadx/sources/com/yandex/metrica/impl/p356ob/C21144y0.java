package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y0 */
/* JADX INFO: loaded from: classes9.dex */
public class C21144y0 {

    /* JADX INFO: renamed from: a */
    private boolean f149235a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private DeferredDeeplinkListener f149236b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private DeferredDeeplinkParametersListener f149237c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private C21117x0 f149238d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y0$a */
    /* JADX INFO: loaded from: classes8.dex */
    enum a {
        NOT_A_FIRST_LAUNCH,
        PARSE_ERROR,
        NO_REFERRER
    }

    public C21144y0(boolean z2) {
        this.f149235a = z2;
    }

    /* JADX INFO: renamed from: a */
    private void m133403a() {
        C21117x0 c21117x0 = this.f149238d;
        if (c21117x0 != null) {
            String str = c21117x0.f149175b;
            if (str == null) {
                if (c21117x0.f149176c != null) {
                    m133404a(a.PARSE_ERROR);
                    return;
                } else {
                    m133404a(a.NO_REFERRER);
                    return;
                }
            }
            DeferredDeeplinkListener deferredDeeplinkListener = this.f149236b;
            if (deferredDeeplinkListener != null) {
                deferredDeeplinkListener.onDeeplinkLoaded(str);
                this.f149236b = null;
            }
            if (C20345U2.m131424b(this.f149238d.f149174a)) {
                m133405a(a.PARSE_ERROR, this.f149238d.f149176c);
                return;
            }
            Map<String, String> map = this.f149238d.f149174a;
            DeferredDeeplinkParametersListener deferredDeeplinkParametersListener = this.f149237c;
            if (deferredDeeplinkParametersListener != null) {
                deferredDeeplinkParametersListener.onParametersLoaded(map);
                this.f149237c = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m133404a(@NonNull a aVar) {
        DeferredDeeplinkListener.Error error;
        C21117x0 c21117x0 = this.f149238d;
        String str = c21117x0 == null ? null : c21117x0.f149176c;
        DeferredDeeplinkListener deferredDeeplinkListener = this.f149236b;
        if (deferredDeeplinkListener != null) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                error = DeferredDeeplinkListener.Error.NOT_A_FIRST_LAUNCH;
            } else if (iOrdinal != 1) {
                error = iOrdinal != 2 ? DeferredDeeplinkListener.Error.UNKNOWN : DeferredDeeplinkListener.Error.NO_REFERRER;
            } else {
                error = DeferredDeeplinkListener.Error.PARSE_ERROR;
            }
            deferredDeeplinkListener.onError(error, str == null ? "" : str);
            this.f149236b = null;
        }
        m133405a(aVar, str);
    }

    /* JADX INFO: renamed from: a */
    private void m133405a(@NonNull a aVar, @Nullable String str) {
        DeferredDeeplinkParametersListener.Error error;
        DeferredDeeplinkParametersListener deferredDeeplinkParametersListener = this.f149237c;
        if (deferredDeeplinkParametersListener != null) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                error = DeferredDeeplinkParametersListener.Error.NOT_A_FIRST_LAUNCH;
            } else if (iOrdinal != 1) {
                error = iOrdinal != 2 ? DeferredDeeplinkParametersListener.Error.UNKNOWN : DeferredDeeplinkParametersListener.Error.NO_REFERRER;
            } else {
                error = DeferredDeeplinkParametersListener.Error.PARSE_ERROR;
            }
            if (str == null) {
                str = "";
            }
            deferredDeeplinkParametersListener.onError(error, str);
            this.f149237c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m133406a(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        this.f149236b = deferredDeeplinkListener;
        if (this.f149235a) {
            m133404a(a.NOT_A_FIRST_LAUNCH);
        } else {
            m133403a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m133407a(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.f149237c = deferredDeeplinkParametersListener;
        if (this.f149235a) {
            m133404a(a.NOT_A_FIRST_LAUNCH);
        } else {
            m133403a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m133408a(@Nullable C21117x0 c21117x0) {
        this.f149238d = c21117x0;
        m133403a();
    }
}
