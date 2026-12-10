package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;
import com.yandex.div.core.DivActionHandler;
import com.yandex.div.core.DivViewFacade;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAction;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qz */
/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class C22345qz extends DivActionHandler {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22140np f157513a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22414rz f157514b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final b00 f157515c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final m00 f157516d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final l00 f157517e;

    public /* synthetic */ C22345qz(Context context, C21645g3 c21645g3, C21976l7 c21976l7, C22077mm c22077mm, InterfaceC22140np interfaceC22140np, InterfaceC22414rz interfaceC22414rz) {
        this(context, c21645g3, c21976l7, c22077mm, interfaceC22140np, interfaceC22414rz, new b00(c22077mm), new m00(new mb1(context)), new l00(c21645g3, c21976l7));
    }

    @JvmOverloads
    public C22345qz(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C21976l7<?> adResponse, @NotNull C22077mm mainClickConnector, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC22414rz delegate, @NotNull b00 clickHandler, @NotNull m00 trackingUrlHandler, @NotNull l00 trackAnalyticsHandler) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(mainClickConnector, "mainClickConnector");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(delegate, "delegate");
        Intrinsics.m151744j(clickHandler, "clickHandler");
        Intrinsics.m151744j(trackingUrlHandler, "trackingUrlHandler");
        Intrinsics.m151744j(trackAnalyticsHandler, "trackAnalyticsHandler");
        this.f157513a = contentCloseListener;
        this.f157514b = delegate;
        this.f157515c = clickHandler;
        this.f157516d = trackingUrlHandler;
        this.f157517e = trackAnalyticsHandler;
    }

    /* JADX INFO: renamed from: a */
    public final void m140205a(@Nullable C22136nm c22136nm) {
        this.f157515c.m134143a(c22136nm);
    }

    @Override // com.yandex.div.core.DivActionHandler
    public final boolean handleAction(@NotNull DivAction action, @NotNull DivViewFacade view, @NotNull ExpressionResolver expressionResolver) {
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(expressionResolver, "expressionResolver");
        if (super.handleAction(action, view, expressionResolver)) {
            return true;
        }
        Expression expression = action.url;
        if (expression != null) {
            Uri uri = (Uri) expression.mo124184c(expressionResolver);
            if (Intrinsics.m151739e(uri.getScheme(), "mobileads")) {
                String host = uri.getHost();
                if (host != null) {
                    int iHashCode = host.hashCode();
                    if (iHashCode != 94750088) {
                        if (iHashCode != 866535483) {
                            if (iHashCode != 986975867) {
                                if (iHashCode == 1270469668 && host.equals("trackUrl")) {
                                    this.f157516d.m138694a(uri);
                                    return true;
                                }
                            } else if (host.equals("trackAnalytics")) {
                                this.f157517e.m138351a(uri, action.payload);
                                return true;
                            }
                        } else if (host.equals("closeAd")) {
                            this.f157513a.mo135197f();
                            return true;
                        }
                    } else if (host.equals("click")) {
                        this.f157515c.m134142a(uri, view);
                        return true;
                    }
                }
                if (this.f157514b.mo135700a(uri)) {
                    return true;
                }
            }
        }
        return false;
    }
}
