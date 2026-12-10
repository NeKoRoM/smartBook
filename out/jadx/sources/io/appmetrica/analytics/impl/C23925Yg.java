package io.appmetrica.analytics.impl;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.internal.CounterConfiguration;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Yg */
/* JADX INFO: loaded from: classes3.dex */
public class C23925Yg extends C23912Y3 {

    /* JADX INFO: renamed from: c */
    protected C23338A8 f164213c;

    /* JADX INFO: renamed from: d */
    protected C23612Le f164214d;

    /* JADX INFO: renamed from: e */
    public boolean f164215e;

    /* JADX INFO: renamed from: f */
    public String f164216f;

    public C23925Yg(@NonNull C23755Re c23755Re, @NonNull CounterConfiguration counterConfiguration) {
        this(c23755Re, counterConfiguration, null);
    }

    public C23925Yg(@NonNull C23755Re c23755Re, @NonNull CounterConfiguration counterConfiguration, @Nullable String str) {
        super(c23755Re, counterConfiguration);
        this.f164215e = true;
        this.f164216f = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m144788a(C24453sk c24453sk) {
        this.f164213c = new C23338A8(c24453sk);
    }

    /* JADX INFO: renamed from: c */
    public final Bundle m144789c() {
        Bundle bundle = new Bundle();
        this.f164187b.toBundle(bundle);
        C23755Re c23755Re = this.f164186a;
        synchronized (c23755Re) {
            bundle.putParcelable("PROCESS_CFG_OBJ", c23755Re);
        }
        return bundle;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m144790d() {
        C23338A8 c23338a8 = this.f164213c;
        if (c23338a8.f162945a.isEmpty()) {
            return null;
        }
        return new JSONObject(c23338a8.f162945a).toString();
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final synchronized String m144791e() {
        return this.f164216f;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo144582f() {
        return this.f164215e;
    }
}
