package com.kursx.smartbook.reader.controllers;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.RequiresApi;
import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/reader/controllers/ActionModeCallback2;", "Landroid/view/ActionMode$Callback2;", "Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "translateButtonController", "<init>", "(Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;)V", "Landroid/view/ActionMode;", C14170v8.a.f104004s, "Landroid/view/Menu;", "menu", "", "onCreateActionMode", "(Landroid/view/ActionMode;Landroid/view/Menu;)Z", "onPrepareActionMode", "Landroid/view/MenuItem;", "item", "onActionItemClicked", "(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z", "", "onDestroyActionMode", "(Landroid/view/ActionMode;)V", "Lcom/kursx/smartbook/reader/controllers/ActionModeCallback;", "a", "Lcom/kursx/smartbook/reader/controllers/ActionModeCallback;", "getCallback", "()Lcom/kursx/smartbook/reader/controllers/ActionModeCallback;", "callback", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ActionModeCallback2 extends ActionMode.Callback2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ActionModeCallback callback;

    public ActionModeCallback2(TranslateButtonController translateButtonController) {
        Intrinsics.m151744j(translateButtonController, "translateButtonController");
        this.callback = new ActionModeCallback(translateButtonController);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
        Intrinsics.m151744j(mode, "mode");
        Intrinsics.m151744j(item, "item");
        return this.callback.onActionItemClicked(mode, item);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode mode, Menu menu) {
        Intrinsics.m151744j(mode, "mode");
        Intrinsics.m151744j(menu, "menu");
        return this.callback.onCreateActionMode(mode, menu);
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode mode) {
        Intrinsics.m151744j(mode, "mode");
        this.callback.onDestroyActionMode(mode);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
        Intrinsics.m151744j(mode, "mode");
        Intrinsics.m151744j(menu, "menu");
        return this.callback.onPrepareActionMode(mode, menu);
    }
}
