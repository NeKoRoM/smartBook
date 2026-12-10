package com.yandex.div.core.view2.errors;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.R;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.widget.FrameContainerLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR(\u0010$\u001a\u0004\u0018\u00010\b2\b\u0010 \u001a\u0004\u0018\u00010\b8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0012\u0010!\"\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010%¨\u0006'"}, m150671d2 = {"Lcom/yandex/div/core/view2/errors/ErrorView;", "Lcom/yandex/div/core/Disposable;", "Landroid/view/ViewGroup;", "root", "Lcom/yandex/div/core/view2/errors/ErrorModel;", "errorModel", "<init>", "(Landroid/view/ViewGroup;Lcom/yandex/div/core/view2/errors/ErrorModel;)V", "Lcom/yandex/div/core/view2/errors/ErrorViewModel;", "old", "new", "", "l", "(Lcom/yandex/div/core/view2/errors/ErrorViewModel;Lcom/yandex/div/core/view2/errors/ErrorViewModel;)V", CampaignEx.JSON_KEY_AD_K, "()V", "", "s", "g", "(Ljava/lang/String;)V", "i", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/ViewGroup;", "c", "Lcom/yandex/div/core/view2/errors/ErrorModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "counterView", "Lcom/yandex/div/core/view2/errors/DetailsViewGroup;", "f", "Lcom/yandex/div/core/view2/errors/DetailsViewGroup;", "detailsView", "value", "Lcom/yandex/div/core/view2/errors/ErrorViewModel;", "h", "(Lcom/yandex/div/core/view2/errors/ErrorViewModel;)V", "viewModel", "Lcom/yandex/div/core/Disposable;", "modelObservation", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ErrorView implements Disposable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ViewGroup root;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ErrorModel errorModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ViewGroup counterView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private DetailsViewGroup detailsView;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private ErrorViewModel viewModel;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Disposable modelObservation;

    public ErrorView(ViewGroup root, ErrorModel errorModel) {
        Intrinsics.m151744j(root, "root");
        Intrinsics.m151744j(errorModel, "errorModel");
        this.root = root;
        this.errorModel = errorModel;
        this.modelObservation = errorModel.m122402n(new Function1<ErrorViewModel, Unit>() { // from class: com.yandex.div.core.view2.errors.ErrorView$modelObservation$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122418b(ErrorViewModel m2) {
                Intrinsics.m151744j(m2, "m");
                this.f134061g.m122413h(m2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122418b((ErrorViewModel) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final void m122412g(String s2) {
        Object systemService = this.root.getContext().getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager == null) {
            Assert.m123222k("Failed to access clipboard manager!");
        } else {
            clipboardManager.setPrimaryClip(new ClipData("Error report", new String[]{"text/plain"}, new ClipData.Item(s2)));
            Toast.makeText(this.root.getContext(), "Errors, DivData and Variables are dumped to clipboard!", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m122413h(ErrorViewModel errorViewModel) {
        m122417l(this.viewModel, errorViewModel);
        this.viewModel = errorViewModel;
    }

    /* JADX INFO: renamed from: i */
    private final void m122414i() {
        if (this.counterView != null) {
            return;
        }
        AppCompatTextView appCompatTextView = new AppCompatTextView(this.root.getContext());
        appCompatTextView.setBackgroundResource(R.drawable.f131609a);
        appCompatTextView.setTextSize(12.0f);
        appCompatTextView.setTextColor(-16777216);
        appCompatTextView.setGravity(17);
        appCompatTextView.setElevation(appCompatTextView.getResources().getDimension(R.dimen.f131601c));
        appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: com.yandex.div.core.view2.errors.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ErrorView.m122415j(this.f134082b, view);
            }
        });
        DisplayMetrics metrics = this.root.getContext().getResources().getDisplayMetrics();
        Intrinsics.m151743i(metrics, "metrics");
        int iM121327I = BaseDivViewExtensionsKt.m121327I(24, metrics);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(iM121327I, iM121327I);
        int iM121327I2 = BaseDivViewExtensionsKt.m121327I(8, metrics);
        marginLayoutParams.topMargin = iM121327I2;
        marginLayoutParams.leftMargin = iM121327I2;
        marginLayoutParams.rightMargin = iM121327I2;
        marginLayoutParams.bottomMargin = iM121327I2;
        Context context = this.root.getContext();
        Intrinsics.m151743i(context, "root.context");
        FrameContainerLayout frameContainerLayout = new FrameContainerLayout(context, null, 0, 6, null);
        frameContainerLayout.addView(appCompatTextView, marginLayoutParams);
        this.root.addView(frameContainerLayout, -1, -1);
        this.counterView = frameContainerLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m122415j(ErrorView this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.errorModel.m122403q();
    }

    /* JADX INFO: renamed from: k */
    private final void m122416k() {
        if (this.detailsView != null) {
            return;
        }
        Context context = this.root.getContext();
        Intrinsics.m151743i(context, "root.context");
        DetailsViewGroup detailsViewGroup = new DetailsViewGroup(context, new Function0<Unit>() { // from class: com.yandex.div.core.view2.errors.ErrorView$tryAddDetailsView$view$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168505invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168505invoke() {
                this.f134062g.errorModel.m122401m();
            }
        }, new Function0<Unit>() { // from class: com.yandex.div.core.view2.errors.ErrorView$tryAddDetailsView$view$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168506invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168506invoke() {
                if (this.f134063g.viewModel != null) {
                    ErrorView errorView = this.f134063g;
                    errorView.m122412g(errorView.errorModel.m122400l());
                }
            }
        });
        this.root.addView(detailsViewGroup, new ViewGroup.LayoutParams(-1, -1));
        this.detailsView = detailsViewGroup;
    }

    /* JADX INFO: renamed from: l */
    private final void m122417l(ErrorViewModel old, ErrorViewModel errorViewModel) {
        if (old == null || errorViewModel == null || old.getShowDetails() != errorViewModel.getShowDetails()) {
            ViewGroup viewGroup = this.counterView;
            if (viewGroup != null) {
                this.root.removeView(viewGroup);
            }
            this.counterView = null;
            DetailsViewGroup detailsViewGroup = this.detailsView;
            if (detailsViewGroup != null) {
                this.root.removeView(detailsViewGroup);
            }
            this.detailsView = null;
        }
        if (errorViewModel == null) {
            return;
        }
        if (errorViewModel.getShowDetails()) {
            m122416k();
            DetailsViewGroup detailsViewGroup2 = this.detailsView;
            if (detailsViewGroup2 == null) {
                return;
            }
            detailsViewGroup2.m122372e(errorViewModel.m122423e());
            return;
        }
        if (errorViewModel.m122422d().length() > 0) {
            m122414i();
        } else {
            ViewGroup viewGroup2 = this.counterView;
            if (viewGroup2 != null) {
                this.root.removeView(viewGroup2);
            }
            this.counterView = null;
        }
        ViewGroup viewGroup3 = this.counterView;
        View childAt = viewGroup3 != null ? viewGroup3.getChildAt(0) : null;
        AppCompatTextView appCompatTextView = childAt instanceof AppCompatTextView ? (AppCompatTextView) childAt : null;
        if (appCompatTextView != null) {
            appCompatTextView.setText(errorViewModel.m122422d());
            appCompatTextView.setBackgroundResource(errorViewModel.m122421c());
        }
    }

    @Override // com.yandex.div.core.Disposable, java.lang.AutoCloseable, java.io.Closeable
    public void close() {
        this.modelObservation.close();
        this.root.removeView(this.counterView);
        this.root.removeView(this.detailsView);
    }
}
