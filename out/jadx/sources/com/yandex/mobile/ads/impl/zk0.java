package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.MainThread;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@MainThread
public abstract class zk0 extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f161942a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ro0 f161943b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vo0 f161944c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final wp1 f161945d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21409ch f161946e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final al0 f161947f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final ArrayList f161948g;

    /* JADX INFO: renamed from: h */
    private int f161949h;

    /* JADX INFO: renamed from: i */
    private int f161950i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public zk0(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3, @NotNull C21645g3 adConfiguration) {
        this(context, attributeSet, i3, adConfiguration, null, null, null, null, null, 496, null);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public zk0(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3, @NotNull C21645g3 adConfiguration, @NotNull ro0 mainThreadExecutor) {
        this(context, attributeSet, i3, adConfiguration, mainThreadExecutor, null, null, null, null, 480, null);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public zk0(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3, @NotNull C21645g3 adConfiguration, @NotNull ro0 mainThreadExecutor, @NotNull vo0 mainThreadUsageValidator) {
        this(context, attributeSet, i3, adConfiguration, mainThreadExecutor, mainThreadUsageValidator, null, null, null, 448, null);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public zk0(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3, @NotNull C21645g3 adConfiguration, @NotNull ro0 mainThreadExecutor, @NotNull vo0 mainThreadUsageValidator, @NotNull C22874z4 adLoadingPhasesManager) {
        this(context, attributeSet, i3, adConfiguration, mainThreadExecutor, mainThreadUsageValidator, adLoadingPhasesManager, null, null, 384, null);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public zk0(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3, @NotNull C21645g3 adConfiguration, @NotNull ro0 mainThreadExecutor, @NotNull vo0 mainThreadUsageValidator, @NotNull C22874z4 adLoadingPhasesManager, @NotNull C21341bh bannerAdListener) {
        this(context, attributeSet, i3, adConfiguration, mainThreadExecutor, mainThreadUsageValidator, adLoadingPhasesManager, bannerAdListener, null, 256, null);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(bannerAdListener, "bannerAdListener");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public zk0(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3, @NotNull C21645g3 adConfiguration, @NotNull ro0 mainThreadExecutor, @NotNull vo0 mainThreadUsageValidator, @NotNull C22874z4 adLoadingPhasesManager, @NotNull C21341bh bannerAdListener, @Nullable wp1 wp1Var) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(bannerAdListener, "bannerAdListener");
        this.f161942a = adConfiguration;
        this.f161943b = mainThreadExecutor;
        this.f161944c = mainThreadUsageValidator;
        this.f161945d = wp1Var;
        this.f161948g = new ArrayList();
        mainThreadUsageValidator.m142103a();
        C21409ch c21409chMo133640a = mo133640a(context, bannerAdListener, adLoadingPhasesManager);
        this.f161946e = c21409chMo133640a;
        bannerAdListener.m134438a(c21409chMo133640a.m134469e());
        al0 al0VarM143580a = m143580a();
        this.f161947f = al0VarM143580a;
        al0VarM143580a.mo134010a(context, this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ zk0(Context context, AttributeSet attributeSet, int i3, C21645g3 c21645g3, ro0 ro0Var, vo0 vo0Var, C22874z4 c22874z4, C21341bh c21341bh, wp1 wp1Var, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        wp1 wp1VarM142505a;
        AttributeSet attributeSet2 = (i4 & 2) != 0 ? null : attributeSet;
        int i5 = (i4 & 4) != 0 ? 0 : i3;
        ro0 ro0Var2 = (i4 & 16) != 0 ? new ro0() : ro0Var;
        vo0 vo0Var2 = (i4 & 32) != 0 ? new vo0(context) : vo0Var;
        C22874z4 c22874z5 = (i4 & 64) != 0 ? new C22874z4() : c22874z4;
        C21341bh c21341bh2 = (i4 & 128) != 0 ? new C21341bh(context, c21645g3, c22874z5) : c21341bh;
        if ((i4 & 256) != 0) {
            int i6 = wp1.f160607l;
            wp1VarM142505a = wp1.C22708a.m142505a();
        } else {
            wp1VarM142505a = wp1Var;
        }
        this(context, attributeSet2, i5, c21645g3, ro0Var2, vo0Var2, c22874z5, c21341bh2, wp1VarM142505a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public zk0(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull C21645g3 adConfiguration) {
        this(context, attributeSet, 0, adConfiguration, null, null, null, null, null, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, null);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public zk0(@NotNull Context context, @NotNull C21645g3 adConfiguration) {
        this(context, null, 0, adConfiguration, null, null, null, null, null, 502, null);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
    }

    /* JADX INFO: renamed from: a */
    private final al0 m143580a() {
        return bl0.m134531a(this, this.f161946e);
    }

    /* JADX INFO: renamed from: a */
    private final void m143581a(int i3) {
        dl0.m135499d(new Object[0]);
        int i4 = C21850j9.f154107b;
        if (C21850j9.m137715a((InterfaceC21875jm) this.f161946e)) {
            return;
        }
        Iterator it = this.f161948g.iterator();
        while (it.hasNext()) {
            ((x92) it.next()).mo142687a(i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m143582a(zk0 this$0, C22422s6 adRequestData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adRequestData, "$adRequestData");
        this$0.f161946e.mo133682b(adRequestData);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    protected abstract C21409ch mo133640a(@NotNull Context context, @NotNull C21341bh c21341bh, @NotNull C22874z4 c22874z4);

    /* JADX INFO: renamed from: a */
    protected final void m143584a(@Nullable C22141nq c22141nq) {
        this.f161944c.m142103a();
        this.f161946e.m134459a(c22141nq.m135467a());
    }

    /* JADX INFO: renamed from: a */
    protected final void m143585a(@Nullable od2 od2Var) {
        this.f161944c.m142103a();
        this.f161946e.m134932a(od2Var);
    }

    /* JADX INFO: renamed from: a */
    protected final void m143586a(@NotNull final C22422s6 adRequestData) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        this.f161944c.m142103a();
        this.f161943b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.wz2
            @Override // java.lang.Runnable
            public final void run() {
                zk0.m143582a(this.f160703b, adRequestData);
            }
        });
    }

    public final void addVisibilityChangeListener(@NotNull x92 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f161948g.add(listener);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Nullable
    /* JADX INFO: renamed from: b */
    protected final C22141nq m143587b() {
        ms1 ms1VarM134479o;
        this.f161944c.m142103a();
        C21409ch c21409ch = this.f161946e;
        Intrinsics.m151744j(c21409ch, "<this>");
        C21976l7<String> c21976l7M134473i = c21409ch.m134473i();
        if (c21976l7M134473i == null || (ms1VarM134479o = c21976l7M134473i.m138403I()) == null) {
            ms1VarM134479o = c21409ch.m134479o();
        } else {
            Intrinsics.m151744j(ms1VarM134479o, "<this>");
            if (ms1VarM134479o.getWidth() == 0 && ms1VarM134479o.getHeight() == 0) {
                ms1VarM134479o = null;
            }
            if (ms1VarM134479o == null) {
                ms1VarM134479o = c21409ch.m134479o();
            }
        }
        if (ms1VarM134479o != null) {
            return new C22141nq(ms1VarM134479o);
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    protected final String m143588c() {
        this.f161944c.m142103a();
        return this.f161946e.m134934y();
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    protected final s62 m143589d() {
        this.f161944c.m142103a();
        return this.f161946e.m134930A();
    }

    protected void destroy() {
        this.f161944c.m142103a();
        this.f161943b.m140429a();
        this.f161948g.clear();
        int i3 = C21850j9.f154107b;
        if (C21850j9.m137715a((InterfaceC21875jm) this.f161946e)) {
            return;
        }
        this.f161946e.mo134468d();
    }

    @NotNull
    public final C21645g3 getAdConfiguration$mobileads_externalRelease() {
        return this.f161942a;
    }

    public final int getHeightMeasureSpec$mobileads_externalRelease() {
        return this.f161950i;
    }

    public final int getWidthMeasureSpec$mobileads_externalRelease() {
        return this.f161949h;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getClass().toString();
        dl0.m135499d(new Object[0]);
        al0 al0Var = this.f161947f;
        Context context = getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        al0Var.mo134011b(context);
    }

    @Override // android.view.View
    protected final void onConfigurationChanged(@NotNull Configuration newConfig) {
        int i3;
        Intrinsics.m151744j(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i4 = C21850j9.f154107b;
        if (!C21850j9.m137715a((InterfaceC21875jm) this.f161946e)) {
            if (this.f161946e.m134933x()) {
                i3 = 0;
            } else {
                C22422s6 c22422s6M136541a = this.f161942a.m136541a();
                if (c22422s6M136541a != null) {
                    m143586a(c22422s6M136541a);
                }
                i3 = 8;
            }
            setVisibility(i3);
        }
        Objects.toString(newConfig);
        dl0.m135499d(new Object[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getClass().toString();
        dl0.m135499d(new Object[0]);
        al0 al0Var = this.f161947f;
        Context context = getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        al0Var.mo134009a(context);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected final void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        this.f161949h = i3;
        this.f161950i = i4;
    }

    @Override // android.view.View
    protected final void onVisibilityChanged(@NotNull View changedView, int i3) {
        Intrinsics.m151744j(changedView, "changedView");
        super.onVisibilityChanged(changedView, i3);
        if (this.f161945d == null) {
            return;
        }
        Objects.toString(changedView);
        dl0.m135499d(new Object[0]);
        wp1 wp1Var = this.f161945d;
        Context context = getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        un1 un1VarM142488a = wp1Var.m142488a(context);
        if (un1VarM142488a == null || !un1VarM142488a.m141520Y()) {
            m143581a(i3);
        } else if (this == changedView) {
            m143581a(i3);
        }
    }

    @Override // android.view.View
    protected final void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        getVisibility();
        dl0.m135499d(new Object[0]);
        m143581a((i3 == 0 && getVisibility() == 0) ? 0 : 8);
    }

    public final void removeVisibilityChangeListener(@NotNull x92 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f161948g.remove(listener);
    }

    protected void setAdUnitId(@Nullable String str) {
        this.f161944c.m142103a();
        this.f161946e.mo134461a(str);
    }
}
