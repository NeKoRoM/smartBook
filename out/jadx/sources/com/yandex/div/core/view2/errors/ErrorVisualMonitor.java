package com.yandex.div.core.view2.errors;

import android.view.ViewGroup;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivViewScope;
import com.yandex.div.core.view2.Binding;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.ViewBindingProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@DivViewScope
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R*\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m150671d2 = {"Lcom/yandex/div/core/view2/errors/ErrorVisualMonitor;", "", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "Lcom/yandex/div/core/view2/Div2View;", "divView", "", "enabledByConfiguration", "Lcom/yandex/div/core/view2/ViewBindingProvider;", "bindingProvider", "<init>", "(Lcom/yandex/div/core/view2/errors/ErrorCollectors;Lcom/yandex/div/core/view2/Div2View;ZLcom/yandex/div/core/view2/ViewBindingProvider;)V", "", "c", "()V", "Landroid/view/ViewGroup;", "root", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/ViewGroup;)V", "a", "Z", "Lcom/yandex/div/core/view2/ViewBindingProvider;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "e", "(Z)V", "enabled", "Lcom/yandex/div/core/view2/errors/ErrorModel;", "Lcom/yandex/div/core/view2/errors/ErrorModel;", "errorModel", "Landroid/view/ViewGroup;", "lastConnectionView", "Lcom/yandex/div/core/view2/errors/ErrorView;", "f", "Lcom/yandex/div/core/view2/errors/ErrorView;", "errorView", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ErrorVisualMonitor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean enabledByConfiguration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ViewBindingProvider bindingProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ErrorModel errorModel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private ViewGroup lastConnectionView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private ErrorView errorView;

    public ErrorVisualMonitor(ErrorCollectors errorCollectors, Div2View divView, boolean z2, ViewBindingProvider bindingProvider) {
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(bindingProvider, "bindingProvider");
        this.enabledByConfiguration = z2;
        this.bindingProvider = bindingProvider;
        this.enabled = z2;
        this.errorModel = new ErrorModel(errorCollectors, divView);
        m122426c();
    }

    /* JADX INFO: renamed from: c */
    private final void m122426c() {
        if (!this.enabled) {
            ErrorView errorView = this.errorView;
            if (errorView != null) {
                errorView.close();
            }
            this.errorView = null;
            return;
        }
        this.bindingProvider.m121207a(new Function1<Binding, Unit>() { // from class: com.yandex.div.core.view2.errors.ErrorVisualMonitor$connectOrDisconnect$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122430b(Binding it) {
                Intrinsics.m151744j(it, "it");
                this.f134075g.errorModel.m122399h(it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122430b((Binding) obj);
                return Unit.f175455a;
            }
        });
        ViewGroup viewGroup = this.lastConnectionView;
        if (viewGroup != null) {
            m122427b(viewGroup);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m122427b(ViewGroup root) {
        Intrinsics.m151744j(root, "root");
        this.lastConnectionView = root;
        if (this.enabled) {
            ErrorView errorView = this.errorView;
            if (errorView != null) {
                errorView.close();
            }
            this.errorView = new ErrorView(root, this.errorModel);
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: e */
    public final void m122429e(boolean z2) {
        this.enabled = z2;
        m122426c();
    }
}
