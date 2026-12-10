package ru.sberbank.mobile.clickstream.inputhandler.processor;

import android.view.View;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public class SberbankAnalyticsCompositeFocusChangeListener implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a */
    private Queue f187924a;

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z2) {
        for (View.OnFocusChangeListener onFocusChangeListener : this.f187924a) {
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(view, z2);
            }
        }
    }
}
