package com.yandex.div.core.view2.reuse;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivViewScope;
import com.yandex.div.core.downloader.PersistentDivDataObserver;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.divs.widgets.DivInputView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@DivViewScope
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0002\u001c\u001dB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u00060\u0019R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001a¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div/core/view2/reuse/InputFocusTracker;", "", "Lcom/yandex/div/core/view2/Div2View;", "div2View", "<init>", "(Lcom/yandex/div/core/view2/Div2View;)V", "tag", "Lcom/yandex/div/core/view2/divs/widgets/DivInputView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "focused", "", "c", "(Ljava/lang/Object;Lcom/yandex/div/core/view2/divs/widgets/DivInputView;Z)V", "Landroid/view/View;", "e", "(Landroid/view/View;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "a", "Ljava/lang/Object;", "focusedInputTag", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "changingState", "Lcom/yandex/div/core/view2/reuse/InputFocusTracker$InputFocusPersistentDivDataChangedObserver;", "Lcom/yandex/div/core/view2/reuse/InputFocusTracker$InputFocusPersistentDivDataChangedObserver;", "divDataChangedObserver", "Companion", "InputFocusPersistentDivDataChangedObserver", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class InputFocusTracker {

    /* JADX INFO: renamed from: e */
    private static WeakReference f134146e;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Object focusedInputTag;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean changingState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final InputFocusPersistentDivDataChangedObserver divDataChangedObserver;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\"\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/core/view2/reuse/InputFocusTracker$InputFocusPersistentDivDataChangedObserver;", "Lcom/yandex/div/core/downloader/PersistentDivDataObserver;", "<init>", "(Lcom/yandex/div/core/view2/reuse/InputFocusTracker;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "a", "", "Z", "getFocusRequestedDuringChangeState", "()Z", "c", "(Z)V", "focusRequestedDuringChangeState", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public final class InputFocusPersistentDivDataChangedObserver implements PersistentDivDataObserver {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private boolean focusRequestedDuringChangeState;

        public InputFocusPersistentDivDataChangedObserver() {
        }

        @Override // com.yandex.div.core.downloader.PersistentDivDataObserver
        /* JADX INFO: renamed from: a */
        public void mo120348a() {
            InputFocusTracker.this.changingState = false;
            if (this.focusRequestedDuringChangeState) {
                return;
            }
            InputFocusTracker.this.focusedInputTag = null;
        }

        @Override // com.yandex.div.core.downloader.PersistentDivDataObserver
        /* JADX INFO: renamed from: b */
        public void mo120349b() {
            InputFocusTracker.this.changingState = true;
            this.focusRequestedDuringChangeState = false;
        }

        /* JADX INFO: renamed from: c */
        public final void m122518c(boolean z2) {
            this.focusRequestedDuringChangeState = z2;
        }
    }

    public InputFocusTracker(Div2View div2View) {
        Intrinsics.m151744j(div2View, "div2View");
        InputFocusPersistentDivDataChangedObserver inputFocusPersistentDivDataChangedObserver = new InputFocusPersistentDivDataChangedObserver();
        this.divDataChangedObserver = inputFocusPersistentDivDataChangedObserver;
        div2View.m120987F(inputFocusPersistentDivDataChangedObserver);
    }

    /* JADX INFO: renamed from: c */
    public final void m122515c(Object tag, DivInputView view, boolean focused) {
        Intrinsics.m151744j(view, "view");
        if (this.changingState) {
            return;
        }
        if (focused) {
            this.focusedInputTag = tag;
            f134146e = new WeakReference(view);
        } else {
            if (focused) {
                return;
            }
            this.focusedInputTag = null;
            f134146e = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m122516d() {
        View view;
        WeakReference weakReference = f134146e;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        view.clearFocus();
    }

    /* JADX INFO: renamed from: e */
    public final void m122517e(View view) {
        Intrinsics.m151744j(view, "view");
        if (view.getTag() != null && Intrinsics.m151739e(view.getTag(), this.focusedInputTag) && this.changingState) {
            this.divDataChangedObserver.m122518c(true);
            view.requestFocus();
        }
    }
}
