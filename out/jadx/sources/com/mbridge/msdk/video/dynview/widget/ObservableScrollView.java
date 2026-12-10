package com.mbridge.msdk.video.dynview.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.HorizontalScrollView;

/* JADX INFO: loaded from: classes3.dex */
public class ObservableScrollView extends HorizontalScrollView {

    /* JADX INFO: renamed from: a */
    private InterfaceC17295a f126291a;

    public ObservableScrollView(Context context) {
        super(context);
        this.f126291a = null;
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f126291a = null;
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f126291a = null;
    }

    @Override // android.widget.HorizontalScrollView
    public void fling(int i3) {
        super.fling(i3 / 4);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i3, int i4, int i5, int i6) {
        super.onScrollChanged(i3, i4, i5, i6);
        InterfaceC17295a interfaceC17295a = this.f126291a;
        if (interfaceC17295a != null) {
            interfaceC17295a.m115303a(this, i3, i4, i5, i6);
        }
    }
}
