package ru.sberbank.mobile.clickstream.inputhandler.processor;

import android.view.View;
import android.widget.EditText;
import ru.sberbank.mobile.clickstream.inputhandler.callbacks.SberbankAnalyticsLifecycleCallback;
import ru.sberbank.mobile.clickstream.inputhandler.callbacks.SberbankAnalyticsOnFocusLostCallbackWithTextWatcher;

/* JADX INFO: loaded from: classes6.dex */
public final class SberbankAnalyticsFocusChangeListener implements View.OnFocusChangeListener, SberbankAnalyticsLifecycleCallback {

    /* JADX INFO: renamed from: a */
    private final SberbankAnalyticsOnFocusLostCallbackWithTextWatcher f187928a;

    @Override // ru.sberbank.mobile.clickstream.inputhandler.callbacks.SberbankAnalyticsLifecycleCallback
    /* JADX INFO: renamed from: a */
    public void mo165768a(View view) {
        if (view instanceof EditText) {
            this.f187928a.mo165770c();
            ((EditText) view).removeTextChangedListener(this.f187928a);
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z2) {
        if (view instanceof EditText) {
            this.f187928a.mo165769a(((EditText) view).getText().toString(), z2);
        }
    }
}
