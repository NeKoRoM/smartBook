package com.group_ib.sdk;

import android.app.Activity;
import android.os.Build;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: com.group_ib.sdk.m */
/* JADX INFO: loaded from: classes3.dex */
public final class WindowCallbackC12566m implements Window.Callback {

    /* JADX INFO: renamed from: g */
    public static final C12517c.a f94308g = new C12517c.a();

    /* JADX INFO: renamed from: b */
    public final C12614y.a f94309b;

    /* JADX INFO: renamed from: c */
    public final Window.Callback f94310c;

    /* JADX INFO: renamed from: d */
    public final Activity f94311d;

    /* JADX INFO: renamed from: f */
    public C12538g0 f94312f;

    public WindowCallbackC12566m(C12614y.a aVar, Activity activity, Window.Callback callback) {
        this.f94309b = aVar;
        this.f94311d = activity;
        this.f94310c = callback;
        activity.getWindow().getDecorView().setAccessibilityDelegate(f94308g);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        Window.Callback callback = this.f94310c;
        return callback != null && callback.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Window.Callback callback = this.f94310c;
        return callback != null && callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        Window.Callback callback = this.f94310c;
        return callback != null && callback.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C12614y.a aVar;
        if (accessibilityEvent.getEventType() == 32 && (aVar = this.f94309b) != null) {
            ((HandlerC12518c0) aVar).m88999b(new C12552j(C12582q.a.accessibility_window_state_changed, new C12570n(this.f94311d), accessibilityEvent));
        }
        Window.Callback callback = this.f94310c;
        return callback != null && callback.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f94309b == null) {
            this.f94312f = null;
        } else {
            if (motionEvent.getAction() == 0) {
                this.f94312f = new C12538g0(this.f94309b, new C12602v(this.f94311d, motionEvent));
            }
            C12538g0 c12538g0 = this.f94312f;
            if (c12538g0 != null) {
                c12538g0.m89023c(motionEvent);
                if (this.f94312f.f94239g) {
                    this.f94312f = null;
                }
            }
        }
        Window.Callback callback = this.f94310c;
        return callback != null && callback.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        Window.Callback callback = this.f94310c;
        return callback != null && callback.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        Window.Callback callback = this.f94310c;
        if (callback != null) {
            callback.onActionModeFinished(actionMode);
        }
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        Window.Callback callback = this.f94310c;
        if (callback != null) {
            callback.onActionModeStarted(actionMode);
        }
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        Window.Callback callback = this.f94310c;
        if (callback != null) {
            callback.onAttachedToWindow();
        }
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        Window.Callback callback = this.f94310c;
        if (callback != null) {
            callback.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i3, Menu menu) {
        Window.Callback callback = this.f94310c;
        return callback != null && callback.onCreatePanelMenu(i3, menu);
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i3) {
        Window.Callback callback = this.f94310c;
        if (callback != null) {
            return callback.onCreatePanelView(i3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        Window.Callback callback = this.f94310c;
        if (callback != null) {
            callback.onDetachedFromWindow();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i3, MenuItem menuItem) {
        Window.Callback callback = this.f94310c;
        return callback != null && callback.onMenuItemSelected(i3, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i3, Menu menu) {
        Window.Callback callback = this.f94310c;
        return callback != null && callback.onMenuOpened(i3, menu);
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i3, Menu menu) {
        Window.Callback callback = this.f94310c;
        if (callback != null) {
            callback.onPanelClosed(i3, menu);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i3, View view, Menu menu) {
        Window.Callback callback = this.f94310c;
        return callback != null && callback.onPreparePanel(i3, view, menu);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        Window.Callback callback = this.f94310c;
        return callback != null && callback.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        Window.Callback callback = this.f94310c;
        return callback != null && Build.VERSION.SDK_INT > 22 && callback.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        Window.Callback callback = this.f94310c;
        if (callback != null) {
            callback.onWindowAttributesChanged(layoutParams);
        }
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z2) {
        Window.Callback callback = this.f94310c;
        if (callback != null) {
            callback.onWindowFocusChanged(z2);
        }
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        Window.Callback callback2 = this.f94310c;
        if (callback2 == null || Build.VERSION.SDK_INT <= 22) {
            return null;
        }
        return callback2.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i3) {
        Window.Callback callback2 = this.f94310c;
        if (callback2 == null || Build.VERSION.SDK_INT <= 22) {
            return null;
        }
        return callback2.onWindowStartingActionMode(callback, i3);
    }
}
