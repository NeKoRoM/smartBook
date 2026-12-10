package com.json;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.fj */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018B\u0011\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0019B\u0019\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u0017\u0010\u001cB!\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u001eJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m150671d2 = {"Lcom/ironsource/fj;", "Landroid/webkit/WebView;", "Lcom/ironsource/rj;", "", "script", "", "a", "Lcom/ironsource/kn;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "", "onKeyDown", "Lcom/ironsource/qj;", "Lcom/ironsource/qj;", "javascriptEngine", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/kn;", "changeListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;Lcom/ironsource/qj;)V", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13481fj extends WebView implements InterfaceC13988rj {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private InterfaceC13951qj javascriptEngine;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private InterfaceC13669kn changeListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13481fj(@NotNull Context context) {
        super(context);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13481fj(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(attrs, "attrs");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13481fj(@NotNull Context context, @NotNull AttributeSet attrs, int i3) {
        super(context, attrs, i3);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(attrs, "attrs");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C13481fj(@NotNull Context context, @NotNull InterfaceC13951qj javascriptEngine) {
        this(context);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(javascriptEngine, "javascriptEngine");
        this.javascriptEngine = javascriptEngine;
    }

    public /* synthetic */ C13481fj(Context context, InterfaceC13951qj interfaceC13951qj, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? new InterfaceC13951qj.a(0, 1, null) : interfaceC13951qj);
    }

    /* JADX INFO: renamed from: a */
    public final void m94687a(@Nullable InterfaceC13669kn listener) {
        this.changeListener = listener;
    }

    @Override // com.json.InterfaceC13988rj
    /* JADX INFO: renamed from: a */
    public void mo94688a(@NotNull String script) {
        Intrinsics.m151744j(script, "script");
        InterfaceC13951qj interfaceC13951qj = this.javascriptEngine;
        InterfaceC13951qj interfaceC13951qj2 = null;
        if (interfaceC13951qj == null) {
            Intrinsics.m151734B("javascriptEngine");
            interfaceC13951qj = null;
        }
        if (!interfaceC13951qj.mo97634a()) {
            InterfaceC13951qj interfaceC13951qj3 = this.javascriptEngine;
            if (interfaceC13951qj3 == null) {
                Intrinsics.m151734B("javascriptEngine");
                interfaceC13951qj3 = null;
            }
            interfaceC13951qj3.mo97632a(this);
        }
        InterfaceC13951qj interfaceC13951qj4 = this.javascriptEngine;
        if (interfaceC13951qj4 == null) {
            Intrinsics.m151734B("javascriptEngine");
        } else {
            interfaceC13951qj2 = interfaceC13951qj4;
        }
        interfaceC13951qj2.mo97633a(script);
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @NotNull KeyEvent event) {
        InterfaceC13669kn interfaceC13669kn;
        Intrinsics.m151744j(event, "event");
        if (keyCode == 4 && (interfaceC13669kn = this.changeListener) != null && interfaceC13669kn.onBackButtonPressed()) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }
}
