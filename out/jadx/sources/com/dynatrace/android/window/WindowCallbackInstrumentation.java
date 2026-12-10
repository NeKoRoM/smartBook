package com.dynatrace.android.window;

import android.view.Window;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class WindowCallbackInstrumentation {

    /* JADX INFO: renamed from: a */
    private final List f69139a;

    public WindowCallbackInstrumentation(List list) {
        this.f69139a = list;
    }

    /* JADX INFO: renamed from: a */
    public void m61663a(Window window) {
        Window.Callback callback = window.getCallback();
        if (callback == null) {
            callback = new DefaultWindowCallback();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (WindowListenerFactory windowListenerFactory : this.f69139a) {
            OnTouchEventListener onTouchEventListenerMo61644a = windowListenerFactory.mo61644a(window);
            if (onTouchEventListenerMo61644a != null) {
                arrayList.add(onTouchEventListenerMo61644a);
            }
            OnKeyEventListener onKeyEventListenerMo61645b = windowListenerFactory.mo61645b();
            if (onKeyEventListenerMo61645b != null) {
                arrayList2.add(onKeyEventListenerMo61645b);
            }
        }
        window.setCallback(new WindowCallbackWrapper(callback, new WindowEventSegmentation(arrayList, arrayList2)));
    }
}
