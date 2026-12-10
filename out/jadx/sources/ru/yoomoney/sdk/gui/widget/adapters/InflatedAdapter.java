package ru.yoomoney.sdk.gui.widget.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

/* JADX INFO: loaded from: classes12.dex */
public abstract class InflatedAdapter<T> extends BaseAdapter {

    /* JADX INFO: renamed from: b */
    private final LayoutInflater f190393b;

    protected static abstract class ViewHolder<T> {
        /* JADX INFO: renamed from: a */
        public abstract void m166384a(Object obj);
    }

    /* JADX INFO: renamed from: c */
    private void m166381c(View view, Object obj) {
        m166382a(view).m166384a(obj);
    }

    /* JADX INFO: renamed from: a */
    protected abstract ViewHolder m166382a(View view);

    /* JADX INFO: renamed from: b */
    protected abstract int m166383b();

    @Override // android.widget.Adapter
    public abstract Object getItem(int i3);

    @Override // android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f190393b.inflate(m166383b(), viewGroup, false);
        }
        m166381c(view, getItem(i3));
        return view;
    }
}
