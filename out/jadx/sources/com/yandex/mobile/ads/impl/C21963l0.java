package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.UUID;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21963l0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f154833a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22156o0 f154834b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21634g0 f154835c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final gw1 f154836d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final a f154837e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l0$a */
    @VisibleForTesting
    public static final class a implements InterfaceC22347r0, yk1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C21963l0 f154838a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private WeakReference<Activity> f154839b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private String f154840c;

        public a(@NotNull C21963l0 activityInteractionController) {
            Intrinsics.m151744j(activityInteractionController, "activityInteractionController");
            this.f154838a = activityInteractionController;
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22347r0
        /* JADX INFO: renamed from: a */
        public final void mo138347a(@NotNull Activity activity) {
            Intrinsics.m151744j(activity, "activity");
            Objects.toString(activity);
            dl0.m135495a(new Object[0]);
            if (this.f154839b == null) {
                this.f154839b = new WeakReference<>(activity);
            }
        }

        @Override // com.yandex.mobile.ads.impl.yk1
        /* JADX INFO: renamed from: a */
        public final void mo138348a(@NotNull Activity activity, @Nullable Bundle bundle) {
            String string;
            Intrinsics.m151744j(activity, "activity");
            Objects.toString(activity);
            dl0.m135495a(new Object[0]);
            if (bundle == null || (string = bundle.getString("monetization_ads_activity_id")) == null || !Intrinsics.m151739e(string, this.f154840c)) {
                return;
            }
            this.f154838a.m138343d();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22347r0
        /* JADX INFO: renamed from: b */
        public final void mo138349b(@NotNull Activity activity) {
            Intrinsics.m151744j(activity, "activity");
            Objects.toString(activity);
            boolean z2 = false;
            dl0.m135495a(new Object[0]);
            int i3 = wp1.f160607l;
            un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(activity);
            boolean z3 = un1VarM142488a != null && un1VarM142488a.m141533f0();
            Intent intent = activity.getIntent();
            if (intent != null && intent.getBooleanExtra("monetization_ads_activity_click", false)) {
                z2 = true;
            }
            WeakReference<Activity> weakReference = this.f154839b;
            if ((weakReference == null || !Intrinsics.m151739e(activity, weakReference.get()) || z3) && (!z3 || z2)) {
                return;
            }
            this.f154838a.m138343d();
        }

        @Override // com.yandex.mobile.ads.impl.yk1
        /* JADX INFO: renamed from: b */
        public final void mo138350b(@NotNull Activity activity, @Nullable Bundle bundle) {
            WeakReference<Activity> weakReference;
            Intrinsics.m151744j(activity, "activity");
            Objects.toString(activity);
            dl0.m135495a(new Object[0]);
            if (bundle == null || (weakReference = this.f154839b) == null || !Intrinsics.m151739e(activity, weakReference.get())) {
                return;
            }
            String string = UUID.randomUUID().toString();
            this.f154840c = string;
            bundle.putString("monetization_ads_activity_id", string);
        }
    }

    public /* synthetic */ C21963l0(Context context, C21645g3 c21645g3, C21976l7 c21976l7, InterfaceC22102n0 interfaceC22102n0, FalseClick falseClick) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        C22156o0 c22156o0 = new C22156o0(context, c21645g3, c21976l7, interfaceC22102n0, falseClick);
        C21759i0 c21759i0M136870a = C21709h0.m136870a();
        int i3 = gw1.f153014d;
        this(context, c21645g3, interfaceC22102n0, applicationContext, c22156o0, c21759i0M136870a, gw1.C21703a.m136856a());
    }

    @JvmOverloads
    public C21963l0(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull InterfaceC22102n0 interactionEventListener, @NotNull Context applicationContext, @NotNull C22156o0 activityInteractionTracker, @NotNull InterfaceC21634g0 activityBackgroundListener, @NotNull gw1 strongReferenceKeepingManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(interactionEventListener, "interactionEventListener");
        Intrinsics.m151744j(applicationContext, "applicationContext");
        Intrinsics.m151744j(activityInteractionTracker, "activityInteractionTracker");
        Intrinsics.m151744j(activityBackgroundListener, "activityBackgroundListener");
        Intrinsics.m151744j(strongReferenceKeepingManager, "strongReferenceKeepingManager");
        this.f154833a = applicationContext;
        this.f154834b = activityInteractionTracker;
        this.f154835c = activityBackgroundListener;
        this.f154836d = strongReferenceKeepingManager;
        this.f154837e = new a(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m138339a() {
        this.f154835c.mo136504b(this.f154833a, (InterfaceC22347r0) this.f154837e);
        this.f154835c.mo136503b(this.f154833a, this.f154837e);
    }

    /* JADX INFO: renamed from: a */
    public final void m138340a(@NotNull r21 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f154834b.m139323a(reportParameterManager);
    }

    /* JADX INFO: renamed from: b */
    public final void m138341b() {
        this.f154834b.m139322a(C22156o0.a.f156113e);
    }

    /* JADX INFO: renamed from: c */
    public final void m138342c() {
        this.f154834b.m139324b(C22156o0.a.f156113e);
    }

    /* JADX INFO: renamed from: d */
    public final void m138343d() {
        this.f154834b.m139322a(C22156o0.a.f156111c);
        this.f154835c.mo136502a(this.f154833a, (InterfaceC22347r0) this.f154837e);
        this.f154835c.mo136501a(this.f154833a, this.f154837e);
        this.f154836d.m136854a(hm0.f153262d, this);
    }

    /* JADX INFO: renamed from: e */
    public final void m138344e() {
        this.f154836d.m136855b(hm0.f153262d, this);
        this.f154835c.mo136504b(this.f154833a, (InterfaceC22347r0) this.f154837e);
        this.f154835c.mo136503b(this.f154833a, this.f154837e);
        this.f154834b.m139324b(C22156o0.a.f156111c);
    }

    /* JADX INFO: renamed from: f */
    public final void m138345f() {
        this.f154834b.m139322a(C22156o0.a.f156112d);
    }

    /* JADX INFO: renamed from: g */
    public final void m138346g() {
        this.f154834b.m139324b(C22156o0.a.f156112d);
    }
}
