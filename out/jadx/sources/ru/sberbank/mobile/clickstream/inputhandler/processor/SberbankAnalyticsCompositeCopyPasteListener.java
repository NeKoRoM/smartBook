package ru.sberbank.mobile.clickstream.inputhandler.processor;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class SberbankAnalyticsCompositeCopyPasteListener implements ActionMode.Callback {

    /* JADX INFO: renamed from: a */
    private final Deque f187923a;

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        boolean zOnActionItemClicked = false;
        for (ActionMode.Callback callback : this.f187923a) {
            if (callback != null) {
                zOnActionItemClicked = callback.onActionItemClicked(actionMode, menuItem);
            }
        }
        return zOnActionItemClicked;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        boolean zOnCreateActionMode = true;
        for (ActionMode.Callback callback : this.f187923a) {
            if (callback != null) {
                zOnCreateActionMode = callback.onCreateActionMode(actionMode, menu);
            }
        }
        return zOnCreateActionMode;
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
        for (ActionMode.Callback callback : this.f187923a) {
            if (callback != null) {
                callback.onDestroyActionMode(actionMode);
            }
        }
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        boolean zOnPrepareActionMode = false;
        for (ActionMode.Callback callback : this.f187923a) {
            if (callback != null) {
                zOnPrepareActionMode = callback.onPrepareActionMode(actionMode, menu);
            }
        }
        return zOnPrepareActionMode;
    }
}
