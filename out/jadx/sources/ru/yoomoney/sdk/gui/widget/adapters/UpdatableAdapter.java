package ru.yoomoney.sdk.gui.widget.adapters;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class UpdatableAdapter<T> extends InflatedAdapter<T> {

    /* JADX INFO: renamed from: c */
    private List f190394c;

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f190394c.size();
    }

    @Override // ru.yoomoney.sdk.gui.widget.adapters.InflatedAdapter, android.widget.Adapter
    public final Object getItem(int i3) {
        return this.f190394c.get(i3);
    }
}
