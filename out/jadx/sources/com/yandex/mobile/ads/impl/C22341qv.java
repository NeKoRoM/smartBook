package com.yandex.mobile.ads.impl;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.yandex.mobile.ads.C21220R;
import com.yandex.mobile.ads.features.debugpanel.p357ui.IntegrationInspectorActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qv */
/* JADX INFO: loaded from: classes13.dex */
public final class C22341qv {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final IntegrationInspectorActivity f157460a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qv$a */
    /* JADX INFO: loaded from: classes14.dex */
    static final class a extends Lambda implements Function0<Unit> {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            lw0.f155242a.m138664b();
            C22341qv c22341qv = C22341qv.this;
            String string = c22341qv.f157460a.getString(C21220R.string.logging_is_enabled);
            Intrinsics.m151743i(string, "getString(...)");
            C22341qv.m140156a(c22341qv, string);
            return Unit.f175455a;
        }
    }

    public C22341qv(@NotNull IntegrationInspectorActivity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.f157460a = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m140155a(DialogInterface dialogInterface, int i3) {
    }

    /* JADX INFO: renamed from: a */
    public static final void m140156a(C22341qv c22341qv, String str) {
        Toast.makeText(c22341qv.f157460a, str, 0).show();
    }

    /* JADX INFO: renamed from: a */
    private final void m140157a(String str) {
        new AlertDialog.Builder(this.f157460a).setMessage(str).setPositiveButton(this.f157460a.getString(C21220R.string.f149532ok), new DialogInterface.OnClickListener() { // from class: com.yandex.mobile.ads.impl.xr2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                C22341qv.m140160b(dialogInterface, i3);
            }
        }).show();
    }

    /* JADX INFO: renamed from: a */
    private final void m140158a(String str, String str2, final Function0<Unit> function0) {
        new AlertDialog.Builder(this.f157460a).setTitle(str).setMessage(str2).setPositiveButton(this.f157460a.getString(C21220R.string.yes), new DialogInterface.OnClickListener() { // from class: com.yandex.mobile.ads.impl.yr2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                C22341qv.m140159a(function0, dialogInterface, i3);
            }
        }).setNegativeButton(this.f157460a.getString(C21220R.string.f149531no), new DialogInterface.OnClickListener() { // from class: com.yandex.mobile.ads.impl.zr2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                C22341qv.m140155a(dialogInterface, i3);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m140159a(Function0 function0, DialogInterface dialogInterface, int i3) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m140160b(DialogInterface dialogInterface, int i3) {
    }

    /* JADX INFO: renamed from: a */
    public final void m140164a(@NotNull InterfaceC22273pv event) {
        Intrinsics.m151744j(event, "event");
        if (event instanceof InterfaceC22273pv.c) {
            Toast.makeText(this.f157460a, ((InterfaceC22273pv.c) event).m139904a(), 0).show();
            return;
        }
        if (event instanceof InterfaceC22273pv.e) {
            m140157a(((InterfaceC22273pv.e) event).m139906a());
            return;
        }
        if (event instanceof InterfaceC22273pv.d) {
            Uri uriM139905a = ((InterfaceC22273pv.d) event).m139905a();
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.STREAM", uriM139905a);
            intent.setType("text/plain");
            this.f157460a.startActivity(intent);
            return;
        }
        if (!(event instanceof InterfaceC22273pv.b)) {
            if (event instanceof InterfaceC22273pv.a) {
                this.f157460a.finishAfterTransition();
            }
        } else {
            String string = this.f157460a.getString(C21220R.string.logging_is_disabled);
            Intrinsics.m151743i(string, "getString(...)");
            String string2 = this.f157460a.getString(C21220R.string.do_you_want_to_enable_logging);
            Intrinsics.m151743i(string2, "getString(...)");
            m140158a(string, string2, new a());
        }
    }
}
