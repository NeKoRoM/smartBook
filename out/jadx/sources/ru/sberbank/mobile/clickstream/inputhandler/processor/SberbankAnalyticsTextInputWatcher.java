package ru.sberbank.mobile.clickstream.inputhandler.processor;

import android.text.Editable;
import java.util.Map;
import ru.sberbank.mobile.clickstream.inputhandler.callbacks.SberbankAnalyticsOnFocusLostCallbackWithTextWatcher;

/* JADX INFO: loaded from: classes13.dex */
public final class SberbankAnalyticsTextInputWatcher implements SberbankAnalyticsOnFocusLostCallbackWithTextWatcher {

    /* JADX INFO: renamed from: b */
    private final Map f187932b;

    /* JADX INFO: renamed from: c */
    private SberbankAnalyticsTextInputHandlerStorage f187933c;

    /* JADX INFO: renamed from: d */
    private Boolean f187934d;

    /* JADX INFO: renamed from: f */
    private String f187935f;

    @Override // ru.sberbank.mobile.clickstream.inputhandler.callbacks.SberbankAnalyticsOnFocusLostCallbackWithTextWatcher
    /* JADX INFO: renamed from: a */
    public void mo165769a(String str, boolean z2) {
        if (str != null) {
            this.f187933c.m165775a(z2 ? "focus" : "unfocus", str, this.f187932b);
        } else {
            this.f187933c.m165775a(z2 ? "focus" : "unfocus", this.f187935f, this.f187932b);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        Boolean bool;
        if (this.f187935f.length() > editable.length()) {
            bool = Boolean.FALSE;
        } else {
            bool = this.f187935f.length() < editable.length() ? Boolean.TRUE : null;
        }
        if (this.f187934d != bool && !this.f187935f.isEmpty() && bool != null) {
            if (bool.booleanValue()) {
                this.f187933c.m165775a("input", this.f187935f, this.f187932b);
            } else {
                this.f187933c.m165775a("delete", this.f187935f, this.f187932b);
            }
        }
        this.f187935f = editable.toString();
        this.f187934d = bool;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
    }

    @Override // ru.sberbank.mobile.clickstream.inputhandler.callbacks.SberbankAnalyticsOnFocusLostCallbackWithTextWatcher
    /* JADX INFO: renamed from: c */
    public void mo165770c() {
        this.f187933c = null;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
    }
}
