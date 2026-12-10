package com.yandex.mobile.ads.common;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Window;
import android.widget.RelativeLayout;
import com.yandex.mobile.ads.impl.C21235a1;
import com.yandex.mobile.ads.impl.C21305b1;
import com.yandex.mobile.ads.impl.C21964l1;
import com.yandex.mobile.ads.impl.C22157o1;
import com.yandex.mobile.ads.impl.C22296q7;
import com.yandex.mobile.ads.impl.C22801y0;
import com.yandex.mobile.ads.impl.C22868z0;
import com.yandex.mobile.ads.impl.InterfaceC21827j1;
import com.yandex.mobile.ads.impl.dl0;
import com.yandex.mobile.ads.impl.u92;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/yandex/mobile/ads/common/AdActivity;", "Landroid/app/Activity;", "<init>", "()V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class AdActivity extends Activity {

    /* JADX INFO: renamed from: a */
    @Nullable
    private C22801y0 f149556a;

    @Override // android.app.Activity
    public final void onBackPressed() {
        C22801y0 c22801y0 = this.f149556a;
        if (c22801y0 == null || c22801y0.m142942c()) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NotNull Configuration config) {
        Intrinsics.m151744j(config, "config");
        super.onConfigurationChanged(config);
        C22801y0 c22801y0 = this.f149556a;
        if (c22801y0 != null) {
            c22801y0.m142940a(config);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003c  */
    @Override // android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        Long lValueOf;
        C22296q7 c22296q7M143465c;
        InterfaceC21827j1 interfaceC21827j1M138356a;
        super.onCreate(bundle);
        Intrinsics.m151744j(this, "activity");
        C21305b1 c21305b1 = new C21305b1(this);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        Intent intent = getIntent();
        Unit unit = null;
        if (intent == null) {
            interfaceC21827j1M138356a = null;
        } else {
            Window window = getWindow();
            int i3 = C21235a1.f149677d;
            C21235a1 c21235a1M133670a = C21235a1.a.m133670a();
            try {
                if (intent.hasExtra("data_identifier")) {
                    long longExtra = intent.getLongExtra("data_identifier", -1L);
                    lValueOf = Long.valueOf(longExtra);
                    if (longExtra == -1) {
                        lValueOf = null;
                    }
                } else {
                    lValueOf = null;
                }
            } catch (Exception unused) {
                dl0.m135497b(new Object[0]);
            }
            C22868z0 c22868z0M133668a = lValueOf != null ? c21235a1M133670a.m133668a(lValueOf.longValue()) : null;
            if (c22868z0M133668a != null) {
                try {
                    c22296q7M143465c = c22868z0M133668a.m143465c();
                } catch (Exception unused2) {
                    dl0.m135497b(new Object[0]);
                    c22296q7M143465c = null;
                }
            } else {
                c22296q7M143465c = null;
            }
            C22157o1 c22157o1 = new C22157o1(this, c22296q7M143465c);
            C21964l1 c21964l1M138358a = C21964l1.f154844b.m138358a();
            Intrinsics.m151741g(window);
            interfaceC21827j1M138356a = c21964l1M138358a.m138356a(this, relativeLayout, c22157o1, c21305b1, intent, window, c22868z0M133668a);
        }
        C22801y0 c22801y0 = interfaceC21827j1M138356a != null ? new C22801y0(this, relativeLayout, interfaceC21827j1M138356a, c21305b1, new u92()) : null;
        this.f149556a = c22801y0;
        if (c22801y0 != null) {
            c22801y0.m142941b();
            unit = Unit.f175455a;
        }
        if (unit == null) {
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C22801y0 c22801y0 = this.f149556a;
        if (c22801y0 != null) {
            c22801y0.m142939a();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        C22801y0 c22801y0 = this.f149556a;
        if (c22801y0 != null) {
            c22801y0.m142943d();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        C22801y0 c22801y0 = this.f149556a;
        if (c22801y0 != null) {
            c22801y0.m142944e();
        }
    }
}
