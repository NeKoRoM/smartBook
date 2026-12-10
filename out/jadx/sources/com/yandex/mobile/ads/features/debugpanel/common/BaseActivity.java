package com.yandex.mobile.ads.features.debugpanel.common;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.ads.RequestConfiguration;
import com.yandex.mobile.ads.impl.C21496ds;
import com.yandex.mobile.ads.impl.i92;
import com.yandex.mobile.ads.impl.j92;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/mobile/ads/features/debugpanel/common/BaseActivity;", "Lcom/yandex/mobile/ads/impl/i92;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroid/app/Activity;", "<init>", "()V", "a", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public abstract class BaseActivity<T extends i92> extends Activity {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final CoroutineScope f149612a = C21496ds.m135543a();

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Object f149613b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private T f149614c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.features.debugpanel.common.BaseActivity$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C21223a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private final Object f149615a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private final i92 f149616b;

        public C21223a() {
            this(0);
        }

        public /* synthetic */ C21223a(int i3) {
            this(null, null);
        }

        public C21223a(@Nullable Object obj, @Nullable i92 i92Var) {
            this.f149615a = obj;
            this.f149616b = i92Var;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final Object m133645a() {
            return this.f149615a;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final i92 m133646b() {
            return this.f149616b;
        }
    }

    public BaseActivity() {
        Object lastNonConfigurationInstance = getLastNonConfigurationInstance();
        C21223a c21223a = lastNonConfigurationInstance instanceof C21223a ? (C21223a) lastNonConfigurationInstance : null;
        this.f149613b = c21223a != null ? c21223a.m133645a() : null;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    protected final CoroutineScope getF149612a() {
        return this.f149612a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    protected final T m133643b() {
        T t2 = this.f149614c;
        if (t2 != null) {
            return t2;
        }
        T t3 = (T) mo133644c().mo137716a();
        this.f149614c = t3;
        return t3;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public abstract j92<T> mo133644c();

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        Object lastNonConfigurationInstance = getLastNonConfigurationInstance();
        T t2 = null;
        C21223a c21223a = lastNonConfigurationInstance instanceof C21223a ? (C21223a) lastNonConfigurationInstance : null;
        if (c21223a != null) {
            i92 i92VarM133646b = c21223a.m133646b();
            if (i92VarM133646b instanceof i92) {
                t2 = (T) i92VarM133646b;
            }
            this.f149614c = t2;
        }
        super.onCreate(bundle);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        T t2;
        super.onDestroy();
        CoroutineScopeKt.m158412f(this.f149612a, null, 1, null);
        if (isChangingConfigurations() || (t2 = this.f149614c) == null) {
            return;
        }
        t2.m137383a();
    }

    @Override // android.app.Activity
    @NotNull
    public final Object onRetainNonConfigurationInstance() {
        return new C21223a(null, m133643b());
    }
}
