package ru.sberbank.mobile.clickstream.inputhandler.processor;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.util.Map;
import ru.sberbank.mobile.clickstream.inputhandler.callbacks.SberbankAnalyticsTextCallback;

/* JADX INFO: loaded from: classes8.dex */
public class SberbankAnalyticsCopyPasteListener implements ActionMode.Callback {

    /* JADX INFO: renamed from: a */
    private final Map f187925a;

    /* JADX INFO: renamed from: b */
    private final SberbankAnalyticsTextCallback f187926b;

    /* JADX INFO: renamed from: c */
    private SberbankAnalyticsTextInputHandlerStorage f187927c;

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        if (menuItem.getItemId() == 16908321) {
            this.f187927c.m165775a("copy", this.f187926b.m165772a(), this.f187925a);
            return false;
        }
        if (menuItem.getItemId() != 16908322) {
            return false;
        }
        this.f187927c.m165775a("paste", this.f187926b.m165772a(), this.f187925a);
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return false;
    }
}
