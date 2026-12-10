package com.yandex.div.core.view2.backbutton;

import android.view.KeyEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019¨\u0006\u001c"}, m150671d2 = {"Lcom/yandex/div/core/view2/backbutton/BackKeyPressedHelper;", "", "Landroid/view/View;", "mOwnerView", "<init>", "(Landroid/view/View;)V", "", "e", "()V", "Lcom/yandex/div/core/view2/backbutton/BackKeyPressedHelper$OnBackClickListener;", "onBackClickListener", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/backbutton/BackKeyPressedHelper$OnBackClickListener;)V", "", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "", "a", "(ILandroid/view/KeyEvent;)Z", "hasWindowFocus", "c", "(Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View;", "Lcom/yandex/div/core/view2/backbutton/BackKeyPressedHelper$OnBackClickListener;", "mOnBackClickListener", "OnBackClickListener", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class BackKeyPressedHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final View mOwnerView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private OnBackClickListener mOnBackClickListener;

    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/view2/backbutton/BackKeyPressedHelper$OnBackClickListener;", "", "", "a", "()Z", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public interface OnBackClickListener {
        /* JADX INFO: renamed from: a */
        boolean mo120935a();
    }

    public BackKeyPressedHelper(View mOwnerView) {
        Intrinsics.m151744j(mOwnerView, "mOwnerView");
        this.mOwnerView = mOwnerView;
    }

    /* JADX INFO: renamed from: e */
    private final void m121305e() {
        View rootView;
        if (this.mOnBackClickListener == null || !this.mOwnerView.hasWindowFocus()) {
            return;
        }
        View view = this.mOwnerView;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        if (view.isShown()) {
            view.requestFocus();
        } else {
            if (!view.hasFocus() || (rootView = view.getRootView()) == null) {
                return;
            }
            rootView.requestFocus(33);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m121306a(int keyCode, KeyEvent event) {
        Intrinsics.m151744j(event, "event");
        if (this.mOnBackClickListener == null || keyCode != 4) {
            return false;
        }
        if (event.getAction() == 0 && event.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState = this.mOwnerView.getKeyDispatcherState();
            if (keyDispatcherState != null) {
                keyDispatcherState.startTracking(event, this);
            }
            return true;
        }
        if (event.getAction() != 1) {
            return false;
        }
        KeyEvent.DispatcherState keyDispatcherState2 = this.mOwnerView.getKeyDispatcherState();
        if (keyDispatcherState2 != null) {
            keyDispatcherState2.handleUpEvent(event);
        }
        if (!event.isTracking() || event.isCanceled()) {
            return false;
        }
        OnBackClickListener onBackClickListener = this.mOnBackClickListener;
        Intrinsics.m151741g(onBackClickListener);
        return onBackClickListener.mo120935a();
    }

    /* JADX INFO: renamed from: b */
    public final void m121307b() {
        m121305e();
    }

    /* JADX INFO: renamed from: c */
    public final void m121308c(boolean hasWindowFocus) {
        if (hasWindowFocus) {
            m121305e();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m121309d(OnBackClickListener onBackClickListener) {
        this.mOnBackClickListener = onBackClickListener;
        m121305e();
    }
}
